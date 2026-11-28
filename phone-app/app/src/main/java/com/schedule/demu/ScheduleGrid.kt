package com.schedule.demu

import com.demu.glass.DemuGlassBar
import com.demu.glass.DemuGlassIconButton
import com.demu.glass.DemuGlassShape
import com.demu.glass.DemuGlassStyle
import com.demu.glass.demuGlass
import com.demu.glass.rememberDemuGlassBackdrop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.size

import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.basic.Switch
import top.yukonga.miuix.kmp.basic.TabRow
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.ChevronBackward
import top.yukonga.miuix.kmp.icon.extended.ChevronForward
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 课表网格 —— 参照主流开源课程表（Timetable / 超级课程表）的周视图：
 * 左列节次时间，右侧 7 天网格；每门课按名称哈希取色，连续两行显示课程名 + 地点；
 * 空格显示浅色「+」，点任意格子进入编辑弹窗。
 */
private val gridDayNames = listOf("一", "二", "三", "四", "五", "六", "日")

data class CourseTone(val bg: Color, val fg: Color)

private val courseTones = listOf(
    CourseTone(Color(0xFFE6EFFE), Color(0xFF1A52B8)),
    CourseTone(Color(0xFFFFEEDF), Color(0xFF9A5514)),
    CourseTone(Color(0xFFE4F6EC), Color(0xFF106B41)),
    CourseTone(Color(0xFFF2E9FE), Color(0xFF5E2FB4)),
    CourseTone(Color(0xFFFFE8E8), Color(0xFFA8322D)),
    CourseTone(Color(0xFFE3F5F7), Color(0xFF0A6470)),
    CourseTone(Color(0xFFFFF5DB), Color(0xFF87650A)),
    CourseTone(Color(0xFFEFF1F7), Color(0xFF3B4358))
)

fun courseToneOf(name: String, color: Int?): CourseTone {
    val idx = color ?: name.hashCode()
    return courseTones[((idx % courseTones.size) + courseTones.size) % courseTones.size]
}

fun courseToneCount(): Int = courseTones.size

/** 判断课程在指定教学周是否可见（weeks 优先，其次 week 三态） */
fun courseVisibleIn(course: Course, week: Int?, weekType: Int): Boolean {
    if (course.weeks != null && course.weeks.isNotEmpty()) {
        return week == null || course.weeks.contains(week)
    }
    // 未设学期起始日时 week 为 null，无法判断单双周 -> 不要隐藏课程，
    // 否则单/双周课会被两个分支都判 false，整天的课凭空消失（正在上课卡片也跟着不见了）
    return when (course.week) {
        1 -> weekType != 2
        2 -> weekType != 1
        else -> true
    }
}

/** 节次列显示名：早读/小早读/午自习/晚自习用名字，普通正课仍用序号 */
fun periodShortName(p: Period): String {
    val n = p.name.trim()
    if (n.isEmpty()) return p.id.toString()
    if (n.startsWith("第") && n.endsWith("节")) return p.id.toString()
    if (n.startsWith("第") && n.endsWith("大节")) return "大${p.id}"
    return if (n.length <= 4) n else n.take(4)
}

@Composable
fun ScheduleGridCard(
    schedule: Schedule,
    viewWeek: Int?,
    hideWeekend: Boolean = false,
    showOtherWeek: Boolean = true,
    onWeekPrev: () -> Unit,
    onWeekNext: () -> Unit,
    onSettings: () -> Unit,
    onEditCell: (Int, Int) -> Unit,
) {
    val weekType = if (viewWeek != null) AbWeek.weekTypeOf(viewWeek) else schedule.curWeekType
    val sorted = schedule.periods.sortedBy { it.id }
    // 智能隐藏周末：本周六、日都没有课时只画周一到周五
    val weekendHasCourse = schedule.courses.any {
        it.dow >= 6 && courseVisibleIn(it, viewWeek, weekType)
    }
    val dows = if (hideWeekend && !weekendHasCourse) (1..5) else (1..7)
    val radius = 12.dp

    Card(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
            // ---------- 周次切换条 ----------
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(
                    "‹",
                    onClick = onWeekPrev,
                    insideMargin = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                )
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = viewWeek?.let { "第 $it 周" } ?: "未设置学期起始日",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = when {
                            viewWeek == null && schedule.semesterStart != null -> "点击设置学期起始日"
                            viewWeek == null -> "设置后自动推算教学周"
                            weekType == 1 -> "单周"
                            weekType == 2 -> "双周"
                            else -> "每周"
                        },
                        fontSize = 11.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    )
                }
                TextButton(
                    "›",
                    onClick = onWeekNext,
                    insideMargin = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                )
                TextButton(
                    "设置",
                    onClick = onSettings,
                    insideMargin = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    textStyle = MiuixTheme.textStyles.body2,
                )
            }
            Spacer(Modifier.height(6.dp))

            // ---------- 表头：周一 … 周日 ----------
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(Modifier.width(42.dp))
                gridDayNames.take(dows.count()).forEachIndexed { i, d ->
                    Text(
                        text = "周$d",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 4.dp),
                    )
                }
            }
            Spacer(Modifier.height(2.dp))

            // ---------- 网格主体 ----------
            sorted.forEach { p ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp)
                ) {
                    // 节次列
                    Column(
                        modifier = Modifier.width(48.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = periodShortName(p),
                            fontSize = if (p.name.isNotBlank()) 11.5.sp else 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = p.start,
                            fontSize = 9.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            maxLines = 1,
                        )
                        Text(
                            text = p.end,
                            fontSize = 9.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                            maxLines = 1,
                        )
                    }
                    dows.forEach { dow ->
                        val c = schedule.courses.firstOrNull {
                            it.dow == dow && it.period == p.id &&
                                (showOtherWeek || courseVisibleIn(it, viewWeek, weekType))
                        }
                        val emptyTone = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.035f)
                        val tone = c?.let { courseToneOf(it.name, it.color) }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .padding(horizontal = 1.5.dp)
                                .background(tone?.bg ?: emptyTone, RoundedCornerShape(radius))
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                ) { onEditCell(dow, p.id) },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (c == null) {
                                Text(
                                    text = "+",
                                    fontSize = 15.sp,
                                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.18f),
                                )
                            } else {
                                Column(
                                    modifier = Modifier.padding(horizontal = 3.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(
                                        text = c.name,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = tone!!.fg,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    if (c.location.isNotBlank()) {
                                        Text(
                                            text = c.location,
                                            fontSize = 8.sp,
                                            color = tone.fg.copy(alpha = 0.65f),
                                            textAlign = TextAlign.Center,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/** 单双周 + 学期起始日 + 节次时间设置（点周次条「设置」打开） */
@Composable
fun ScheduleSettingsDialog(
    schedule: Schedule,
    weekMode: String,
    onWeekMode: (String) -> Unit,
    onSemesterStart: (String?) -> Unit,
    startState: TextFieldState,
    hideWeekend: Boolean,
    onHideWeekend: (Boolean) -> Unit,
    showOtherWeek: Boolean,
    onShowOtherWeek: (Boolean) -> Unit,
    onOpenPeriods: () -> Unit,
    onDismiss: () -> Unit,
    toast: (String) -> Unit,
) {
    SheetOverlay(title = "课表设置", onDismiss = onDismiss) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            // ---------- 单双周 ----------
            Column {
                SectionLabel("单双周（AB 周）")
                Spacer(Modifier.height(8.dp))
                val weekModes = listOf("auto" to "自动", "a" to "强制单周", "b" to "强制双周")
                TabRow(
                    tabs = weekModes.map { it.second },
                    selectedTabIndex = weekModes.indexOfFirst { it.first == weekMode }.coerceAtLeast(0),
                    height = 40.dp,
                    onTabSelected = { onWeekMode(weekModes[it].first) }
                )
            }

            // ---------- 学期起始日 ----------
            Column {
                SectionLabel("学期起始日")
                Spacer(Modifier.height(8.dp))
                TextField(
                    state = startState,
                    label = "yyyy-MM-dd（当学期第一个周一）",
                    insideMargin = DpSize(14.dp, 12.dp),
                    textStyle = MiuixTheme.textStyles.body1,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TextButton("设为本周一", onClick = {
                        val c = java.util.Calendar.getInstance()
                        c.add(java.util.Calendar.DAY_OF_YEAR, -(c.get(java.util.Calendar.DAY_OF_WEEK) + 5) % 7)
                        startState.setTextAndPlaceCursorAtEnd(AbWeek.format(c))
                    }, modifier = Modifier.weight(1f), insideMargin = PaddingValues(vertical = 10.dp))
                    TextButton("清除", onClick = {
                        startState.setTextAndPlaceCursorAtEnd("")
                    }, modifier = Modifier.weight(1f), insideMargin = PaddingValues(vertical = 10.dp))
                }
            }

            // ---------- 显示选项 ----------
            Card {
                Column {
                    SettingSwitchRow(
                        title = "智能隐藏周末",
                        summary = "周末没有课时只显示周一到周五",
                        checked = hideWeekend,
                        onCheckedChange = onHideWeekend,
                    )
                    SettingDivider()
                    SettingSwitchRow(
                        title = "显示非本周课程",
                        summary = "关闭后只显示当前周次生效的课程",
                        checked = showOtherWeek,
                        onCheckedChange = onShowOtherWeek,
                    )
                }
            }

            // ---------- 节次时间入口 ----------
            Card {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onDismiss(); onOpenPeriods() }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("节次时间与课程时段", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            "调整上下课时间与作息形态",
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                        )
                    }
                    Icon(
                        imageVector = MiuixIcons.Regular.ChevronForward,
                        contentDescription = null,
                        tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.35f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // ---------- 保存 ----------
            Button(
                onClick = {
                    val v = startState.text.toString().trim()
                    val ss = if (v.isEmpty()) null else if (Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(v) && AbWeek.parse(v) != null) v else {
                        toast("日期格式应为 yyyy-MM-dd"); return@Button
                    }
                    onSemesterStart(ss)
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColorsPrimary(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) { Text("保存", fontSize = 16.sp, fontWeight = FontWeight.Medium) }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text,
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.6f),
        modifier = Modifier.padding(start = 4.dp)
    )
}

@Composable
private fun SettingSwitchRow(
    title: String,
    summary: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(2.dp))
            Text(summary, fontSize = 12.sp, color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f))
        }
        Spacer(Modifier.width(12.dp))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun SettingDivider() {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(0.6.dp)
            .background(MiuixTheme.colorScheme.onSurface.copy(alpha = 0.12f))
    )
}

private data class TodayEntry(val course: Course, val period: Period, val startMin: Int, val endMin: Int)

private fun todayEpochKey(): Long {
    val c = java.util.Calendar.getInstance()
    return c.get(java.util.Calendar.YEAR).toLong() * 1000L + c.get(java.util.Calendar.DAY_OF_YEAR)
}

private fun nowMinutesOfDay(): Int {
    val c = java.util.Calendar.getInstance()
    return c.get(java.util.Calendar.HOUR_OF_DAY) * 60 + c.get(java.util.Calendar.MINUTE)
}

private fun parseMinute(t: String): Int? = runCatching {
    val a = t.split(":")
    a[0].toInt() * 60 + a[1].toInt()
}.getOrNull()

/** 今日页：当天课程按上午/下午/晚上分组，标注未开始 / 正在上课 / 已结束，可前后翻天 */
@Composable
fun TodayTabContent(
    schedule: Schedule,
    weekMode: String,
    dayOffset: Int,
    onDayChange: (Int) -> Unit,
    onEditCourse: (Int, Int) -> Unit,
    onOpenSettings: () -> Unit,
) {
    // 跨零点：日期用 dayEpoch 参与记忆化，隔夜后 dow / 日期自动跟上
    var dayEpoch by remember { mutableStateOf(todayEpochKey()) }
    val cal = remember(dayOffset, dayEpoch) {
        java.util.Calendar.getInstance().apply { add(java.util.Calendar.DAY_OF_YEAR, dayOffset) }
    }
    val dow = ((cal.get(java.util.Calendar.DAY_OF_WEEK) + 5) % 7) + 1
    val week = schedule.semesterStart?.let { runCatching { AbWeek.currentWeek(it, cal) }.getOrNull() }
        ?: schedule.curWeek?.takeIf { dayOffset == 0 }
    // 周型跟着「课表设置」里的单双周模式走，而不是无脑按周次奇偶
    val weekType = when (weekMode) {
        "a" -> 1
        "b" -> 2
        else -> if (week != null) AbWeek.weekTypeOf(week) else schedule.curWeekType
    }
    val entries = schedule.courses
        .filter { it.dow == dow }
        .mapNotNull { c ->
            val p = schedule.periods.firstOrNull { it.id == c.period } ?: return@mapNotNull null
            if (!courseVisibleIn(c, week, weekType)) return@mapNotNull null
            TodayEntry(c, p, parseMinute(p.start) ?: 0, parseMinute(p.end) ?: 0)
        }
        .sortedBy { it.startMin }

    // 实时分钟数：停留页面时"正在上课 / 已结束"会自己刷新
    var nowMinute by remember { mutableStateOf(nowMinutesOfDay()) }
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(30_000)
            nowMinute = nowMinutesOfDay()
            dayEpoch = todayEpochKey()
        }
    }
    fun stateOf(e: TodayEntry): String? = when {
        dayOffset < 0 -> "已结束"
        dayOffset > 0 -> "未开始"
        nowMinute < e.startMin -> "未开始"
        nowMinute < e.endMin -> "正在上课"
        else -> "已结束"
    }

    Column {
        DemuGlassBar(
            modifier = Modifier.fillMaxWidth(),
            style = DemuGlassStyle(edge = 5.dp, depth = 7.dp, tintAlpha = 0.10f),
        ) {
                DemuGlassIconButton(
                    onClick = { onDayChange(dayOffset - 1) },
                    size = 40.dp,
                    style = DemuGlassStyle(edge = 4.dp, depth = 5.dp, tintAlpha = 0.12f),
                ) {
                    Icon(
                        imageVector = MiuixIcons.Regular.ChevronBackward,
                        contentDescription = "前一天",
                        tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                        modifier = Modifier.size(20.dp),
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = when (dayOffset) {
                            0 -> "今天"
                            -1 -> "昨天"
                            1 -> "明天"
                            else -> "${cal.get(java.util.Calendar.MONTH) + 1} 月 ${cal.get(java.util.Calendar.DAY_OF_MONTH)} 日"
                        },
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = buildString {
                            append("周${gridDayNames[dow - 1]}")
                            append(" · ")
                            append("${cal.get(java.util.Calendar.MONTH) + 1}月${cal.get(java.util.Calendar.DAY_OF_MONTH)}日")
                            when {
                                week != null && week > 0 -> append(" · 第 $week 周")
                                schedule.semesterStart == null -> append(" · 未设学期起始日")
                            }
                        },
                        fontSize = 11.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    )
                }
                DemuGlassIconButton(
                    onClick = { onDayChange(dayOffset + 1) },
                    size = 40.dp,
                    style = DemuGlassStyle(edge = 4.dp, depth = 5.dp, tintAlpha = 0.12f),
                ) {
                    Icon(
                        imageVector = MiuixIcons.Regular.ChevronForward,
                        contentDescription = "后一天",
                        tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                        modifier = Modifier.size(20.dp),
                    )
                }
                if (dayOffset != 0) {
                    TextButton(
                        "今天",
                        onClick = { onDayChange(0) },
                        insideMargin = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        textStyle = MiuixTheme.textStyles.body2,
                    )
                }
        }

        // ---------- 此刻摘要：正在上课 / 下一节 / 今天已结束 ----------
        if (dayOffset == 0 && entries.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            val ongoing = entries.firstOrNull { nowMinute in it.startMin until it.endMin }
            val next = entries.firstOrNull { it.startMin > nowMinute }
            val target = ongoing ?: next
            val accent = target?.let { courseToneOf(it.course.name, it.course.color).fg }
                ?: MiuixTheme.colorScheme.onSurface.copy(alpha = 0.35f)
            val progress = if (ongoing != null) {
                val total = (ongoing.endMin - ongoing.startMin).coerceAtLeast(1)
                ((nowMinute - ongoing.startMin).toFloat() / total).coerceIn(0f, 1f)
            } else 0f

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .demuGlass(
                    DemuGlassStyle(edge = 6.dp, depth = 10.dp, tintAlpha = 0.09f),
                    DemuGlassShape.Rounded(26.dp),
                )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) { target?.let { onEditCourse(dow, it.period.id) } }
                    .padding(horizontal = 18.dp, vertical = 14.dp),
            ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier
                                .size(7.dp)
                                .background(accent, CircleShape)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = when {
                                ongoing != null -> "正在上课"
                                next != null -> "下一节"
                                else -> "今天的课结束了"
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = accent,
                        )
                        Spacer(Modifier.weight(1f))
                        if (target != null) {
                            Text(
                                text = "${periodShortName(target.period)}节 · ${target.period.start}-${target.period.end}",
                                fontSize = 11.sp,
                                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                            )
                        }
                    }

                    if (target != null) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = target.course.name.ifBlank { "特殊课程" },
                            fontSize = 25.sp,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = buildString {
                                if (target.course.teacher.isNotBlank()) {
                                    append(target.course.teacher)
                                    append("　")
                                }
                                if (target.course.location.isNotBlank()) append(target.course.location)
                            }.ifBlank { if (ongoing != null) "正在教室上课" else "即将开始" },
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )

                        Spacer(Modifier.height(12.dp))
                        if (ongoing != null) {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .background(
                                        MiuixTheme.colorScheme.onSurface.copy(alpha = 0.08f),
                                        RoundedCornerShape(2.dp),
                                    )
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxWidth(progress)
                                        .fillMaxHeight()
                                        .background(accent, RoundedCornerShape(2.dp))
                                )
                            }
                            Spacer(Modifier.height(7.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "已上 ${nowMinute - ongoing.startMin} 分钟",
                                    fontSize = 11.sp,
                                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                                )
                                Spacer(Modifier.weight(1f))
                                Text(
                                    text = "还剩 ${ongoing.endMin - nowMinute} 分钟",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = accent,
                                )
                            }
                        } else if (next != null) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "${next.startMin - nowMinute} 分钟后开始",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = accent,
                                )
                                Spacer(Modifier.weight(1f))
                                Text(
                                    text = next.period.start,
                                    fontSize = 12.sp,
                                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                                )
                            }
                        }
                    } else {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "今天没有更多课了，好好休息",
                            fontSize = 13.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        )
                    }
            }
        }

        Spacer(Modifier.height(10.dp))

        if (entries.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = if (dow >= 6) "周末没有课" else "今天没有课",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (schedule.semesterStart == null)
                            "在「课表设置」里填学期起始日，即可按周过滤课程"
                        else "点右下「课表」可以安排课程",
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    )
                }
            }
        } else {
            val groups = listOf("上午" to (0 until 12), "下午" to (12 until 18), "晚上" to (18..24))
            groups.forEach { (label, hours) ->
                val items = entries.filter { it.startMin / 60 in hours }
                if (items.isEmpty()) return@forEach
                Spacer(Modifier.height(2.dp))
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
                )
                Card(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        items.forEach { e ->
                            val c = e.course
                            val tone = courseToneOf(c.name, c.color)
                            val st = stateOf(e)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 7.dp)
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                    ) { onEditCourse(c.dow, c.period) },
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.width(46.dp)) {
                                    Text(e.period.start, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                    Text(
                                        e.period.end,
                                        fontSize = 10.sp,
                                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(tone.bg, RoundedCornerShape(14.dp))
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                ) {
                                    Column {
                                        Text(
                                            text = c.name.ifBlank { "特殊课程" },
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = tone.fg,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        val sub = listOfNotNull(
                                            c.location.takeIf { it.isNotBlank() },
                                            c.teacher.takeIf { it.isNotBlank() },
                                            e.period.name.takeIf { it.isNotBlank() },
                                        ).joinToString(" · ")
                                        if (sub.isNotEmpty()) {
                                            Text(
                                                text = sub,
                                                fontSize = 11.sp,
                                                color = tone.fg.copy(alpha = 0.7f),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        }
                                    }
                                }
                                if (st != null) {
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = st,
                                        fontSize = 11.sp,
                                        color = if (st == "正在上课") MiuixTheme.colorScheme.primary
                                        else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        TextButton(
            "课表与节次设置",
            onClick = onOpenSettings,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
