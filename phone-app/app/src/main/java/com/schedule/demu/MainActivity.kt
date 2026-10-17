package com.schedule.demu

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.TabRow
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.overlay.OverlayDialog
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController
import java.io.File

class MainActivity : ComponentActivity() {

    private lateinit var sync: BandSync
    private lateinit var store: ScheduleStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        sync = BandSync(this)
        store = ScheduleStore(File(filesDir, "schedule.json"))
        setContent {
            MiuixTheme(controller = remember { ThemeController(ColorSchemeMode.System) }) {
                DemuApp(sync, store)
            }
        }
    }
}

private val dayNames = listOf("一", "二", "三", "四", "五", "六", "日")
private val weekTabs = listOf("每周", "单周", "双周")
private val timeRe = Regex("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")

@Composable
fun DemuApp(sync: BandSync, store: ScheduleStore) {
    val context = LocalContext.current
    fun toast(msg: String) = Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()

    var schedule by remember { mutableStateOf(store.load()) }
    var deviceName by remember { mutableStateOf<String?>(null) }
    var appInstalled by remember { mutableStateOf<Boolean?>(null) }
    var permOk by remember { mutableStateOf<Boolean?>(null) }
    var syncing by remember { mutableStateOf(false) }
    var autoSync by remember { mutableStateOf(true) }
    var statusText by remember { mutableStateOf("尚未连接手环") }
    var progressText by remember { mutableStateOf("") }
    var editCell by remember { mutableStateOf<Pair<Int, Int>?>(null) } // (dow, period)
    var showPeriods by remember { mutableStateOf(false) }
    var showClear by remember { mutableStateOf(false) }

    /** 真正执行同步（供手动按钮和自动同步共用，避免重入） */
    fun startSync(node: com.xiaomi.xms.wearable.node.Node, s: Schedule) {
        if (syncing) return
        syncing = true
        progressText = "准备同步…"
        statusText = "正在同步…"
        sync.sendSchedule(
            node,
            s.toJson().toString(),
            onProgress = { sent, total -> progressText = "同步中 $sent/$total" },
            onResult = { ok, msg ->
                syncing = false
                progressText = ""
                statusText = if (ok) "同步成功：$msg" else "同步失败：$msg"
            }
        )
    }

    /** 保存课程表；开启自动同步且已连接时，保存后自动推送 */
    fun save(s: Schedule, autoPush: Boolean = true) {
        schedule = s
        store.save(s)
        if (autoPush && autoSync && !syncing) {
            val node = sync.currentNode
            if (node != null && appInstalled != false && permOk != false) {
                statusText = "已保存，自动同步…"
                startSync(node, s)
            }
        }
    }

    fun refreshDevice() {
        statusText = "正在刷新设备…"
        sync.refreshNode { node ->
            if (node == null) {
                deviceName = null
                appInstalled = null
                permOk = null
                statusText = "未检测到手环，请先在小米运动健康中配对"
            } else {
                deviceName = node.name
                statusText = "已连接：${node.name}"
                sync.isAppInstalled(node) { ok ->
                    appInstalled = ok
                    if (!ok) statusText = "手环端未安装 Demu课程表（rpk）"
                }
                sync.checkPermission(node) { dm, nt ->
                    permOk = dm && nt
                    if (permOk == false) statusText = "需要申请设备管理权限"
                    else statusText = "已连接：${node.name}，权限正常"
                }
            }
        }
    }

    fun ping() {
        val node = sync.currentNode ?: run { refreshDevice(); return }
        sync.sendPing(node) { ok, msg -> statusText = msg }
    }

    fun push() {
        val node = sync.currentNode ?: run { refreshDevice(); return }
        if (appInstalled == false) { statusText = "手环端未安装 Demu课程表（rpk）"; return }
        if (permOk == false) { statusText = "请先申请权限"; return }
        startSync(node, schedule)
    }

    fun exportJson(s: Schedule) {
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Demu课程表 数据")
            putExtra(Intent.EXTRA_TEXT, s.toJson().toString(2))
        }
        context.startActivity(Intent.createChooser(send, "导出课程表 JSON"))
    }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val uri: Uri? = result.data?.data
        if (uri != null) {
            val text = try {
                context.contentResolver.openInputStream(uri)
                    ?.bufferedReader()?.use { it.readText() }
            } catch (e: Exception) {
                null
            }
            if (text != null) {
                val s = Schedule.fromJson(text)
                if (s != null) {
                    save(s.copy(periods = if (s.periods.isEmpty()) Schedule.defaultPeriods() else s.periods))
                    statusText = "导入成功"
                } else {
                    statusText = "导入失败：JSON 格式不正确"
                }
            } else {
                statusText = "导入失败：无法读取文件"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = "Demu课程表",
                subtitle = "手环课程表同步"
            )
        },
        containerColor = MiuixTheme.colorScheme.surface,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            // ---------- 设备卡片 ----------
            Card(cornerRadius = 28.dp, insideMargin = PaddingValues(20.dp)) {
                Text(
                    "已连接设备",
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant
                )
                Text(
                    deviceName ?: "未连接",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    statusText,
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton("刷新设备", onClick = { refreshDevice() }, modifier = Modifier.weight(1f))
                    TextButton("测试连接", onClick = { ping() }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton("申请权限", onClick = {
                        val node = sync.currentNode ?: run { refreshDevice(); return@TextButton }
                        sync.requestPermission(node) { ok ->
                            statusText = if (ok) "权限已申请，请在手环上确认" else "权限申请失败"
                        }
                    }, modifier = Modifier.weight(1f))
                    TextButton("打开手环应用", onClick = {
                        val node = sync.currentNode ?: run { refreshDevice(); return@TextButton }
                        sync.launchApp(node)
                        statusText = "已请求打开手环端课程表"
                    }, modifier = Modifier.weight(1f))
                }
            }

            Spacer(Modifier.height(16.dp))

            // ---------- 单双周 ----------
            SmallTitle("单双周设置")
            Card(cornerRadius = 28.dp, insideMargin = PaddingValues(14.dp)) {
                TabRow(
                    tabs = weekTabs,
                    selectedTabIndex = schedule.curWeekType.coerceIn(0, 2),
                    onTabSelected = { idx -> save(schedule.copy(curWeekType = idx)) }
                )
            }

            Spacer(Modifier.height(16.dp))

            // ---------- 课程表网格 ----------
            SmallTitle("课程表（点击格子编辑）")
            Card(cornerRadius = 28.dp, insideMargin = PaddingValues(14.dp)) {
                // 表头
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.width(88.dp)) {
                        Text("节次", fontSize = 12.sp, color = MiuixTheme.colorScheme.onBackgroundVariant)
                    }
                    dayNames.forEach { d ->
                        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Text("周$d", fontSize = 12.sp, color = MiuixTheme.colorScheme.onBackgroundVariant)
                        }
                    }
                }
                Spacer(Modifier.height(6.dp))
                // 每节一行
                schedule.periods.sortedBy { it.id }.forEach { p ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.width(88.dp)) {
                            Text("第${p.id}节", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                            Text(p.start, fontSize = 10.sp, color = MiuixTheme.colorScheme.onBackgroundVariant)
                        }
                        repeat(7) { di ->
                            val dow = di + 1
                            val c = schedule.courses.firstOrNull { it.dow == dow && it.period == p.id }
                            val bg = if (c != null) {
                                MiuixTheme.colorScheme.primary.copy(alpha = 0.16f)
                            } else {
                                MiuixTheme.colorScheme.surfaceContainer
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(3.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(bg)
                                    .clickable { editCell = Pair(dow, p.id) }
                                    .padding(3.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    c?.name ?: "",
                                    fontSize = 11.sp,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    color = if (c != null) MiuixTheme.colorScheme.primary else MiuixTheme.colorScheme.onBackgroundVariant
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                }
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton("节次时间", onClick = { showPeriods = true }, modifier = Modifier.weight(1f))
                    TextButton("清空课程", onClick = { showClear = true }, modifier = Modifier.weight(1f))
                }
            }

            Spacer(Modifier.height(16.dp))

            // ---------- 导入导出 ----------
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton("导入 JSON", onClick = {
                    importLauncher.launch(
                        Intent(Intent.ACTION_GET_CONTENT).apply { type = "application/json" }
                    )
                }, modifier = Modifier.weight(1f))
                TextButton("导出 JSON", onClick = { exportJson(schedule) }, modifier = Modifier.weight(1f))
            }
            Text(
                "可从其它课程表 App 导出的 JSON 一键导入，也可导出本表到新手机",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onBackgroundVariant
            )

            Spacer(Modifier.height(20.dp))

            // ---------- 自动同步开关 + 同步按钮 ----------
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "自动同步",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    if (autoSync) "：编辑后自动推送到手环" else "：已关闭，需手动同步",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant
                )
                Spacer(Modifier.weight(1f))
                TextButton(
                    if (autoSync) "关闭" else "开启",
                    onClick = { autoSync = !autoSync }
                )
            }
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { push() },
                enabled = !syncing,
                colors = ButtonDefaults.buttonColorsPrimary(),
                cornerRadius = 18.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    if (syncing) "同步中…" else "同步到手环",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            if (progressText.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                Text(
                    progressText,
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(28.dp))
        }
    }

    // ---------- 编辑课程弹窗 ----------
    editCell?.let { cell ->
        val dow = cell.first
        val period = cell.second
        val existing = schedule.courses.firstOrNull { it.dow == dow && it.period == period }
        val nameState = remember(dow, period) { TextFieldState(existing?.name ?: "") }
        val locState = remember(dow, period) { TextFieldState(existing?.location ?: "") }
        var weekType by remember(dow, period) { mutableStateOf(existing?.week ?: 0) }

        OverlayDialog(
            show = true,
            title = "第${period}节 · 周${dayNames[dow - 1]}",
            onDismissRequest = { editCell = null }
        ) {
            Column {
                TextField(
                    state = nameState,
                    label = "课程名称",
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    state = locState,
                    label = "上课地点（可选）",
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                TabRow(
                    tabs = weekTabs,
                    selectedTabIndex = weekType.coerceIn(0, 2),
                    onTabSelected = { weekType = it }
                )
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (existing != null) {
                        TextButton("删除", onClick = {
                            save(
                                schedule.copy(
                                    courses = schedule.courses
                                        .filterNot { it.dow == dow && it.period == period }
                                        .toMutableList()
                                )
                            )
                            editCell = null
                        }, modifier = Modifier.weight(1f))
                    }
                    TextButton("取消", onClick = { editCell = null }, modifier = Modifier.weight(1f))
                    Button(
                        onClick = {
                            val name = nameState.text.toString().trim()
                            if (name.isEmpty()) {
                                toast("请填写课程名称")
                            } else {
                                val newCourses = schedule.courses
                                    .filterNot { it.dow == dow && it.period == period }
                                    .toMutableList()
                                newCourses.add(
                                    Course(dow, period, name, locState.text.toString().trim(), weekType)
                                )
                                save(schedule.copy(courses = newCourses))
                                editCell = null
                            }
                        },
                        colors = ButtonDefaults.buttonColorsPrimary(),
                        modifier = Modifier.weight(1f)
                    ) { Text("保存") }
                }
            }
        }
    }

    // ---------- 节次时间弹窗 ----------
    if (showPeriods) {
        PeriodEditorDialog(
            schedule = schedule,
            onSave = { save(it) },
            onDismiss = { showPeriods = false },
            toast = ::toast
        )
    }

    // ---------- 清空确认 ----------
    if (showClear) {
        OverlayDialog(
            show = true,
            title = "清空课程表",
            summary = "将删除全部课程（保留节次时间设置）",
            onDismissRequest = { showClear = false }
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TextButton("取消", onClick = { showClear = false }, modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        save(schedule.copy(courses = mutableListOf()))
                        showClear = false
                        statusText = "课程已清空"
                    },
                    colors = ButtonDefaults.buttonColorsPrimary(),
                    modifier = Modifier.weight(1f)
                ) { Text("清空") }
            }
        }
    }
}

/** 节次时间编辑弹窗的行状态（各自持有独立的输入状态，避免重建时丢内容） */
private class PeriodRowState(val id: Int, start: String, end: String) {
    val startState = TextFieldState(start)
    val endState = TextFieldState(end)
}

@Composable
private fun PeriodEditorDialog(
    schedule: Schedule,
    onSave: (Schedule) -> Unit,
    onDismiss: () -> Unit,
    toast: (String) -> Unit
) {
    val rows = remember {
        schedule.periods.sortedBy { it.id }
            .map { PeriodRowState(it.id, it.start, it.end) }
            .toMutableStateList()
    }

    OverlayDialog(
        show = true,
        title = "节次时间",
        summary = "格式 HH:MM，添加后需重新同步到手环",
        onDismissRequest = { onDismiss() }
    ) {
        Column {
            rows.forEach { row ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "第${row.id}节",
                        fontSize = 14.sp,
                        modifier = Modifier.width(64.dp)
                    )
                    TextField(
                        state = row.startState,
                        label = "开始",
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    TextField(
                        state = row.endState,
                        label = "结束",
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(4.dp))
                    TextButton("删", onClick = {
                        if (rows.size > 1) rows.remove(row)
                        else toast("至少保留一节")
                    })
                }
                Spacer(Modifier.height(8.dp))
            }
            TextButton("添加一节", onClick = {
                val maxId = rows.maxOfOrNull { it.id } ?: 0
                rows.add(PeriodRowState(maxId + 1, "08:00", "08:45"))
            })
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TextButton("取消", onClick = { onDismiss() }, modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        var ok = true
                        var msg = ""
                        val newPeriods = mutableListOf<Period>()
                        for (r in rows) {
                            val s = r.startState.text.toString().trim()
                            val e = r.endState.text.toString().trim()
                            if (!timeRe.matches(s) || !timeRe.matches(e)) {
                                ok = false
                                msg = "第${r.id}节时间格式应为 HH:MM"
                                break
                            }
                            newPeriods.add(Period(r.id, s, e))
                        }
                        if (ok) {
                            onSave(schedule.copy(periods = newPeriods.sortedBy { it.id }.toMutableList()))
                            onDismiss()
                        } else {
                            toast(msg)
                        }
                    },
                    colors = ButtonDefaults.buttonColorsPrimary(),
                    modifier = Modifier.weight(1f)
                ) { Text("保存") }
            }
        }
    }
}
