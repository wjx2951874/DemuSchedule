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
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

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
        Button(
            "应用这套作息",
            onClick = {
                onApply(stage, if (stage == "college") 90 else minutes, morning, noon, evening)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColorsPrimary(),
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
