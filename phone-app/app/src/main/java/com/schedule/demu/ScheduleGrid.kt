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
import top.yukonga.miuix.kmp.basic.TabRow
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 课表网格 —— 参照主流开源课程表（Timetable / 超级课程表）的周视图：
 * 左列节次时间，右侧 7 天网格；每门课按名称哈希取色，连续两行显示课程名 + 地点；
 * 空格显示浅色「+」，点任意格子进入编辑弹窗。
 */
private val gridDayNames = listOf("一", "二", "三", "四", "五", "六", "日")

private data class CourseTone(val bg: Color, val fg: Color)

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

private fun toneOf(name: String): CourseTone =
    courseTones[((name.hashCode() % courseTones.size) + courseTones.size) % courseTones.size]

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
    onWeekPrev: () -> Unit,
    onWeekNext: () -> Unit,
    onSettings: () -> Unit,
    onEditCell: (Int, Int) -> Unit,
) {
    val weekType = if (viewWeek != null) AbWeek.weekTypeOf(viewWeek) else schedule.curWeekType
    val sorted = schedule.periods.sortedBy { it.id }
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
                gridDayNames.forEachIndexed { i, d ->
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
                    (1..7).forEach { dow ->
                        val c = schedule.courses.firstOrNull {
                            it.dow == dow && it.period == p.id && courseVisibleIn(it, viewWeek, weekType)
                        }
                        val emptyTone = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.035f)
                        val tone = c?.let { toneOf(it.name) }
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
            Spacer(Modifier.height(10.dp))
            TextButton(
                "节次时间与课程时段",
                onClick = { onDismiss(); onOpenPeriods() },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
