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
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.NumberPicker

/** 学段定义：决定推荐的节次数、每节时长与作息形态 */
data class StageOption(
    val key: String,
    val title: String,
    val summary: String,
    val defaultMinutes: Int,
)

val stageOptions = listOf(
    StageOption("primary", "小学", "", 40),
    StageOption("junior", "初中", "", 45),
    StageOption("senior", "高中", "", 45),
    StageOption("college", "大学", "", 45),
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
    val cfg = when (stage) {
        "primary" -> TuneConfig(
            stage = "primary", classMinutes = minutes, classCount = 6, defaultGap = 15,
            classStart = 8 * 60 + 20, afternoonStart = 14 * 60,
            bigReadCount = if (morning) 1 else 0, bigReadMinutes = 20, bigReadStart = 7 * 60 + 40,
            noonCount = if (noon) 1 else 0, noonMinutes = 40,
            eveningCount = 0,
        )
        "junior" -> TuneConfig(
            stage = "junior", classMinutes = minutes, classCount = 7, defaultGap = 10,
            classStart = 8 * 60, afternoonStart = 14 * 60,
            bigReadCount = if (morning) 1 else 0, bigReadMinutes = 20, bigReadStart = 7 * 60 + 30,
            noonCount = if (noon) 1 else 0, noonMinutes = 40,
            eveningCount = if (evening) 2 else 0, eveningMinutes = minutes, eveningStart = 19 * 60,
        )
        "senior" -> TuneConfig(
            stage = "senior", classMinutes = minutes, classCount = 8, defaultGap = 10,
            classStart = 8 * 60, afternoonStart = 14 * 60,
            bigReadCount = if (morning) 1 else 0, bigReadMinutes = 20, bigReadStart = 7 * 60 + 30,
            noonCount = if (noon) 1 else 0, noonMinutes = 40,
            eveningCount = if (evening) 3 else 0, eveningMinutes = minutes, eveningStart = 19 * 60,
        )
        else -> TuneConfig(
            stage = "college", classMinutes = minutes, classCount = 4, defaultGap = 20,
            classStart = 8 * 60, afternoonStart = 14 * 60,
            noonCount = if (noon) 1 else 0, noonMinutes = 40,
            eveningCount = if (evening) 1 else 0, eveningMinutes = minutes, eveningStart = 19 * 60,
        )
    }
    return tuneToPeriods(tuneBuild(cfg))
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
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = option.title,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (selected) primary else MiuixTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.weight(1f))
            if (selected) {
                Text("✓", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = primary)
            }
        }
    }
}

/** 胶囊行：宽度不够自动换行，不会被裁掉 */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun ChipRow(content: @Composable () -> Unit) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) { content() }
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
    val preview = stageTemplate(stage, minutes, morning, noon, evening)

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
                text = "一小节时长（各校不一样，按你们学校的填；两小节连排为一大节）",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            MinutesPicker(listOf(40, 45, 50), minutes) { minutes = it }
            Spacer(Modifier.height(16.dp))
            Text(
                text = "作息形态",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            ChipRow {
                Chip("午自习", noon) { noon = !noon }
                Chip("晚课", evening) { evening = !evening }
            }
        } else {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "每节课时长",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            MinutesPicker(listOf(40, 45, 50), minutes) { minutes = it }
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
                onApply(stage, minutes, morning, noon, evening)
            },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(10.dp))
        TextButton(
            "精细配置：改节数、改时间",
            onClick = {
                onOpenTune(
                    stage,
                    minutes,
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
// 自定义作息：小早读/早读/正课/午自习/晚自习 各自独立；时间与时长全部可调、可自定义分钟
// ----------------------------------------------------------------------------

private data class TuneSlot(
    val name: String,
    val start: Int,
    val minutes: Int,
    val gapAfter: Int = 10,
) {
    val end: Int get() = start + minutes
}

private data class TuneConfig(
    val stage: String = "senior",
    // 小早读
    val smallReadCount: Int = 0,
    val smallReadMinutes: Int = 15,
    val smallReadStart: Int = 7 * 60 + 20,
    // 早读
    val bigReadCount: Int = 1,
    val bigReadMinutes: Int = 20,
    val bigReadStart: Int = 7 * 60 + 40,
    // 正课
    val classStart: Int = 8 * 60,
    val classMinutes: Int = 45,
    val classCount: Int = 8,
    val defaultGap: Int = 10,
    val amBigGapAfter: Int = 0,   // 上午第几节后（0=无）
    val amBigGap: Int = 20,
    val pmBigGapAfter: Int = 0,   // 下午第几节后（0=无，按下午第一节算 1）
    val pmBigGap: Int = 20,
    val afternoonStart: Int = 14 * 60,
    // 午自习
    val noonCount: Int = 0,
    val noonMinutes: Int = 40,
    // 晚自习
    val eveningCount: Int = 0,
    val eveningMinutes: Int = 45,
    val eveningGap: Int = 10,
    val eveningStart: Int = 19 * 60,
)

/**
 * 按配置生成时段表。prev 存在时按名称沿用用户已经调过的时间，
 * 所以改参数不会冲掉手动微调过的时间。
 */
private fun tuneBuild(cfg: TuneConfig, prev: List<TuneSlot>? = null): List<TuneSlot> {
    val slots = mutableListOf<TuneSlot>()
    fun keep(name: String, fallback: Int): Int =
        prev?.firstOrNull { it.name == name }?.start ?: fallback

    if (cfg.smallReadCount > 0) {
        var cur = keep("小早读1", cfg.smallReadStart)
        repeat(cfg.smallReadCount) { i ->
            val name = if (cfg.smallReadCount == 1) "小早读" else "小早读${i + 1}"
            slots.add(TuneSlot(name, cur, cfg.smallReadMinutes, 5))
            cur += cfg.smallReadMinutes + 5
        }
    }
    if (cfg.bigReadCount > 0) {
        var cur = keep("早读1", cfg.bigReadStart)
        repeat(cfg.bigReadCount) { i ->
            val name = if (cfg.bigReadCount == 1) "早读" else "早读${i + 1}"
            slots.add(TuneSlot(name, cur, cfg.bigReadMinutes, 5))
            cur += cfg.bigReadMinutes + 5
        }
    }

    if (cfg.stage == "college") {
        // 大学：一小节 classMinutes 分钟，两小节连排成一大节
        val big = cfg.classMinutes * 2
        var cur = keep("第1大节", cfg.classStart)
        val am = (cfg.classCount + 1) / 2
        repeat(am) { i ->
            slots.add(TuneSlot("第${i + 1}大节", cur, big, cfg.defaultGap))
            cur += big + cfg.defaultGap
        }
        cur = keep("第${am + 1}大节", cfg.afternoonStart)
        repeat(cfg.classCount - am) { i ->
            slots.add(TuneSlot("第${am + i + 1}大节", cur, big, cfg.defaultGap))
            cur += big + cfg.defaultGap
        }
    } else {
        var cur = keep("第1节", cfg.classStart)
        var pmIndex = 0
        repeat(cfg.classCount) { i ->
            if (cur in 12 * 60 until cfg.afternoonStart) cur = cfg.afternoonStart
            val am = cur < cfg.afternoonStart + 60
            val gap = when {
                am && cfg.amBigGapAfter > 0 && i + 1 == cfg.amBigGapAfter -> cfg.amBigGap
                !am && cfg.pmBigGapAfter > 0 && pmIndex + 1 == cfg.pmBigGapAfter -> cfg.pmBigGap
                else -> cfg.defaultGap
            }
            slots.add(TuneSlot("第${i + 1}节", cur, cfg.classMinutes, gap))
            if (!am) pmIndex += 1
            cur += cfg.classMinutes + gap
        }
    }

    if (cfg.noonCount > 0) {
        slots.add(TuneSlot("午自习", keep("午自习", 12 * 60 + 30), cfg.noonMinutes, cfg.defaultGap))
    }
    if (cfg.eveningCount > 0) {
        var cur = keep("晚自习1", cfg.eveningStart)
        repeat(cfg.eveningCount) { i ->
            val name = if (cfg.eveningCount == 1) "晚自习" else "晚自习${i + 1}"
            slots.add(TuneSlot(name, cur, cfg.eveningMinutes, cfg.eveningGap))
            cur += cfg.eveningMinutes + cfg.eveningGap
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
            .padding(vertical = 4.dp),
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

/** 分钟选择：固定档位 + 自定义（小输入框，只输数字） */
@Composable
private fun MinutesPicker(
    values: List<Int>,
    current: Int,
    zeroLabel: String? = null,
    onPick: (Int) -> Unit,
) {
    var customOpen by remember { mutableStateOf(false) }
    var input by remember { mutableStateOf("") }
    val inValues = current in values || (current == 0 && zeroLabel != null)
    ChipRow {
        values.forEach { v ->
            Chip(
                label = if (v == 0 && zeroLabel != null) zeroLabel else "$v 分",
                selected = !customOpen && current == v,
            ) { customOpen = false; onPick(v) }
        }
        Chip(
            if (customOpen || (!inValues && !(current == 0 && zeroLabel != null))) "自定义 · ${current} 分" else "自定义",
            customOpen,
        ) { customOpen = !customOpen }
    }
    if (customOpen) {
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            BasicTextField(
                value = input,
                onValueChange = { t -> input = t.filter { it.isDigit() }.take(3) },
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(
                    fontSize = 15.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = MiuixTheme.colorScheme.onSurface,
                ),
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                ),
                modifier = Modifier
                    .width(96.dp)
                    .height(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MiuixTheme.colorScheme.onSurface.copy(alpha = 0.07f)),
                decorationBox = { inner ->
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        if (input.isEmpty()) {
                            Text(
                                "分钟",
                                fontSize = 13.sp,
                                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            )
                        }
                        inner()
                    }
                },
            )
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .height(40.dp)
                    .width(64.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MiuixTheme.colorScheme.primary.copy(alpha = 0.14f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) {
                        val v = input.toIntOrNull() ?: 0
                        if (v in 0..300) {
                            onPick(v)
                            customOpen = false
                            input = ""
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    "确定",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MiuixTheme.colorScheme.primary,
                )
            }
        }
    }
}

/** 小米风时间选择：两列滚轮 + 跨行高亮 + 上下淡出；确认后才提交 */
@Composable
private fun WheelTimePicker(
    value: Int,
    onValueChange: (Int) -> Unit,
) {
    val primary = MiuixTheme.colorScheme.primary
    val bg = top.yukonga.miuix.kmp.layout.DialogDefaults.backgroundColor()
    var hour by remember(value) { mutableStateOf(value / 60) }
    var minute by remember(value) { mutableStateOf((value % 60) / 5) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        Box(
            Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .height(40.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(primary.copy(alpha = 0.08f))
        )
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            WheelColumn(
                values = (0..23).toList(),
                selected = hour,
                label = { "%02d".format(it) },
                onSelect = { v -> hour = v; onValueChange(hour * 60 + minute * 5) },
                modifier = Modifier.weight(1f),
                chrome = false,
            )
            Text(
                ":",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.padding(horizontal = 2.dp),
            )
            WheelColumn(
                values = (0..11).toList(),
                selected = minute,
                label = { "%02d".format(it * 5) },
                onSelect = { v -> minute = v; onValueChange(hour * 60 + minute * 5) },
                modifier = Modifier.weight(1f),
                chrome = false,
            )
        }
        Box(
            Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .height(46.dp)
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        listOf(bg, bg.copy(alpha = 0f))
                    )
                )
        )
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(46.dp)
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        listOf(bg.copy(alpha = 0f), bg)
                    )
                )
        )
    }
}

/** 一行时间：点开后展开滚轮，上面有取消/确认，点确认才生效 */
@Composable
private fun TimeRow(
    label: String,
    value: Int,
    opened: Boolean,
    onOpen: () -> Unit,
    onConfirm: (Int) -> Unit,
    onCancel: () -> Unit,
) {
    val primary = MiuixTheme.colorScheme.primary
    var draft by remember(value, opened) { mutableStateOf(value) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (opened) primary.copy(alpha = 0.08f)
                else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.05f)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                ) { if (!opened) onOpen() }
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(label, fontSize = 13.sp, color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.65f))
            Spacer(Modifier.weight(1f))
            Text(
                fmtMinute(if (opened) draft else value),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = if (opened) primary else MiuixTheme.colorScheme.onSurface,
            )
            if (!opened) {
                Spacer(Modifier.width(8.dp))
                Text("滚轮改", fontSize = 11.sp, color = primary.copy(alpha = 0.75f))
            }
        }
        if (opened) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 8.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    "上下滑动选择",
                    fontSize = 11.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    modifier = Modifier.weight(1f),
                )
                Text(
                    "取消",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onCancel,
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "确认",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = primary,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(primary.copy(alpha = 0.12f))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onConfirm(draft) },
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
            WheelTimePicker(draft) { draft = it }
        }
    }
}

/** 时间列表里的一行：时段名 + 起止时间，点开改时长/课间/时间 */
@Composable
private fun TuneRow(
    slot: TuneSlot,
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
            WheelTimePicker(slot.start) { onStartChange(it) }
            Text(
                "本节时长",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
            )
            MinutesPicker(listOf(15, 20, 30, 45), slot.minutes) { onMinutesChange(it) }
            Spacer(Modifier.height(6.dp))
            ChipRow {
                listOf(40, 50, 90).forEach { m ->
                    Chip("$m 分", slot.minutes == m) { onMinutesChange(m) }
                }
            }
            Text(
                "课后课间",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
            ChipRow {
                listOf(0, 5, 10, 15, 20).forEach { g ->
                    Chip("$g 分", slot.gapAfter == g) { onGapChange(g) }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TextButton("删除这一行", onClick = onDelete, modifier = Modifier.weight(1f))
                TextButton("改好了", onClick = onToggle, modifier = Modifier.weight(1f))
            }
        }
    }
}

/**
 * 自定义作息面板：
 * 小早读 / 早读 / 正课 / 午自习 / 晚自习 五个区块，每个区块有自己的节数、时长、起始时间；
 * 上午大课间与下午大课间分开设；所有时间滚轮改，所有分钟值都能自定义。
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
    var cfg by remember {
        mutableStateOf(
            TuneConfig(
                stage = stage,
                classMinutes = if (initialMinutes > 0) initialMinutes else 45,
                classCount = if (stage == "college") maxOf(2, initialClass.coerceAtMost(6)) else initialClass.coerceIn(4, 12),
                bigReadCount = if (initialMorning > 0 && stage != "college") 1 else 0,
                noonCount = if (initialNoon > 0) 1 else 0,
                eveningCount = initialEvening,
                eveningMinutes = if (stage == "college") 90 else initialMinutes,
                classStart = if (stage == "primary") 8 * 60 + 20 else 8 * 60,
            )
        )
    }
    var slots by remember { mutableStateOf(tuneBuild(cfg)) }
    var editIndex by remember { mutableStateOf<Int?>(null) }
    var openTime by remember { mutableStateOf<String?>(null) }
    val scroll = androidx.compose.foundation.rememberScrollState()

    fun apply(newCfg: TuneConfig) {
        cfg = newCfg
        slots = tuneBuild(newCfg, slots)
        if (editIndex != null && editIndex!! >= slots.size) editIndex = null
    }

    SheetOverlay(
        title = "自定义作息",
        summary = "小早读/早读分开；正课起始时间、上午与下午大课间都能单独设",
        onDismiss = onDismiss,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 480.dp)
                .verticalScroll(scroll),
        ) {
            if (stage != "college") {
                // ---------------- 早读 ----------------
                SectionLabel("小早读")
                MinutesPicker(listOf(0, 10, 15, 20), cfg.smallReadMinutes, zeroLabel = "没有") { m ->
                    apply(cfg.copy(smallReadMinutes = m, smallReadCount = if (m == 0) 0 else maxOf(1, cfg.smallReadCount)))
                }
                if (cfg.smallReadMinutes > 0) {
                    Spacer(Modifier.height(6.dp))
                    StepperRow("小早读节数", "每节 ${cfg.smallReadMinutes} 分钟", cfg.smallReadCount, 1, 3) {
                        apply(cfg.copy(smallReadCount = it))
                    }
                    Spacer(Modifier.height(6.dp))
                    TimeRow(
                    label = "小早读开始",
                    value = cfg.smallReadStart,
                    opened = openTime == "small",
                    onOpen = { openTime = "small" },
                    onConfirm = { apply(cfg.copy(smallReadStart = it)); openTime = null },
                    onCancel = { openTime = null },
                )
                }

                SectionLabel("早读")
                MinutesPicker(listOf(0, 15, 20, 25), cfg.bigReadMinutes, zeroLabel = "没有") { m ->
                    apply(cfg.copy(bigReadMinutes = m, bigReadCount = if (m == 0) 0 else maxOf(1, cfg.bigReadCount)))
                }
                if (cfg.bigReadMinutes > 0) {
                    Spacer(Modifier.height(6.dp))
                    StepperRow("早读节数", "每节 ${cfg.bigReadMinutes} 分钟", cfg.bigReadCount, 1, 3) {
                        apply(cfg.copy(bigReadCount = it))
                    }
                    Spacer(Modifier.height(6.dp))
                    TimeRow(
                    label = "早读开始",
                    value = cfg.bigReadStart,
                    opened = openTime == "big",
                    onOpen = { openTime = "big" },
                    onConfirm = { apply(cfg.copy(bigReadStart = it)); openTime = null },
                    onCancel = { openTime = null },
                )
                }

            }

            // ---------------- 正课 ----------------
            SectionLabel(if (stage == "college") "大节" else "正课")
            Spacer(Modifier.height(4.dp))
                TimeRow(
                    label = "第一节上课时间",
                    value = cfg.classStart,
                    opened = openTime == "class",
                    onOpen = { openTime = "class" },
                    onConfirm = { apply(cfg.copy(classStart = it)); openTime = null },
                    onCancel = { openTime = null },
                )
            StepperRow(
                label = if (stage == "college") "每天大节数" else "每天节数",
                summary = if (stage == "college") "一小节 ${cfg.classMinutes} 分钟，两小节连排" else "上午 + 下午",
                value = cfg.classCount,
                min = if (stage == "college") 2 else 4,
                max = if (stage == "college") 8 else 12,
            ) { apply(cfg.copy(classCount = it)) }
            Text(
                if (stage == "college") "一小节时长（各校不同，按你们学校填）" else "每节时长",
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
            )
            MinutesPicker(listOf(40, 45, 50), cfg.classMinutes) { apply(cfg.copy(classMinutes = it)) }
                Spacer(Modifier.height(6.dp))
                Text(
                    "课间",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                )
                MinutesPicker(listOf(5, 10, 15), cfg.defaultGap) { apply(cfg.copy(defaultGap = it)) }
                Spacer(Modifier.height(6.dp))
                Text(
                    "下午第一节",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                )
                ChipRow {
                    listOf(13 * 60 + 30, 14 * 60, 14 * 60 + 30).forEach { t ->
                        Chip(fmtMinute(t), cfg.afternoonStart == t) { apply(cfg.copy(afternoonStart = t)) }
                    }
                }
                TimeRow(
                    label = "下午第一节时间",
                    value = cfg.afternoonStart,
                    opened = openTime == "pm",
                    onOpen = { openTime = "pm" },
                    onConfirm = { apply(cfg.copy(afternoonStart = it)); openTime = null },
                    onCancel = { openTime = null },
                )

            if (stage != "college") {
                // ---------------- 大课间 ----------------
                SectionLabel("上午大课间")
                ChipRow {
                    Chip("没有", cfg.amBigGapAfter == 0) { apply(cfg.copy(amBigGapAfter = 0)) }
                    listOf(1, 2, 3).forEach { n ->
                        Chip("第 $n 节后", cfg.amBigGapAfter == n) { apply(cfg.copy(amBigGapAfter = n)) }
                    }
                }
                if (cfg.amBigGapAfter > 0) {
                    Spacer(Modifier.height(6.dp))
                    MinutesPicker(listOf(20, 25, 30, 50), cfg.amBigGap) { apply(cfg.copy(amBigGap = it)) }
                }

                SectionLabel("下午大课间")
                ChipRow {
                    Chip("没有", cfg.pmBigGapAfter == 0) { apply(cfg.copy(pmBigGapAfter = 0)) }
                    listOf(1, 2, 3).forEach { n ->
                        Chip("第 $n 节后", cfg.pmBigGapAfter == n) { apply(cfg.copy(pmBigGapAfter = n)) }
                    }
                }
                if (cfg.pmBigGapAfter > 0) {
                    Spacer(Modifier.height(6.dp))
                    MinutesPicker(listOf(20, 25, 30, 50), cfg.pmBigGap) { apply(cfg.copy(pmBigGap = it)) }
                }
            }

            // ---------------- 午自习 ----------------
            SectionLabel("午自习")
            ChipRow {
                Chip("没有", cfg.noonCount == 0) { apply(cfg.copy(noonCount = 0)) }
                Chip("有", cfg.noonCount > 0) { apply(cfg.copy(noonCount = 1)) }
            }
            if (cfg.noonCount > 0) {
                Spacer(Modifier.height(6.dp))
                MinutesPicker(listOf(30, 40, 45), cfg.noonMinutes) { apply(cfg.copy(noonMinutes = it)) }
            }

            // ---------------- 晚自习 ----------------
            SectionLabel("晚自习")
            StepperRow("每天节数", "晚自习可以比正课短、课间也更短", cfg.eveningCount, 0, 5) {
                apply(cfg.copy(eveningCount = it))
            }
            if (cfg.eveningCount > 0) {
                Spacer(Modifier.height(4.dp))
                Text(
                    "每节时长",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                )
                MinutesPicker(listOf(25, 30, 40, 45), cfg.eveningMinutes) { apply(cfg.copy(eveningMinutes = it)) }
                Spacer(Modifier.height(6.dp))
                Text(
                    "课间",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                )
                MinutesPicker(listOf(0, 5, 10, 15), cfg.eveningGap) { apply(cfg.copy(eveningGap = it)) }
                Spacer(Modifier.height(6.dp))
                TimeRow(
                    label = "晚自习开始",
                    value = cfg.eveningStart,
                    opened = openTime == "evening",
                    onOpen = { openTime = "evening" },
                    onConfirm = { apply(cfg.copy(eveningStart = it)); openTime = null },
                    onCancel = { openTime = null },
                )
            }

            // ---------------- 明细 ----------------
            SectionLabel("时间明细（点任意一行微调）")
            slots.forEachIndexed { i, s ->
                TuneRow(
                    slot = s,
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
                "＋ 加一节（听力 / 跑操 / 眼保健操都能加）",
                onClick = {
                    val last = slots.lastOrNull()
                    val start = (last?.end ?: (19 * 60)) + (last?.gapAfter ?: 10)
                    slots = slots + TuneSlot("自定义时段", start, 20, 10)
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
            onClick = { onApply(tuneToPeriods(slots), cfg.classMinutes) },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

/**
 * 小米风的滚轮：5 行可见，中间一行主色淡底高亮 + 字号放大，上下用背景色渐变淡出，
 * 松手吸附到整行（snap fling），循环滚动。
 */
@Composable
private fun WheelColumn(
    values: List<Int>,
    selected: Int,
    label: (Int) -> String,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    itemHeight: androidx.compose.ui.unit.Dp = 40.dp,
    visible: Int = 5,
    chrome: Boolean = true,
) {
    val primary = MiuixTheme.colorScheme.primary
    val bg = top.yukonga.miuix.kmp.layout.DialogDefaults.backgroundColor()
    val count = values.size
    val loops = if (count > 1) ((visible * 10 / count) + 3).coerceAtLeast(3) else 1
    val allItems = remember(values, loops) { List(count * loops) { values[it % count] } }
    val seed = remember(values) { values.indexOf(selected).let { if (it < 0) 0 else it } }
    val state = androidx.compose.foundation.lazy.rememberLazyListState(
        initialFirstVisibleItemIndex = (count * loops / 2 + seed - visible / 2).coerceAtLeast(0)
    )
    val fling = androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior(state)
    val centerIndex by remember {
        androidx.compose.runtime.derivedStateOf { state.firstVisibleItemIndex + visible / 2 }
    }
    LaunchedEffect(state.isScrollInProgress) {
        if (!state.isScrollInProgress) {
            val v = allItems.getOrNull(centerIndex) ?: return@LaunchedEffect
            if (v != selected) onSelect(v)
        }
    }
    Box(modifier = modifier.height(itemHeight * visible.toFloat())) {
        if (chrome) {
            Box(
                Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .height(itemHeight)
                    .padding(horizontal = 6.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(primary.copy(alpha = 0.08f))
            )
        }
        androidx.compose.foundation.lazy.LazyColumn(
            state = state,
            flingBehavior = fling,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = itemHeight * (visible / 2).toFloat()),
        ) {
            items(allItems.size) { i ->
                val isCenter = i == centerIndex
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(itemHeight),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label(allItems[i]),
                        fontSize = if (isCenter) 18.sp else 13.sp,
                        fontWeight = if (isCenter) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (isCenter) MiuixTheme.colorScheme.onSurface
                        else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                    )
                }
            }
        }
        if (chrome) {
            Box(
                Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .height(46.dp)
                    .background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            listOf(bg, bg.copy(alpha = 0f))
                        )
                    )
            )
            Box(
                Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(46.dp)
                    .background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            listOf(bg.copy(alpha = 0f), bg)
                        )
                    )
            )
        }
    }
}
