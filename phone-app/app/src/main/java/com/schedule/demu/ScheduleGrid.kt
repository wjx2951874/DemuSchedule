package com.schedule.demu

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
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
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.basic.Switch
import top.yukonga.miuix.kmp.basic.TabRow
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
    return when (course.week) {
        1 -> weekType == 1
        2 -> weekType == 2
        else -> true
    }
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
                        modifier = Modifier.width(42.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = p.id.toString(),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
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
        Column {
            Text(
                "单双周（AB 周）",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
            )
            Spacer(Modifier.height(6.dp))
            val weekModes = listOf("auto" to "自动", "a" to "强制单周", "b" to "强制双周")
            TabRow(
                tabs = weekModes.map { it.second },
                selectedTabIndex = weekModes.indexOfFirst { it.first == weekMode }.coerceAtLeast(0),
                height = 32.dp,
                onTabSelected = { onWeekMode(weekModes[it].first) }
            )
            Spacer(Modifier.height(12.dp))
            TextField(
                state = startState,
                label = "学期起始日（周一，如 2026-02-23）",
                insideMargin = DpSize(12.dp, 6.dp),
                textStyle = MiuixTheme.textStyles.body2,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton("设为本周一", onClick = {
                    val c = java.util.Calendar.getInstance()
                    c.add(java.util.Calendar.DAY_OF_YEAR, -(c.get(java.util.Calendar.DAY_OF_WEEK) + 5) % 7)
                    startState.setTextAndPlaceCursorAtEnd(AbWeek.format(c))
                }, modifier = Modifier.weight(1f))
                TextButton("清除", onClick = {
                    startState.setTextAndPlaceCursorAtEnd("")
                }, modifier = Modifier.weight(1f))
            }
            Spacer(Modifier.height(8.dp))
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
                modifier = Modifier.fillMaxWidth()
            ) { Text("保存") }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("智能隐藏周末", fontSize = 14.sp)
                    Text(
                        "周末没有课时只显示周一到周五",
                        fontSize = 11.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    )
                }
                Switch(checked = hideWeekend, onCheckedChange = onHideWeekend)
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("显示非本周课程", fontSize = 14.sp)
                    Text(
                        "关闭后只显示当前周次生效的课程",
                        fontSize = 11.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    )
                }
                Switch(checked = showOtherWeek, onCheckedChange = onShowOtherWeek)
            }
            Spacer(Modifier.height(10.dp))
            TextButton(
                "节次时间与课程时段",
                onClick = { onDismiss(); onOpenPeriods() },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/** 今日页：当天课程按上午/下午/晚上分组，标注未开始 / 正在上课 / 已结束，可前后翻天 */
@Composable
fun TodayTabContent(
    schedule: Schedule,
    dayOffset: Int,
    onDayChange: (Int) -> Unit,
    onEditCourse: (Int, Int) -> Unit,
    onOpenSettings: () -> Unit,
) {
    val cal = remember(dayOffset) {
        java.util.Calendar.getInstance().apply { add(java.util.Calendar.DAY_OF_YEAR, dayOffset) }
    }
    val dow = ((cal.get(java.util.Calendar.DAY_OF_WEEK) + 5) % 7) + 1
    val week = schedule.semesterStart?.let { runCatching { AbWeek.currentWeek(it, cal) }.getOrNull() }
    val weekType = week?.let { AbWeek.weekTypeOf(it) } ?: schedule.curWeekType
    val dayCourses = schedule.courses
        .filter { it.dow == dow && courseVisibleIn(it, week, weekType) }
        .sortedBy { it.period }

    val nowMin = remember(dayOffset) {
        val c = java.util.Calendar.getInstance()
        c.get(java.util.Calendar.HOUR_OF_DAY) * 60 + c.get(java.util.Calendar.MINUTE)
    }
    fun toMin(t: String): Int? = runCatching {
        val p = t.split(":")
        p[0].toInt() * 60 + p[1].toInt()
    }.getOrNull()

    fun stateOf(p: Period): String? {
        if (dayOffset != 0) return if (dayOffset < 0) "已结束" else "未开始"
        val s0 = toMin(p.start) ?: return null
        val e0 = toMin(p.end) ?: return null
        return when {
            nowMin < s0 -> "未开始"
            nowMin in s0 until e0 -> "正在上课"
            else -> "已结束"
        }
    }

    Column {
        Card(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(
                    "‹",
                    onClick = { onDayChange(dayOffset - 1) },
                    insideMargin = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                )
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
                            if (week != null && week > 0) append(" · 第 $week 周")
                        },
                        fontSize = 11.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    )
                }
                TextButton(
                    "›",
                    onClick = { onDayChange(dayOffset + 1) },
                    insideMargin = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                )
                if (dayOffset != 0) {
                    TextButton(
                        "今天",
                        onClick = { onDayChange(0) },
                        insideMargin = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        textStyle = MiuixTheme.textStyles.body2,
                    )
                }
            }
        }
        Spacer(Modifier.height(10.dp))

        if (dayCourses.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("今天没有课", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (week == null) "先在课表设置里填学期起始日，才能按周过滤" else "点右侧「课表」可以安排课程",
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    )
                }
            }
            return@Column
        }

        val groups = listOf("上午" to (0 until 12), "下午" to (12 until 18), "晚上" to (18..24))
        groups.forEach { (label, hours) ->
            val items = dayCourses.filter { c ->
                val p = schedule.periods.firstOrNull { it.id == c.period } ?: return@filter false
                (toMin(p.start) ?: 0) / 60 in hours
            }
            if (items.isEmpty()) return@forEach
            Spacer(Modifier.height(8.dp))
            Text(
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            )
            Card(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                    items.forEach { c ->
                        val p = schedule.periods.firstOrNull { it.id == c.period } ?: return@forEach
                        val tone = courseToneOf(c.name, c.color)
                        val st = stateOf(p)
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
                                Text(p.start, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                Text(
                                    p.end,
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
                                        text = if (c.name.isBlank()) "特殊课程" else c.name,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = tone.fg,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    val sub = listOfNotNull(
                                        c.location.takeIf { it.isNotBlank() },
                                        c.teacher.takeIf { it.isNotBlank() },
                                        p.name.takeIf { it.isNotBlank() } ?: "第${p.id}节",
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
                                    color = when (st) {
                                        "正在上课" -> MiuixTheme.colorScheme.primary
                                        else -> MiuixTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                                    },
                                )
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
