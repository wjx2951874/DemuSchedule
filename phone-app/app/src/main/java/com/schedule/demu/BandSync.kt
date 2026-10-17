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
import org.json.JSONObject
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 手环互联封装（基于小米官方 xms-wearable SDK 1.4）。
 *
 * 关键前提：手机 App 与手环快应用的包名（com.schedule.demu）与签名必须完全一致，
 * 官方 transport 才会把两者识别为同一开发者应用并建立互联通道。
 *
 * 消息协议（与手环端 index.ux / week.ux 对齐）：
 *   手机 -> 手环  {t:'c', i:总片数, s:序号, d:片段}   课程表大包分片
 *   手机 -> 手环  {t:'ping'}                           连通性测试
 *   手环 -> 手机  {t:'ack', ok, msg}                   保存结果
 *   手环 -> 手机  {t:'pong'}                           ping 应答
 */
class BandSync(context: Context) {

    private val ctx = context.applicationContext
    private val nodeApi: NodeApi = Wearable.getNodeApi(ctx)
    private val messageApi: MessageApi = Wearable.getMessageApi(ctx)
    private val authApi: AuthApi = Wearable.getAuthApi(ctx)
    private val main = Handler(Looper.getMainLooper())

    /** 当前已配对的手环节点（id 为 SDK 分配的稳定节点号） */
    var currentNode: Node? = null
        private set

    /** 拉取已连接设备列表，取第一个手环作为同步目标 */
    fun refreshNode(onDone: (Node?) -> Unit) {
        nodeApi.connectedNodes
            .addOnSuccessListener { nodes ->
                val n = nodes.firstOrNull()
                currentNode = n
                main.post { onDone(n) }
            }
            .addOnFailureListener {
                currentNode = null
                main.post { onDone(null) }
            }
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
            .addOnSuccessListener { main.post { onResult(true) } }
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
        val listener = OnMessageReceivedListener { _, message ->
            try {
                val o = JSONObject(String(message, Charsets.UTF_8))
                if (o.optString("t") == "pong") {
                    messageApi.removeListener(node.id)
                    main.post { onResult(true, "手环响应正常") }
                }
            } catch (e: Exception) { /* 忽略非协议消息 */ }
        }
        messageApi.addListener(node.id, listener)
            .addOnSuccessListener {
                messageApi.sendMessage(node.id, "{\"t\":\"ping\"}".toByteArray(Charsets.UTF_8))
                    .addOnFailureListener { e ->
                        messageApi.removeListener(node.id)
                        main.post { onResult(false, "发送失败：${e.message}") }
                    }
            }
            .addOnFailureListener { e ->
                main.post { onResult(false, "注册监听失败：${e.message}") }
            }
        Thread {
            Thread.sleep(PING_TIMEOUT_MS)
            main.post { onResult(false, "手环无响应（超时），请确认手环端已打开课程表") }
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
        doSend(node, scheduleJson, 0, onProgress, onResult)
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

        val payload = JSONObject()
            .put("t", "schedule")
            .put("data", JSONObject(scheduleJson))
            .toString()
        val chunks = chunkString(payload, CHUNK_MAX_BYTES)
        val total = chunks.size
        val acked = AtomicBoolean(false)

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

        val listener = OnMessageReceivedListener { _, message ->
            try {
                val o = JSONObject(String(message, Charsets.UTF_8))
                if (o.optString("t") == "ack") {
                    acked.set(true)
                    val ok = o.optBoolean("ok")
                    val msg = if (ok) o.optString("msg", "手环已保存")
                    else o.optString("msg", "手环保存失败")
                    messageApi.removeListener(node.id)
                    finish(ok, msg)
                }
            } catch (e: Exception) { /* 忽略非协议消息 */ }
        }

        messageApi.addListener(node.id, listener)
            .addOnSuccessListener {
                sendChunk(node, chunks, 0, listener, acked, onProgress, finish)
            }
            .addOnFailureListener { e ->
                finish(false, "注册监听失败：${e.message}")
            }

        // 看门狗：全部发完仍无 ack 则判定超时
        val wd = Thread {
            try {
                Thread.sleep(SYNC_TIMEOUT_MS)
                if (!acked.get()) {
                    messageApi.removeListener(node.id)
                    finish(false, "手环无响应（超时），请重试")
                }
            } catch (e: InterruptedException) {
                // 新一轮重试已启动，本看门狗退出
            }
        }
        watchdog = wd
        wd.start()
    }

    private fun sendChunk(
        node: Node,
        chunks: List<String>,
        seq: Int,
        listener: OnMessageReceivedListener,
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
                        { sendChunk(node, chunks, seq + 1, listener, acked, onProgress, onResult) },
                        CHUNK_INTERVAL_MS
                    )
                }
            }
            .addOnFailureListener { e ->
                messageApi.removeListener(node.id)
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
        private const val CHUNK_MAX_BYTES = 380
        private const val CHUNK_INTERVAL_MS = 60L
        private const val PING_TIMEOUT_MS = 8000L
        private const val SYNC_TIMEOUT_MS = 20000L
        private const val MAX_SYNC_RETRIES = 1
        private const val RETRY_DELAY_MS = 400L
    }
}
