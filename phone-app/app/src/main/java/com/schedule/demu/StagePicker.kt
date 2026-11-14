package com.schedule.demu

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.size
import top.yukonga.miuix.kmp.basic.NumberPicker

/** 学段定义：决定推荐的节次数、每节时长与作息形态 */
data class StageOption(
    val key: String,
    val title: String,
    val summary: String,
    val defaultMinutes: Int,
)

val stageOptions = listOf(
    StageOption("primary", "小学", "6 节 · 每节 40 分钟 · 课间 15 分钟", 40),
    StageOption("junior", "初中", "7 节 · 每节 45 分钟 · 通常有早读", 45),
    StageOption("senior", "高中", "8 节 · 每节 45 分钟 · 可加早晚自习", 45),
    StageOption("college", "大学", "4 个大节 · 每节 90 分钟 · 两节连排", 90),
)

fun stageTitle(key: String): String = stageOptions.firstOrNull { it.key == key }?.title ?: "未设置"

private fun fmtMinute(m: Int): String = "%02d:%02d".format(m / 60, m % 60)

/** 连续排课：跨午休自动跳过（12:00–14:00） */
private fun fillSlots(
    start: Int, count: Int, minutes: Int, gap: Int,
    noonFrom: Int = 12 * 60, noonTo: Int = 14 * 60,
): List<Pair<Int, Int>> {
    var cur = start
    val out = mutableListOf<Pair<Int, Int>>()
    repeat(count) {
        if (cur in noonFrom until noonTo) cur = noonTo
        out.add(cur to cur + minutes)
        cur += minutes + gap
    }
    return out
}

/**
 * 按学段 + 时长生成节次表。
 * 中小学：早读(可选) + 正课 + 午自习(可选) + 晚自习(可选)；
 * 大学：两节连排为一个 90 分钟大节。
 */
fun stageTemplate(
    stage: String,
    minutes: Int,
    morning: Boolean,
    noon: Boolean,
    evening: Boolean,
): MutableList<Period> {
    val ps = mutableListOf<Period>()
    var id = 0
    fun add(s: Int, e: Int, name: String) {
        id += 1
        ps.add(Period(id, fmtMinute(s), fmtMinute(e), name))
    }
    when (stage) {
        "primary" -> {
            if (morning) add(7 * 60 + 40, 8 * 60 + 0, "早读")
            fillSlots(8 * 60 + 20, 6, minutes, 15).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 1}节")
            }
            if (noon) add(12 * 60 + 40, 13 * 60 + 20, "午休")
            if (evening) {
                fillSlots(16 * 60, 2, minutes, 15).forEachIndexed { i, (s, e) ->
                    add(s, e, "课后服务${i + 1}")
                }
            }
        }
        "junior" -> {
            if (morning) add(7 * 60 + 30, 7 * 60 + 50, "早读")
            fillSlots(8 * 60, 7, minutes, 10).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 1}节")
            }
            if (noon) add(12 * 60 + 30, 13 * 60 + 10, "午自习")
            if (evening) {
                add(18 * 60 + 20, 18 * 60 + 40, "晚读")
                fillSlots(19 * 60, 2, minutes, 10).forEachIndexed { i, (s, e) ->
                    add(s, e, "晚自习${i + 1}")
                }
            }
        }
        "senior" -> {
            if (morning) add(7 * 60 + 30, 7 * 60 + 50, "早读")
            fillSlots(8 * 60, 4, minutes, 10).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 1}节")
            }
            if (noon) add(12 * 60 + 30, 13 * 60 + 10, "午自习")
            fillSlots(14 * 60, 4, minutes, 10).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 5}节")
            }
            if (evening) {
                add(18 * 60 + 20, 18 * 60 + 40, "晚读")
                fillSlots(19 * 60, 3, minutes, 10).forEachIndexed { i, (s, e) ->
                    add(s, e, "晚自习${i + 1}")
                }
            }
        }
        "college" -> {
            fillSlots(8 * 60, 2, 90, 20).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 1}大节")
            }
            fillSlots(14 * 60, 2, 90, 20).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 3}大节")
            }
            if (evening) {
                fillSlots(19 * 60, 1, 90, 10).forEach { (s, e) -> add(s, e, "晚课") }
            }
        }
        else -> {
            fillSlots(8 * 60, 8, minutes, 10).forEachIndexed { i, (s, e) ->
                add(s, e, "第${i + 1}节")
            }
        }
    }
    return ps
}

@Composable
private fun StageCard(
    option: StageOption,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val primary = MiuixTheme.colorScheme.primary
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .background(
                if (selected) primary.copy(alpha = 0.10f)
                else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.05f)
            )
            .border(
                width = 1.dp,
                color = if (selected) primary.copy(alpha = 0.75f) else androidx.compose.ui.graphics.Color.Transparent,
                shape = RoundedCornerShape(18.dp)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp, vertical = 13.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = option.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (selected) primary else MiuixTheme.colorScheme.onSurface,
                )
                if (selected) {
                    Spacer(Modifier.weight(1f))
                    Text("✓", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = primary)
                }
            }
            Spacer(Modifier.height(5.dp))
            Text(
                text = option.summary,
                fontSize = 11.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun Chip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val primary = MiuixTheme.colorScheme.primary
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(
                if (selected) primary.copy(alpha = 0.12f)
                else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.06f)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
            color = if (selected) primary else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.75f),
        )
    }
}

/**
 * 学段与作息选择：学段决定推荐节次；时长与早晚自习可覆盖。
 * 应用后替换节次表（已排课程保留，超出新节次数量的课程会被裁掉并提示）。
 */
@Composable
fun StagePickerDialog(
    currentStage: String,
    currentMinutes: Int,
    onApply: (stage: String, minutes: Int, morning: Boolean, noon: Boolean, evening: Boolean) -> Unit,
    onDismiss: () -> Unit,
    onOpenTune: (stage: String, minutes: Int, morningCount: Int, classCount: Int, noonCount: Int, eveningCount: Int) -> Unit = { _, _, _, _, _, _ -> },
) {
    var stage by remember { mutableStateOf(currentStage.ifBlank { "senior" }) }
    var minutes by remember { mutableStateOf(if (currentMinutes > 0) currentMinutes else 45) }
    var morning by remember { mutableStateOf(stage != "college") }
    var noon by remember { mutableStateOf(false) }
    var evening by remember { mutableStateOf(stage == "senior") }
    val preview = stageTemplate(stage, if (stage == "college") 90 else minutes, morning, noon, evening)

    SheetOverlay(
        title = "学段与作息",
        summary = "选学段套用推荐节次，之后可在「节次时间」逐节微调",
        onDismiss = onDismiss,
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(Modifier.weight(1f)) {
                StageCard(stageOptions[0], stage == "primary") { stage = "primary" }
            }
            Box(Modifier.weight(1f)) {
                StageCard(stageOptions[1], stage == "junior") { stage = "junior" }
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(Modifier.weight(1f)) {
                StageCard(stageOptions[2], stage == "senior") { stage = "senior" }
            }
            Box(Modifier.weight(1f)) {
                StageCard(stageOptions[3], stage == "college") { stage = "college" }
            }
        }

        if (stage == "college") {
            Spacer(Modifier.height(14.dp))
            Text(
                text = "大学按大节排（90 分钟一档，两节连排）",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth(),
            )
        } else {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "每节课时长",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("40 分钟", minutes == 40) { minutes = 40 }
                Chip("45 分钟", minutes == 45) { minutes = 45 }
                if (minutes != 40 && minutes != 45) {
                    Chip("$minutes 分钟", true) { }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = "作息形态",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("早读", morning) { morning = !morning }
                Chip("午自习", noon) { noon = !noon }
                Chip("晚自习", evening) { evening = !evening }
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            text = "将生成 ${preview.size} 个时段 · 第一节 ${preview.firstOrNull()?.start ?: "-"}",
            fontSize = 12.sp,
            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(12.dp))
        TextButton(
            "应用这套作息",
            onClick = {
                onApply(stage, if (stage == "college") 90 else minutes, morning, noon, evening)
            },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(10.dp))
        TextButton(
            "精细配置：改节数、改时间",
            onClick = {
                onOpenTune(
                    stage,
                    if (stage == "college") 90 else minutes,
                    if (morning) 1 else 0,
                    when (stage) {
                        "primary" -> 6
                        "junior" -> 7
                        "senior" -> 8
                        else -> 4
                    },
                    if (noon) 1 else 0,
                    if (evening) when (stage) { "senior" -> 3; "junior" -> 2; "primary" -> 2; else -> 1 } else 0,
                )
            },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "已排的课程会保留在对应节次；超出新节次的课程会被移除",
            fontSize = 11.sp,
            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

// ----------------------------------------------------------------------------
// 自定义作息：小早读/早读分开、课间与大课间可调、逐行改时间与时长（全部滚轮）
// ----------------------------------------------------------------------------

private data class TuneSlot(
    val name: String,
    val start: Int,
    val minutes: Int,
    val gapAfter: Int = 10,
) {
    val end: Int get() = start + minutes
}

/**
 * 生成自定义作息：
 * 小早读 15 分钟 → 早读 20 分钟 → 正课（跨午休跳 12:00–14:00，可插大课间）→ 午自习 → 晚自习。
 * prev 存在时按名称沿用用户已经调过的起始时间。
 */
private fun tuneBuild(
    stage: String,
    minutes: Int,
    classCount: Int,
    smallRead: Boolean,
    bigRead: Boolean,
    noon: Boolean,
    eveningCount: Int,
    defaultGap: Int,
    bigGapAfter: Int,
    bigGap: Int,
    prev: List<TuneSlot>? = null,
): List<TuneSlot> {
    val slots = mutableListOf<TuneSlot>()
    fun keep(name: String, fallback: Int): Int =
        prev?.firstOrNull { it.name == name }?.start ?: fallback

    var cur = 7 * 60 + 20
    if (smallRead) {
        slots.add(TuneSlot("小早读", keep("小早读", cur), 15, 5))
        cur += 15 + 5
    }
    if (bigRead) {
        if (!smallRead) cur = maxOf(cur, 7 * 60 + 35)
        slots.add(TuneSlot("早读", keep("早读", cur), 20, 5))
        cur += 20 + 5
    }

    if (stage == "college") {
        cur = keep("第1大节", 8 * 60)
        val am = (classCount + 1) / 2
        val pm = classCount - am
        repeat(am) { i ->
            slots.add(TuneSlot("第${i + 1}大节", cur, 90, bigGap))
            cur += 90 + bigGap
        }
        cur = keep("第${am + 1}大节", 14 * 60)
        repeat(pm) { i ->
            slots.add(TuneSlot("第${am + i + 1}大节", cur, 90, bigGap))
            cur += 90 + bigGap
        }
    } else {
        val base = if (stage == "primary") 8 * 60 + 20 else 8 * 60
        cur = maxOf(cur, keep("第1节", base))
        repeat(classCount) { i ->
            if (cur in 12 * 60 until 14 * 60) cur = 14 * 60
            val gap = if (bigGapAfter > 0 && i + 1 == bigGapAfter) bigGap else defaultGap
            slots.add(TuneSlot("第${i + 1}节", cur, minutes, gap))
            cur += minutes + gap
        }
    }

    if (noon) {
        slots.add(TuneSlot("午自习", keep("午自习", 12 * 60 + 30), 40, defaultGap))
    }
    if (eveningCount > 0) {
        cur = keep("晚自习1", maxOf(cur, 19 * 60))
        repeat(eveningCount) { i ->
            val name = if (eveningCount == 1) "晚自习" else "晚自习${i + 1}"
            val mins = if (stage == "college") 90 else minutes
            slots.add(TuneSlot(name, cur, mins, 10))
            cur += mins + 10
        }
    }
    return slots.sortedBy { it.start }
}

private fun tuneToPeriods(slots: List<TuneSlot>): MutableList<Period> =
    slots.mapIndexed { i, s -> Period(i + 1, fmtMinute(s.start), fmtMinute(s.end), s.name) }.toMutableList()

/** 从第 from 行开始，按上一行结束 + 课间顺延 */
private fun resequence(list: MutableList<TuneSlot>, from: Int) {
    for (j in (from + 1) until list.size) {
        val prev = list[j - 1]
        list[j] = list[j].copy(start = prev.end + prev.gapAfter)
    }
}

@Composable
private fun SectionLabel(text: String) {
    Spacer(Modifier.height(14.dp))
    Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun StepperRow(
    label: String,
    summary: String,
    value: Int,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit,
) {
    val primary = MiuixTheme.colorScheme.primary
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            if (summary.isNotBlank()) {
                Text(
                    summary,
                    fontSize = 11.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                )
            }
        }
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(50))
                .background(MiuixTheme.colorScheme.onSurface.copy(alpha = if (value > min) 0.08f else 0.04f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                ) { if (value > min) onChange(value - 1) },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                "−",
                fontSize = 15.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = if (value > min) 0.85f else 0.25f),
            )
        }
        Box(modifier = Modifier.width(38.dp), contentAlignment = Alignment.Center) {
            Text("$value", fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(50))
                .background(MiuixTheme.colorScheme.onSurface.copy(alpha = if (value < max) 0.08f else 0.04f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                ) { if (value < max) onChange(value + 1) },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                "+",
                fontSize = 15.sp,
                color = if (value < max) primary else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.25f),
            )
        }
    }
}

/** 一行：时段名 + 起止时间，点开改时间/时长/课间 */
@Composable
private fun TuneRow(
    slot: TuneSlot,
    index: Int,
    open: Boolean,
    onToggle: () -> Unit,
    onStartChange: (Int) -> Unit,
    onMinutesChange: (Int) -> Unit,
    onGapChange: (Int) -> Unit,
    onDelete: () -> Unit,
) {
    val primary = MiuixTheme.colorScheme.primary
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (open) primary.copy(alpha = 0.09f) else androidx.compose.ui.graphics.Color.Transparent
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onToggle,
                )
                .padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = slot.name,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.width(78.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "${fmtMinute(slot.start)} – ${fmtMinute(slot.end)}",
                fontSize = 13.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                modifier = Modifier.weight(1f),
            )
            Text(
                text = if (open) "收起" else "调整",
                fontSize = 12.sp,
                color = primary,
            )
        }
        if (open) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                NumberPicker(
                    value = slot.start / 60,
                    onValueChange = { h -> onStartChange(slot.start + (h - slot.start / 60) * 60) },
                    range = 0..23,
                    label = { "%02d".format(it) },
                    modifier = Modifier.weight(1f),
                    itemHeight = 34.dp,
                )
                Text(":", fontSize = 18.sp, fontWeight = FontWeight.Medium)
                NumberPicker(
                    value = (slot.start % 60) / 5,
                    onValueChange = { m -> onStartChange(slot.start + (m * 5) - (slot.start % 60)) },
                    range = 0..11,
                    label = { "%02d".format(it * 5) },
                    modifier = Modifier.weight(1f),
                    itemHeight = 34.dp,
                )
            }
            Text(
                "本节时长",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
            )
            Row(
                modifier = Modifier.padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                listOf(15, 20, 30, 40, 45).forEach { m ->
                    Chip("$m 分", slot.minutes == m) { onMinutesChange(m) }
                }
            }
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                listOf(50, 60, 90).forEach { m ->
                    Chip("$m", slot.minutes == m) { onMinutesChange(m) }
                }
                Spacer(Modifier.width(2.dp))
            }
            Text(
                "课后课间",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
            Row(
                modifier = Modifier.padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                listOf(0, 5, 10, 15, 20, 30).forEach { g ->
                    Chip("$g 分", slot.gapAfter == g) { onGapChange(g) }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TextButton(
                    "删除这一行",
                    onClick = onDelete,
                    modifier = Modifier.weight(1f),
                )
                TextButton(
                    "改好了",
                    onClick = onToggle,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

/**
 * 自定义作息面板：小早读/早读分开、课间与大课间、逐行滚轮改时间与时长（不做输入框）。
 */
@Composable
fun PeriodTuneDialog(
    stage: String,
    initialMinutes: Int,
    initialMorning: Int,
    initialClass: Int,
    initialNoon: Int,
    initialEvening: Int,
    onApply: (List<Period>, Int) -> Unit,
    onDismiss: () -> Unit,
) {
    var minutes by remember { mutableStateOf(if (stage == "college") 90 else initialMinutes) }
    var smallRead by remember { mutableStateOf(false) }
    var bigRead by remember { mutableStateOf(initialMorning > 0) }
    var classCount by remember {
        mutableStateOf(
            if (stage == "college") maxOf(2, initialClass.coerceAtMost(6))
            else initialClass.coerceIn(4, 12)
        )
    }
    var noon by remember { mutableStateOf(initialNoon > 0) }
    var evening by remember { mutableStateOf(initialEvening) }
    var defaultGap by remember { mutableStateOf(10) }
    var bigGapAfter by remember { mutableStateOf(0) }
    var bigGap by remember { mutableStateOf(20) }
    var slots by remember {
        mutableStateOf(
            tuneBuild(stage, minutes, classCount, smallRead, bigRead, noon, evening, defaultGap, bigGapAfter, bigGap)
        )
    }
    var editIndex by remember { mutableStateOf<Int?>(null) }
    val scroll = androidx.compose.foundation.rememberScrollState()

    fun rebuild() {
        slots = tuneBuild(
            stage, minutes, classCount, smallRead, bigRead, noon, evening,
            defaultGap, bigGapAfter, bigGap, slots
        )
        if (editIndex != null && editIndex!! >= slots.size) editIndex = null
    }

    SheetOverlay(
        title = "自定义作息",
        summary = "小早读/早读分开，课间和大课间也能单独设；每一行都能滚轮改",
        onDismiss = onDismiss,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 470.dp)
                .verticalScroll(scroll),
        ) {
            SectionLabel("早读")
            if (stage != "college") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("小早读 15 分钟", smallRead) { smallRead = !smallRead; rebuild() }
                    Chip("早读 20 分钟", bigRead) { bigRead = !bigRead; rebuild() }
                }
            } else {
                Text(
                    "大学没有早读，可在时间列表里手动加一节",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                )
            }

            SectionLabel("节数")
            StepperRow("正课", if (stage == "college") "大节，90 分钟" else "上午 + 下午", classCount, 4, if (stage == "college") 6 else 12) {
                classCount = it; rebuild()
            }
            StepperRow("晚自习", "可排到深夜，也能单独改每节时长", evening, 0, 5) {
                evening = it; rebuild()
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("午自习", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.weight(1f))
                Chip(if (noon) "有" else "无", noon) { noon = !noon; rebuild() }
            }

            if (stage != "college") {
                SectionLabel("默认课间")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("10 分钟", defaultGap == 10) { defaultGap = 10; rebuild() }
                    Chip("15 分钟", defaultGap == 15) { defaultGap = 15; rebuild() }
                }
                SectionLabel("大课间")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("没有", bigGapAfter == 0) { bigGapAfter = 0; rebuild() }
                    Chip("第 2 节后", bigGapAfter == 2) { bigGapAfter = 2; rebuild() }
                    Chip("第 3 节后", bigGapAfter == 3) { bigGapAfter = 3; rebuild() }
                }
                if (bigGapAfter > 0) {
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(20, 25, 30).forEach { g ->
                            Chip("$g 分钟", bigGap == g) { bigGap = g; rebuild() }
                        }
                    }
                }
                SectionLabel("每节课时长")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("40 分钟", minutes == 40) { minutes = 40; rebuild() }
                    Chip("45 分钟", minutes == 45) { minutes = 45; rebuild() }
                    Chip("50 分钟", minutes == 50) { minutes = 50; rebuild() }
                }
            }

            SectionLabel("时间（点任意一行调整）")
            slots.forEachIndexed { i, s ->
                TuneRow(
                    slot = s,
                    index = i,
                    open = editIndex == i,
                    onToggle = { editIndex = if (editIndex == i) null else i },
                    onStartChange = { ns ->
                        val list = slots.toMutableList()
                        list[i] = list[i].copy(start = ns)
                        resequence(list, i)
                        slots = list
                    },
                    onMinutesChange = { m ->
                        val list = slots.toMutableList()
                        list[i] = list[i].copy(minutes = m)
                        resequence(list, i)
                        slots = list
                    },
                    onGapChange = { g ->
                        val list = slots.toMutableList()
                        list[i] = list[i].copy(gapAfter = g)
                        resequence(list, i)
                        slots = list
                    },
                    onDelete = {
                        val list = slots.toMutableList()
                        list.removeAt(i)
                        if (i > 0) resequence(list, i - 1) else if (list.isNotEmpty()) resequence(list, 0)
                        slots = list
                        editIndex = null
                    },
                )
            }
            Spacer(Modifier.height(8.dp))
            TextButton(
                "＋ 在最后加一节（40 分钟）",
                onClick = {
                    val last = slots.lastOrNull()
                    val start = (last?.end ?: (19 * 60)) + (last?.gapAfter ?: 10)
                    slots = slots + TuneSlot("自定义时段", start, 40, 10)
                    editIndex = slots.lastIndex
                },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(4.dp))
        }

        Spacer(Modifier.height(8.dp))
        Text(
            text = "共 ${slots.size} 个时段 · ${fmtMinute(slots.firstOrNull()?.start ?: 0)} 开始 · ${fmtMinute(slots.lastOrNull()?.end ?: 0)} 结束",
            fontSize = 12.sp,
            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(10.dp))
        TextButton(
            "应用这套作息",
            onClick = { onApply(tuneToPeriods(slots), minutes) },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
