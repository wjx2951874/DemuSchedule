package com.schedule.demu

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.xiaomi.xms.wearable.Wearable
import com.xiaomi.xms.wearable.auth.AuthApi
import com.xiaomi.xms.wearable.auth.Permission
import com.xiaomi.xms.wearable.message.MessageApi
import com.xiaomi.xms.wearable.message.OnMessageReceivedListener
import com.xiaomi.xms.wearable.node.Node
import com.xiaomi.xms.wearable.node.NodeApi
import com.xiaomi.xms.wearable.service.OnServiceConnectionListener
import com.xiaomi.xms.wearable.service.ServiceApi
import org.json.JSONObject
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 手环互联封装（基于小米官方 xms-wearable SDK 1.4）。
 *
 * 关键前提：手机 App 与手环快应用的包名（com.schedule.demu）与签名必须完全一致，
 * 官方 transport 才会把两者识别为同一开发者应用并建立互联通道。
 *
 * 消息协议（与手环端 index.ux / settings.ux 对齐）：
 *   手机 -> 手环  {t:'c', i:总片数, s:序号, d:片段}   课程表大包分片
 *   手机 -> 手环  {t:'ping'}                           连通性测试
 *   手机 -> 手环  {t:'req_up'}                         请求手环上传本地课表
 *   手环 -> 手机  {t:'ack', ok, msg}                   保存结果
 *   手环 -> 手机  {t:'pong'}                           ping 应答
 *   手环 -> 手机  {t:'c', i,s,d}                       手环端课表分片上传（重组后 {t:'schedule',data}）
 */
class BandSync(context: Context) {

    private val ctx = context.applicationContext
    private val nodeApi: NodeApi = Wearable.getNodeApi(ctx)
    private val messageApi: MessageApi = Wearable.getMessageApi(ctx)
    private val authApi: AuthApi = Wearable.getAuthApi(ctx)
    private val serviceApi: ServiceApi = Wearable.getServiceApi(ctx)

    /** 小米运动健康互联服务是否已连上（没连上时所有 Task 都会「成功」但其实发不出去） */
    @Volatile
    var serviceConnected: Boolean = false
        private set
    private val main = Handler(Looper.getMainLooper())

    init {
        runCatching {
            serviceApi.registerServiceConnectionListener(object : OnServiceConnectionListener {
                override fun onServiceConnected() { serviceConnected = true }
                override fun onServiceDisconnected() { serviceConnected = false }
            })
        }
    }

    /** 当前已配对的手环节点（id 为 SDK 分配的稳定节点号） */
    var currentNode: Node? = null
        private set

    /** 常驻监听：统一分发 pong / ack / 分片重组，避免多 listener 互相覆盖 */
    private var listenerRegistered = false
    private var pongCb: ((Boolean, String) -> Unit)? = null
    private var ackCb: ((Boolean, String) -> Unit)? = null
    /** 手环逐片回执（{t:'rx',s:n}），用于丢片补发 */
    private var rxCb: ((Int) -> Unit)? = null

    /** 手环端上传的完整课表回调（重组后 JSONObject，形如 {t:'schedule',data:{...}}） */
    private var uploadCb: ((JSONObject) -> Unit)? = null
    /** 手环端打开时发 req_data 主动索取整包课表（参考 NexioSchedule 的可靠做法） */
    var onRequestData: ((Node) -> Unit)? = null
    /** 最近一次成功重组手环上传课表的时间戳（用于拉取超时判定） */
    @Volatile
    var lastUploadTs: Long = 0L
        private set
    private val chunkBuf = Array(160) { "" }
    private var chunkTotal = 0

    private val centralListener = OnMessageReceivedListener { _, message ->
        try {
            val o = JSONObject(String(message, Charsets.UTF_8))
            when (o.optString("t")) {
                "pong" -> pongCb?.let { cb -> main.post { cb(true, "手环响应正常") } }
                "ack" -> ackCb?.let { cb ->
                    main.post { cb(o.optBoolean("ok"), o.optString("msg", "")) }
                    ackCb = null
                }
                "req_data" -> onRequestData?.let { cb ->
                    val n = currentNode
                    if (n != null) main.post { cb(n) }
                }
                "rx" -> rxCb?.let { cb ->
                    val seq = o.optInt("s", -1)
                    if (seq >= 0) main.post { cb(seq) }
                }
                "c" -> onChunk(o)
            }
        } catch (e: Exception) { /* 忽略非协议消息 */ }
    }

    private fun onChunk(o: JSONObject) {
        val i = o.optInt("i", 0)
        val s = o.optInt("s", -1)
        val d = o.optString("d", "")
        if (i <= 0 || s < 0 || s >= chunkBuf.size) return
        chunkBuf[s] = d
        chunkTotal = i
        var complete = true
        for (k in 0 until i) if (chunkBuf[k].isEmpty()) { complete = false; break }
        if (complete) {
            val full = StringBuilder()
            for (k in 0 until i) full.append(chunkBuf[k])
            for (k in 0 until chunkBuf.size) chunkBuf[k] = ""
            chunkTotal = 0
            try {
                val obj = JSONObject(full.toString())
                lastUploadTs = System.currentTimeMillis()
                uploadCb?.let { cb -> main.post { cb(obj) } }
            } catch (e: Exception) { /* 解析失败忽略 */ }
        }
    }

    /** 拉取已连接设备列表，取第一个手环作为同步目标；随后注册常驻监听 */
    fun refreshNode(onDone: (Node?) -> Unit) {
        nodeApi.connectedNodes
            .addOnSuccessListener { nodes ->
                val n = nodes.firstOrNull()
                currentNode = n
                if (n != null) ensureListener()
                main.post { onDone(n) }
            }
            .addOnFailureListener {
                currentNode = null
                main.post { onDone(null) }
            }
    }

    /** 注册常驻监听（refreshNode 成功后自动调用；同一节点只注册一次） */
    fun ensureListener() {
        val n = currentNode ?: return
        if (listenerRegistered) return
        messageApi.addListener(n.id, centralListener)
            .addOnSuccessListener { listenerRegistered = true }
    }

    /** 设置手环端课表上传回调 */
    fun setUploadCallback(cb: (JSONObject) -> Unit) {
        uploadCb = cb
    }

    /** 手环上是否已安装 Demu课程表 rpk */
    fun isAppInstalled(node: Node, onResult: (Boolean) -> Unit) {
        nodeApi.isWearAppInstalled(node.id)
            .addOnSuccessListener { main.post { onResult(it) } }
            .addOnFailureListener { main.post { onResult(false) } }
    }

    /** 检查 DEVICE_MANAGER / NOTIFY 两项互联权限 */
    fun checkPermission(node: Node, onResult: (Boolean, Boolean) -> Unit) {
        authApi.checkPermissions(node.id, arrayOf(Permission.DEVICE_MANAGER, Permission.NOTIFY))
            .addOnSuccessListener { arr ->
                main.post {
                    val dm = arr.getOrNull(0) ?: false
                    val nt = arr.getOrNull(1) ?: false
                    onResult(dm, nt)
                }
            }
            .addOnFailureListener { main.post { onResult(false, false) } }
    }

    /** 申请互联权限（首次会弹系统授权页） */
    fun requestPermission(node: Node, onResult: (Boolean) -> Unit) {
        authApi.requestPermission(node.id, Permission.DEVICE_MANAGER, Permission.NOTIFY)
            .addOnSuccessListener { granted ->
                // 系统页可能只给了 NOTIFY；只有真拿到 DEVICE_MANAGER 才算能发消息
                val ok = granted?.any { it.name.equals(Permission.DEVICE_MANAGER.name, true) } == true
                main.post { onResult(ok) }
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "requestPermission fail", e)
                main.post { onResult(false) }
            }
    }

    /** 打开手环上的 Demu课程表（router 首页路径） */
    fun launchApp(node: Node) {
        nodeApi.launchWearApp(node.id, "/pages/index")
            .addOnFailureListener { e -> Log.w(TAG, "launchWearApp fail", e) }
    }

    /** 测试连通性：发 ping，等待 pong（8 秒超时） */
    fun sendPing(node: Node, onResult: (Boolean, String) -> Unit) {
        ensureListener()
        pongCb = onResult
        messageApi.sendMessage(node.id, "{\"t\":\"ping\"}".toByteArray(Charsets.UTF_8))
            .addOnFailureListener { e ->
                pongCb = null
                main.post { onResult(false, "发送失败：${e.message}") }
            }
        Thread {
            Thread.sleep(PING_TIMEOUT_MS)
            main.post {
                pongCb = null
                onResult(false, "手环无响应（超时），请确认手环端已打开课程表")
            }
        }.start()
    }

    /** 体积探针：依次发送不同长度的小消息，手环端记录哪些到了，用于实测单条上限 */
    fun sendProbes(node: Node, onDone: (String) -> Unit) {
        val sizes = listOf(20, 60, 120, 240, 480)
        var sent = 0
        fun next() {
            if (sent >= sizes.size) {
                onDone(sizes.joinToString("/"))
                return
            }
            val n = sizes[sent++]
            val body = JSONObject()
                .put("t", "probe")
                .put("n", n)
                .put("d", "A".repeat(n))
            messageApi.sendMessage(node.id, body.toString().toByteArray(Charsets.UTF_8))
                .addOnSuccessListener { main.postDelayed({ next() }, 260L) }
                .addOnFailureListener { main.postDelayed({ next() }, 260L) }
        }
        next()
    }

    /** 一条可读的诊断串：服务连接 / 手环端是否装了本 App / 互联权限 / ping 通道 */
    fun diagnose(onDone: (String) -> Unit) {
        // 先拉起手环端快应用并等它就绪，否则「通道不通」可能只是它没在前台
        refreshNode { pre ->
            if (pre != null) {
                runCatching { nodeApi.launchWearApp(pre.id, LAUNCH_PATH) }
                    .onFailure { Log.w(TAG, "diag launch fail", it) }
            }
            main.postDelayed({ diagnoseInner(onDone) }, 1800L)
        }
    }

    private fun diagnoseInner(onDone: (String) -> Unit) {
        refreshNode { n ->
            if (n == null) {
                onDone("未发现已连接的手环（互联服务${if (serviceConnected) "已连" else "未连"}）")
                return@refreshNode
            }
            isAppInstalled(n) { inst ->
                checkPermission(n) { dm, nt ->
                    val head = "服务${if (serviceConnected) "已连" else "未连"} · " +
                        "手环端App${if (inst) "已装" else "未装"} · " +
                        "权限 ${if (dm) "设备✓" else "设备✗"} ${if (nt) "通知✓" else "通知✗"}"
                    sendPing(n) { ok, msg ->
                        val channel = if (ok) "通道通" else "通道不通（${msg}）"
                        sendProbes(n) { sizes ->
                            onDone(head + " · " + channel + " · 已发探针" + sizes)
                        }
                    }
                }
            }
        }
    }

    /** 请求手环端把本地课表上传回手机（手环 index 页收到 req_up 后分片发送） */
    fun sendRequestUpload(node: Node, onResult: (Boolean, String) -> Unit) {
        ensureListener()
        val t0 = System.currentTimeMillis() + 1
        messageApi.sendMessage(node.id, "{\"t\":\"req_up\"}".toByteArray(Charsets.UTF_8))
            .addOnSuccessListener {
                // 不阻塞等待：课表会通过 uploadCb 异步到达
                main.post { onResult(true, "已请求手环上传课表") }
            }
            .addOnFailureListener { e ->
                main.post { onResult(false, "发送失败：${e.message}") }
            }
        // 拉取超时保护：15 秒内没收到手环上传（例如手环端课表为空），明确提示且不动本机数据
        Thread {
            Thread.sleep(UPLOAD_TIMEOUT_MS)
            if (lastUploadTs < t0) {
                main.post { onResult(false, "未收到手环课表（手环端可能为空），本机课表未改动") }
            }
        }.start()
    }

    /**
     * 同步课程表：序列化为消息 -> 按字节上限分片 -> 节流顺序发送。
     * 收到手环 ack（成功）或 ack 失败 / 全部发完 20 秒无响应时结束；
     * 失败自动重试 [MAX_SYNC_RETRIES] 次，避免一次抖动就让用户手动重按。
     */
    fun sendSchedule(
        node: Node,
        scheduleJson: String,
        onProgress: (sent: Int, total: Int) -> Unit,
        onResult: (ok: Boolean, msg: String) -> Unit
    ) {
        ensureListener()
        // 前置 1：DEVICE_MANAGER 权限。没有它 sendMessage 的 Task 也会「成功」，但消息根本不下发，
        // 表现就是全部发完却永远等不到 ack。
        authApi.checkPermissions(node.id, arrayOf(Permission.DEVICE_MANAGER, Permission.NOTIFY))
            .addOnSuccessListener { arr ->
                val dm = arr.getOrNull(0) ?: false
                if (dm) {
                    launchThenSend(node, scheduleJson, onProgress, onResult)
                } else {
                    // 自动拉起系统授权页；用户点允许后重新确认
                    authApi.requestPermission(node.id, Permission.DEVICE_MANAGER, Permission.NOTIFY)
                        .addOnSuccessListener { granted ->
                            val okNow = granted?.any { it.name.equals(Permission.DEVICE_MANAGER.name, true) } == true
                            if (okNow) {
                                main.post { launchThenSend(node, scheduleJson, onProgress, onResult) }
                            } else {
                                main.post { onResult(false, "没有互联权限：请在小米运动健康里允许「Demu课程表」访问设备后重试") }
                            }
                        }
                        .addOnFailureListener { e ->
                            main.post { onResult(false, "申请互联权限失败：${e.message}") }
                        }
                }
            }
            .addOnFailureListener { e ->
                main.post { onResult(false, "读取互联权限失败：${e.message}") }
            }
    }

    private fun launchThenSend(
        node: Node,
        scheduleJson: String,
        onProgress: (sent: Int, total: Int) -> Unit,
        onResult: (ok: Boolean, msg: String) -> Unit
    ) {
        // 前置 2：手环端快应用的互联通道只在它位于前台时可用：先拉起再发，
        // 否则用户停在表盘/别的页面时消息会全部静默丢弃（表现为“发完 13/13 但超时”）。
        try {
            nodeApi.launchWearApp(node.id, LAUNCH_PATH)
        } catch (e: Exception) {
            Log.w(TAG, "launchWearApp fail", e)
        }
        val payload = JSONObject()
            .put("t", "schedule")
            .put("data", JSONObject(scheduleJson))
            .toString()
        val bytes = payload.toByteArray(Charsets.UTF_8).size
        if (bytes <= MAX_SINGLE_BYTES) {
            // 整包一次下发（实测 5KB 完全没问题；分片连发反而会被通道丢弃）
            sendOnce(node, payload, onProgress, onResult)
        } else {
            main.postDelayed({ doSend(node, scheduleJson, 0, onProgress, onResult) }, LAUNCH_WAIT_MS)
        }
    }

    /** 单条消息整包发送 + 等 ack（失败重试 MAX_SYNC_RETRIES 次） */
    private fun sendOnce(
        node: Node,
        payload: String,
        onProgress: (sent: Int, total: Int) -> Unit,
        onResult: (ok: Boolean, msg: String) -> Unit,
        attempt: Int = 0
    ) {
        watchdog?.interrupt()
        ensureListener()
        onProgress(1, 1)
        val acked = AtomicBoolean(false)
        ackCb = { ok, msg ->
            acked.set(true)
            main.post { onResult(ok, msg.ifBlank { if (ok) "手环已保存" else "手环保存失败" }) }
        }
        messageApi.sendMessage(node.id, payload.toByteArray(Charsets.UTF_8))
            .addOnFailureListener { e ->
                if (!acked.get()) {
                    ackCb = null
                    if (attempt < MAX_SYNC_RETRIES) {
                        main.postDelayed({ sendOnce(node, payload, onProgress, onResult, attempt + 1) }, RETRY_DELAY_MS)
                    } else {
                        main.post { onResult(false, "发送失败：${e.message}") }
                    }
                }
            }
        val wd = Thread {
            try {
                Thread.sleep(SYNC_TIMEOUT_MS)
                if (!acked.get()) {
                    ackCb = null
                    if (attempt < MAX_SYNC_RETRIES) {
                        main.post { sendOnce(node, payload, onProgress, onResult, attempt + 1) }
                    } else {
                        main.post { onResult(false, "手环无响应（超时）：请确认手环端停在课程表首页") }
                    }
                }
            } catch (e: InterruptedException) { }
        }
        watchdog = wd
        wd.start()
    }

    /** 上一次同步的看门狗线程（重试前打断，避免旧看门狗误判新轮次） */
    private var watchdog: Thread? = null

    private fun doSend(
        node: Node,
        scheduleJson: String,
        attempt: Int,
        onProgress: (sent: Int, total: Int) -> Unit,
        onResult: (ok: Boolean, msg: String) -> Unit
    ) {
        watchdog?.interrupt()

        ensureListener()
        val payload = JSONObject()
            .put("t", "schedule")
            .put("data", JSONObject(scheduleJson))
            .toString()
        val chunks = chunkString(payload, CHUNK_MAX_BYTES)
        val total = chunks.size
        val acked = AtomicBoolean(false)
        val received = java.util.Collections.synchronizedSet(mutableSetOf<Int>())
        rxCb = { seq -> if (seq in 0 until total) received.add(seq) }

        val finish: (Boolean, String) -> Unit = { ok, msg ->
            if (!ok && attempt < MAX_SYNC_RETRIES) {
                main.postDelayed(
                    { doSend(node, scheduleJson, attempt + 1, onProgress, onResult) },
                    RETRY_DELAY_MS
                )
            } else {
                main.post { onResult(ok, msg) }
            }
        }

        ackCb = { ok, msg ->
            acked.set(true)
            val m = if (ok) msg.ifBlank { "手环已保存" } else msg.ifBlank { "手环保存失败" }
            finish(ok, m)
        }

        sendChunk(node, chunks, 0, acked, onProgress, finish)

        // 补发：首轮发完后等 700ms，把手环没回执的片再发一遍（最多 2 轮）
        main.postDelayed(
            { resendMissing(node, chunks, received, acked, onProgress, finish, 0) },
            700L
        )

        // 看门狗：全部发完仍无 ack 则判定超时
        val wd = Thread {
            try {
                Thread.sleep(SYNC_TIMEOUT_MS)
                if (!acked.get()) {
                    ackCb = null
                    finish(false, "手环无响应（超时），请确认手环端停在课程表首页后重试")
                }
            } catch (e: InterruptedException) {
                // 新一轮重试已启动，本看门狗退出
            }
        }
        watchdog = wd
        wd.start()
    }

    private fun resendMissing(
        node: Node,
        chunks: List<String>,
        received: MutableSet<Int>,
        acked: AtomicBoolean,
        onProgress: (sent: Int, total: Int) -> Unit,
        onResult: (ok: Boolean, msg: String) -> Unit,
        round: Int
    ) {
        if (acked.get() || round >= MAX_RESEND_ROUNDS) return
        val missing = chunks.indices.filter { !received.contains(it) }
        if (missing.isEmpty()) return // 全部有回执，等最终 ack（看门狗兜底）
        Log.i(TAG, "resend round ${round + 1}: ${missing.size}/${chunks.size}")
        var idx = 0
        fun next() {
            if (acked.get() || idx >= missing.size) {
                main.postDelayed(
                    { resendMissing(node, chunks, received, acked, onProgress, onResult, round + 1) },
                    900L
                )
                return
            }
            val seq = missing[idx++]
            val msg = JSONObject()
                .put("t", "c")
                .put("i", chunks.size)
                .put("s", seq)
                .put("d", chunks[seq])
            messageApi.sendMessage(node.id, msg.toString().toByteArray(Charsets.UTF_8))
                .addOnSuccessListener { main.postDelayed({ next() }, CHUNK_INTERVAL_MS) }
                .addOnFailureListener { main.postDelayed({ next() }, CHUNK_INTERVAL_MS) }
        }
        next()
    }

    private fun sendChunk(
        node: Node,
        chunks: List<String>,
        seq: Int,
        acked: AtomicBoolean,
        onProgress: (sent: Int, total: Int) -> Unit,
        onResult: (ok: Boolean, msg: String) -> Unit
    ) {
        if (acked.get() || seq >= chunks.size) return
        val msg = JSONObject()
            .put("t", "c")
            .put("i", chunks.size)
            .put("s", seq)
            .put("d", chunks[seq])
        messageApi.sendMessage(node.id, msg.toString().toByteArray(Charsets.UTF_8))
            .addOnSuccessListener {
                val sent = seq + 1
                main.post { onProgress(sent, chunks.size) }
                // 片间节流：避免手环接收端来不及处理导致丢片
                if (!acked.get()) {
                    main.postDelayed(
                        { sendChunk(node, chunks, seq + 1, acked, onProgress, onResult) },
                        CHUNK_INTERVAL_MS
                    )
                }
            }
            .addOnFailureListener { e ->
                ackCb = null
                onResult(false, "发送第 ${seq + 1}/${chunks.size} 片失败：${e.message}")
            }
    }

    /** 按字节数切分字符串，绝不切断多字节 UTF-8 字符 */
    private fun chunkString(s: String, maxBytes: Int): List<String> {
        val result = mutableListOf<String>()
        val sb = StringBuilder()
        var len = 0
        for (ch in s) {
            val b = ch.toString().toByteArray(Charsets.UTF_8).size
            if (len + b > maxBytes && sb.isNotEmpty()) {
                result.add(sb.toString())
                sb.setLength(0)
                len = 0
            }
            sb.append(ch)
            len += b
        }
        if (sb.isNotEmpty()) result.add(sb.toString())
        return result
    }

    companion object {
        private const val TAG = "DemuBandSync"
        private const val CHUNK_MAX_BYTES = 120
        private const val UPLOAD_TIMEOUT_MS = 15_000L
        private const val CHUNK_INTERVAL_MS = 100L
        private const val PING_TIMEOUT_MS = 8000L
        private const val SYNC_TIMEOUT_MS = 40000L
        private const val MAX_SYNC_RETRIES = 2
        /** 单包上限：参考 NexioSchedule 的 48KB 保守值，超过才退回分片 */
        private const val MAX_SINGLE_BYTES = 48 * 1024
        private const val MAX_RESEND_ROUNDS = 2
        private const val LAUNCH_WAIT_MS = 1200L
        private const val LAUNCH_PATH = "/pages/index"
        private const val RETRY_DELAY_MS = 400L
    }
}
