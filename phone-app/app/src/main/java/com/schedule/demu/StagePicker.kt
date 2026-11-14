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
// 自定义作息：改节数 + 滚轮改时间（不输入，只滚）
// ----------------------------------------------------------------------------

private data class TuneSlot(val name: String, val start: Int, val minutes: Int) {
    val end: Int get() = start + minutes
}

private fun tuneLabel(name: String, index: Int): String = name

/**
 * 生成自定义作息：
 * 早读（每节 20 分钟）、正课（跨午休自动跳 12:00–14:00）、午自习 40 分钟、晚自习（每节 minutes）。
 * 大学按大节 90 分钟，上午 2 个 + 下午 2 个。
 */
private fun tuneBuild(
    stage: String,
    minutes: Int,
    classCount: Int,
    morningCount: Int,
    noonCount: Int,
    eveningCount: Int,
    prev: List<TuneSlot>? = null,
): List<TuneSlot> {
    val slots = mutableListOf<TuneSlot>()
    fun keepStart(name: String, fallback: Int): Int =
        prev?.firstOrNull { it.name == name }?.start ?: fallback

    val gap = if (stage == "primary") 15 else 10
    var cur = 0

    if (morningCount > 0) {
        cur = keepStart("早读1", 7 * 60 + 30)
        repeat(morningCount) { i ->
            val name = if (morningCount == 1) "早读" else "早读${i + 1}"
            slots.add(TuneSlot(name, cur, 20))
            cur += 20 + 5
        }
    }

    if (stage == "college") {
        cur = keepStart("上午大节1", 8 * 60)
        val am = (classCount + 1) / 2
        val pm = classCount - am
        repeat(am) { i ->
            slots.add(TuneSlot("第${i + 1}大节", cur, 90))
            cur += 90 + 20
        }
        cur = keepStart("下午大节1", 14 * 60)
        repeat(pm) { i ->
            slots.add(TuneSlot("第${am + i + 1}大节", cur, 90))
            cur += 90 + 20
        }
    } else {
        val classStart = keepStart("第1节", if (stage == "primary") 8 * 60 + 20 else 8 * 60)
        cur = classStart
        repeat(classCount) { i ->
            if (cur in 12 * 60 until 14 * 60) cur = 14 * 60
            slots.add(TuneSlot("第${i + 1}节", cur, minutes))
            cur += minutes + gap
        }
    }

    if (noonCount > 0) {
        slots.add(TuneSlot("午自习", keepStart("午自习", 12 * 60 + 30), 40))
    }
    if (eveningCount > 0) {
        cur = keepStart("晚自习1", 19 * 60)
        repeat(eveningCount) { i ->
            val name = if (eveningCount == 1) "晚自习" else "晚自习${i + 1}"
            slots.add(TuneSlot(name, cur, if (stage == "college") 90 else minutes))
            cur += (if (stage == "college") 90 else minutes) + 10
        }
    }
    return slots.sortedBy { it.start }
}

private fun tuneToPeriods(slots: List<TuneSlot>): MutableList<Period> =
    slots.mapIndexed { i, s -> Period(i + 1, fmtMinute(s.start), fmtMinute(s.end), s.name) }.toMutableList()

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

/**
 * 自定义作息面板：节数步进 + 时长胶囊 + 时间行（点开用滚轮改，不做输入框）。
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
    var morning by remember { mutableStateOf(initialMorning) }
    var classCount by remember {
        mutableStateOf(
            if (stage == "college") maxOf(2, initialClass.coerceAtMost(6))
            else initialClass.coerceIn(4, 12)
        )
    }
    var noon by remember { mutableStateOf(initialNoon) }
    var evening by remember { mutableStateOf(initialEvening) }
    var slots by remember { mutableStateOf(tuneBuild(stage, minutes, classCount, morning, noon, evening)) }
    var editIndex by remember { mutableStateOf<Int?>(null) }
    val scroll = androidx.compose.foundation.rememberScrollState()

    fun rebuild() {
        slots = tuneBuild(stage, minutes, classCount, morning, noon, evening, slots)
        if (editIndex != null && editIndex!! >= slots.size) editIndex = null
    }

    SheetOverlay(
        title = "自定义作息",
        summary = "按你们学校实际调节数与时间；点任意一行可以滚轮改时间",
        onDismiss = onDismiss,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 460.dp)
                .verticalScroll(scroll),
        ) {
            SectionLabel("节数")
            StepperRow("早读", "每节 20 分钟，可 0 节", morning, 0, 3) { morning = it; rebuild() }
            StepperRow("正课", if (stage == "college") "大节，90 分钟" else "上午 + 下午", classCount, 4, if (stage == "college") 6 else 12) {
                classCount = it; rebuild()
            }
            StepperRow("午自习", "放在中午 12:30 后", noon, 0, 1) { noon = it; rebuild() }
            StepperRow("晚自习", "晚读 18:20 起，晚自习 19:00 起", evening, 0, 4) { evening = it; rebuild() }

            if (stage != "college") {
                SectionLabel("每节课时长")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("40 分钟", minutes == 40) { minutes = 40; rebuild() }
                    Chip("45 分钟", minutes == 45) { minutes = 45; rebuild() }
                    Chip("50 分钟", minutes == 50) { minutes = 50; rebuild() }
                }
            }

            SectionLabel("时间")
            slots.forEachIndexed { i, s ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (editIndex == i) MiuixTheme.colorScheme.primary.copy(alpha = 0.10f)
                            else androidx.compose.ui.graphics.Color.Transparent
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) { editIndex = if (editIndex == i) null else i }
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = s.name,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.width(76.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "${fmtMinute(s.start)} – ${fmtMinute(s.end)}",
                        fontSize = 13.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = if (editIndex == i) "收起" else "改",
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.primary,
                    )
                }
                if (editIndex == i) {
                    val hour = s.start / 60
                    val minuteTick = (s.start % 60) / 5
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        NumberPicker(
                            value = hour,
                            onValueChange = { h ->
                                val delta = (h - hour) * 60
                                val list = slots.toMutableList()
                                list[i] = list[i].copy(start = list[i].start + delta)
                                slots = list
                            },
                            range = 0..23,
                            label = { "%02d".format(it) },
                            modifier = Modifier.weight(1f),
                            itemHeight = 36.dp,
                        )
                        Text(":", fontSize = 18.sp, fontWeight = FontWeight.Medium)
                        NumberPicker(
                            value = minuteTick,
                            onValueChange = { m ->
                                val delta = (m * 5) - (slots[i].start % 60)
                                val list = slots.toMutableList()
                                list[i] = list[i].copy(start = list[i].start + delta)
                                slots = list
                            },
                            range = 0..11,
                            label = { "%02d".format(it * 5) },
                            modifier = Modifier.weight(1f),
                            itemHeight = 36.dp,
                        )
                    }
                    TextButton(
                        "这行改好了",
                        onClick = { editIndex = null },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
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
