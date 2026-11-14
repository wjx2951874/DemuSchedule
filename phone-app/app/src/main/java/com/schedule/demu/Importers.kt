package com.schedule.demu

import org.json.JSONArray
import org.json.JSONObject
import org.yaml.snakeyaml.Yaml
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import java.util.regex.Pattern

/** 导入结果：课程表数据 + 可选建议学期起始日（ICS 推断） */
data class ImportResult(
    val periods: List<Period>,
    val courses: List<Course>,
    val suggestedSemesterStart: String?,
    val message: String
)

private val timeRe = Regex("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")
private val dayNameMap = mapOf(
    "周一" to 1, "周二" to 2, "周三" to 3, "周四" to 4, "周五" to 5, "周六" to 6, "周日" to 7,
    "星期一" to 1, "星期二" to 2, "星期三" to 3, "星期四" to 4, "星期五" to 5, "星期六" to 6, "星期日" to 7,
    "mon" to 1, "tue" to 2, "wed" to 3, "thu" to 4, "fri" to 5, "sat" to 6, "sun" to 7,
    "monday" to 1, "tuesday" to 2, "wednesday" to 3, "thursday" to 4, "friday" to 5, "saturday" to 6, "sunday" to 7
)

private val icsDateFmt = SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.US)
private val icsDateFmtZ = SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US)
private val dateFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)

/** 把起始时间映射到已有节次表；找不到则新建一节（id = max+1） */
private fun MutableList<Period>.periodIdOf(start: String, end: String): Int {
    val s = start.padStart(5, '0').take(5)
    val e = end.padStart(5, '0').take(5)
    firstOrNull { it.start == s && it.end == e }?.let { return it.id }
    val id = (maxOfOrNull { it.id } ?: 0) + 1
    add(Period(id, s, e))
    return id
}

/** 解析 "1-5,7,9-11周" / "1-5" / "1,3,5" 为周次列表；解析失败返回 null */
private fun parseWeekList(raw: Any?): List<Int>? {
    if (raw == null) return null
    val s = raw.toString().trim().lowercase(Locale.US).removeSuffix("周").trim()
    if (s.isEmpty() || s == "all" || s == "odd" || s == "even") return null
    val out = mutableListOf<Int>()
    for (seg in s.split(Regex("[,，、]"))) {
        val t = seg.trim()
        if (t.isEmpty()) continue
        val m = Regex("^(\\d+)\\s*-\\s*(\\d+)$").find(t)
        if (m != null) {
            val a = m.groupValues[1].toIntOrNull() ?: return null
            val b = m.groupValues[2].toIntOrNull() ?: return null
            if (a <= 0 || b < a) return null
            for (w in a..b) out.add(w)
        } else {
            val w = t.toIntOrNull() ?: return null
            if (w <= 0) return null
            out.add(w)
        }
    }
    return if (out.isEmpty()) null else out.distinct().sorted()
}

/** 把周型三态或周次列表解析为统一的 (week, weeks) */
private fun weekOf(weeks: List<Int>?): Pair<Int, List<Int>?> {
    if (weeks == null || weeks.isEmpty()) return 0 to null
    val odds = weeks.count { it % 2 == 1 }
    val evens = weeks.count { it % 2 == 0 }
    return if (odds > 0 && evens == 0) 1 to null
    else if (evens > 0 && odds == 0) 2 to null
    else 0 to weeks.distinct().sorted()
}

/**
 * WakeUp 课程表导入。
 * 备份/口令文件 = 多行 JSON，至少 5 段：
 *   段1 节次时间 [{"node":1,"startTime":"08:00","endTime":"08:45"}]
 *   段2 课表配置（忽略）
 *   段3 科目    [{"id":1,"courseName":"语文","note":""}]
 *   段4 排课    [{"day":1,"startNode":1,"step":1,"id":1,"room":"","type":1,"startWeek":1,"endWeek":25}]
 *   type：1=单周 2=双周 其他=每周
 */
object WakeupImporter {
    fun parse(text: String): ImportResult {
        val lines = text.split('\n')
            .map { it.trim() }
            .filter { it.isNotEmpty() }
        if (lines.size < 5) {
            return ImportResult(emptyList(), emptyList(), null, "WakeUp 文件不完整（至少需要 5 段 JSON）")
        }
        val periods = mutableListOf<Period>()
        val courses = mutableListOf<Course>()

        // 段1：节次时间
        try {
            val nodes = JSONArray(lines[1])
            for (i in 0 until nodes.length()) {
                val o = nodes.optJSONObject(i) ?: continue
                val node = o.optInt("node", 0)
                val st = o.optString("startTime", "").trim().take(5)
                val en = o.optString("endTime", "").trim().take(5)
                if (node > 0 && timeRe.matches(st) && timeRe.matches(en)) {
                    periods.add(Period(node, st, en))
                }
            }
        } catch (e: Exception) {
            return ImportResult(emptyList(), emptyList(), null, "WakeUp 节次时间段解析失败")
        }
        if (periods.isEmpty()) {
            return ImportResult(emptyList(), emptyList(), null, "未解析到节次时间表")
        }

        // 段3：科目
        val subjects = mutableMapOf<Int, String>()
        try {
            val subs = JSONArray(lines[3])
            for (i in 0 until subs.length()) {
                val o = subs.optJSONObject(i) ?: continue
                val id = o.optInt("id", -1)
                val name = o.optString("courseName", "").trim()
                if (id >= 0 && name.isNotEmpty()) subjects[id] = name
            }
        } catch (e: Exception) {
            return ImportResult(emptyList(), emptyList(), null, "WakeUp 科目段解析失败")
        }

        // 段4：排课
        try {
            val arr = JSONArray(lines[4])
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val day = o.optInt("day", 0)
                val startNode = o.optInt("startNode", 0)
                val step = maxOf(o.optInt("step", 1), 1)
                val type = o.optInt("type", 0)
                val room = o.optString("room", "").trim()
                val teacher = o.optString("teacher", "").trim()
                val name = subjects[o.optInt("id", -1)] ?: continue
                if (day !in 1..7 || startNode < 1) continue
                val sw = o.optInt("startWeek", 0)
                val ew = o.optInt("endWeek", 0)
                // 具体周次：仅当给出非默认范围（如 1-16）时使用
                var weeks: List<Int>? = null
                if (sw > 0 && ew >= sw && !(sw == 1 && ew >= 25)) {
                    weeks = (sw..ew).toList()
                        .filter { w -> if (type == 1) w % 2 == 1 else if (type == 2) w % 2 == 0 else true }
                }
                val (week, wl) = weekOf(weeks ?: when (type) { 1 -> listOf(1, 3, 5); 2 -> listOf(2, 4, 6); else -> null })
                for (n in 0 until step) {
                    courses.add(Course(day, startNode + n, name, room, week, wl, teacher))
                }
            }
        } catch (e: Exception) {
            return ImportResult(emptyList(), emptyList(), null, "WakeUp 排课段解析失败")
        }
        return if (courses.isEmpty())
            ImportResult(emptyList(), emptyList(), null, "未解析到课程")
        else
            ImportResult(periods.sortedBy { it.id }, courses, null, "WakeUp 解析完成，共 ${courses.size} 节")
    }
}

/**
 * CSES 课表导入（奶酪课程表 / ClassIsland 通用格式，YAML）。
 * 结构：{ version, subjects:[{name}], schedules:[{subject, day, start_time, end_time, weeks, location}] }
 * weeks：all / odd / even 或 "1-5,7,9-11周"
 */
object CsesImporter {
    fun parse(text: String): ImportResult {
        val root: Map<*, *> = try {
            Yaml().load<Any>(text) as? Map<*, *> ?: return ImportResult(emptyList(), emptyList(), null, "CSES 不是有效的 YAML")
        } catch (e: Exception) {
            return ImportResult(emptyList(), emptyList(), null, "CSES YAML 解析失败：${e.message}")
        }
        val periods = mutableListOf<Period>()
        val courses = mutableListOf<Course>()
        var found = 0

        fun dowOf(v: Any?): Int? = when (v) {
            is Number -> if (v.toInt() in 1..7) v.toInt() else null
            is String -> dayNameMap[v.trim().lowercase(Locale.US)]
            else -> null
        }

        @Suppress("UNCHECKED_CAST")
        val schedules = root["schedules"] as? List<Any?> ?: emptyList<Any?>()
        for (item in schedules) {
            val m = item as? Map<*, *> ?: continue
            val day = dowOf(m["day"]) ?: continue
            val name = m["subject"]?.toString()?.trim() ?: continue
            if (name.isEmpty()) continue
            val start = m["start_time"]?.toString()?.trim()?.take(5) ?: ""
            val end = m["end_time"]?.toString()?.trim()?.take(5) ?: ""
            if (!timeRe.matches(start) || !timeRe.matches(end)) continue
            val location = (m["location"] ?: m["room"])?.toString()?.trim() ?: ""
            val teacher = (m["teacher"] ?: m["professor"])?.toString()?.trim() ?: ""
            val weeks = parseWeekList(m["weeks"]) ?: when (m["weeks"]?.toString()?.trim()?.lowercase(Locale.US)) {
                "odd", "单周" -> listOf(1, 3, 5)
                "even", "双周" -> listOf(2, 4, 6)
                else -> null
            }
            val (week, wl) = weekOf(weeks)
            val pid = periods.periodIdOf(start, end)
            courses.add(Course(day, pid, name, location, week, wl, teacher))
            found++
        }
        return if (found == 0)
            ImportResult(emptyList(), emptyList(), null, "CSES 未解析到课程（请检查 schedules 字段）")
        else
            ImportResult(periods.sortedBy { it.id }, courses, null, "CSES 解析完成，共 $found 节")
    }
}

/**
 * ICS（iCalendar）课表导入。
 * 支持 VEVENT 的 DTSTART/DTEND、SUMMARY、LOCATION、RRULE(FREQ=WEEKLY;INTERVAL=n;BYDAY=..;COUNT/UNTIL)；
 * INTERVAL=2 的课程按学期起始日锚点判定单/双周，并推断建议学期起始日（最早事件所在周一）。
 */
object IcsImporter {

    private val rruleRe = Regex("([A-Z0-9]+)=([^;]*)")

    fun parse(text: String, semesterStart: String?): ImportResult {
        val events = parseEvents(text)
        if (events.isEmpty()) {
            return ImportResult(emptyList(), emptyList(), null, "ICS 中未找到有效日程（VEVENT）")
        }
        val periods = mutableListOf<Period>()
        val courses = mutableListOf<Course>()

        // 建议学期起始日：最早事件日期向前对齐到周一
        val earliest = events.mapNotNull { it.startCal }.minWithOrNull(compareBy { it.timeInMillis })
        val suggested = earliest?.let { cal ->
            val c = cal.clone() as Calendar
            val offset = (c.get(Calendar.DAY_OF_WEEK) + 5) % 7
            c.add(Calendar.DAY_OF_YEAR, -offset)
            dateFmt.format(c.time)
        }

        // 锚点：优先用户设置，否则用推断值
        var anchor: Calendar? = semesterStart?.let { AbWeek.parse(it) }
        if (anchor == null && suggested != null) anchor = AbWeek.parse(suggested)
        if (anchor == null) {
            // 连推断都没有：按 INTERVAL=2 无法判定，全部按每周导入
            anchor = null
        }

        for (ev in events) {
            val startCal = ev.startCal ?: continue
            val endCal = ev.endCal ?: continue
            val dow = ev.byDay ?: dowOf(startCal.get(Calendar.DAY_OF_WEEK))
            if (dow !in 1..7) continue
            val name = ev.summary.ifBlank { continue }
            val start = "${pad2(startCal.get(Calendar.HOUR_OF_DAY))}:${pad2(startCal.get(Calendar.MINUTE))}"
            val end = "${pad2(endCal.get(Calendar.HOUR_OF_DAY))}:${pad2(endCal.get(Calendar.MINUTE))}"
            if (!timeRe.matches(start) || !timeRe.matches(end)) continue

            val weeks = ev.weeksList(anchor, earliest)
            val (week, wl) = weekOf(weeks)
            val pid = periods.periodIdOf(start, end)
            courses.add(Course(dow, pid, name, ev.location, week, wl))
        }
        return if (courses.isEmpty())
            ImportResult(emptyList(), emptyList(), suggested, "ICS 导入失败：未解析到课程")
        else {
            val note = if (suggested != null && semesterStart == null) "（已按课表推断学期起始日，可在单双周设置中修改）" else ""
            ImportResult(periods.sortedBy { it.id }, courses, suggested, "ICS 解析完成，共 ${courses.size} 节$note")
        }
    }

    private fun pad2(n: Int) = if (n < 10) "0$n" else "$n"

    private fun dowOf(calendarDayOfWeek: Int): Int = when (calendarDayOfWeek) {
        Calendar.MONDAY -> 1; Calendar.TUESDAY -> 2; Calendar.WEDNESDAY -> 3
        Calendar.THURSDAY -> 4; Calendar.FRIDAY -> 5; Calendar.SATURDAY -> 6
        else -> 7
    }

    /** 单个 VEVENT 的解析结果 */
    private data class Event(
        val startCal: Calendar?,
        val endCal: Calendar?,
        val summary: String,
        val location: String,
        val byDay: Int?,
        val interval: Int,
        val count: Int?,
        val until: Calendar?
    ) {
        /**
         * 计算该课程生效的周次列表：
         * - FREQ!=WEEKLY 或仅单次：按首个事件相对锚点的周次（单次）或返回 null（每周）
         * - INTERVAL=1：起点周 .. 终点周（连续）
         * - INTERVAL=2：起点周，每 +2 直到终点周（含奇偶语义）
         * 锚点缺失时：INTERVAL=2 无法判定 → 返回 null 由调用方按每周处理
         */
        fun weeksList(anchor: Calendar?, earliest: Calendar?): List<Int>? {
            val firstWeek = anchor?.let { weekIndexOf(startCal!!, it) }
            if (firstWeek == null || firstWeek <= 0) {
                // 无锚点：双周课程无法判定，交给周型三态（weekOf 会当每周）
                return if (interval == 2) null else null
            }
            val lastWeek: Int = when {
                until != null -> weekIndexOf(until, anchor!!)
                count != null && count > 0 -> firstWeek + (count - 1) * interval
                else -> firstWeek
            }
            val endWeek = maxOf(firstWeek, lastWeek)
            if (interval == 1) return (firstWeek..endWeek).toList()
            val out = mutableListOf<Int>()
            var w = firstWeek
            while (w <= endWeek) {
                out.add(w)
                w += interval
            }
            return out
        }
    }

    private fun weekIndexOf(cal: Calendar, anchor: Calendar): Int {
        val a = anchor.clone() as Calendar
        a.set(Calendar.HOUR_OF_DAY, 0); a.set(Calendar.MINUTE, 0); a.set(Calendar.SECOND, 0); a.set(Calendar.MILLISECOND, 0)
        val c = cal.clone() as Calendar
        c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0); c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0)
        val days = ((c.timeInMillis - a.timeInMillis) / 86400000L).toInt()
        if (days < 0) return 0
        return days / 7 + 1
    }

    private fun parseEvents(text: String): List<Event> {
        // 折叠续行：行首空格/制表符拼接到上一行
        val unfolded = mutableListOf<String>()
        text.lines().forEach { raw ->
            if (raw.isNotEmpty() && (raw[0] == ' ' || raw[0] == '\t')) {
                if (unfolded.isNotEmpty()) unfolded[unfolded.size - 1] = unfolded.last() + raw.trim()
            } else {
                unfolded.add(raw.trim())
            }
        }

        val events = mutableListOf<Event>()
        var inEvent = false
        var summary = ""
        var location = ""
        var startStr: String? = null
        var endStr: String? = null
        var tzName: String? = null
        var byDay: Int? = null
        var interval = 1
        var count: Int? = null
        var until: Calendar? = null

        fun flush() {
            if (!inEvent) return
            val startCal = startStr?.let { parseIcsDate(it, tzName) }
            val endCal = endStr?.let { parseIcsDate(it, tzName) }
                ?: startCal?.let { (it.clone() as Calendar).apply { add(Calendar.HOUR_OF_DAY, 1) } }
            events.add(Event(startCal, endCal, summary, location, byDay, interval, count, until))
            summary = ""; location = ""; startStr = null; endStr = null
            tzName = null; byDay = null; interval = 1; count = null; until = null
        }

        for (line in unfolded) {
            val idx = line.indexOf(':')
            if (idx <= 0) continue
            val key = line.substring(0, idx).trim()
            val value = line.substring(idx + 1).trim()
            when {
                key == "BEGIN" && value == "VEVENT" -> { flush(); inEvent = true }
                key == "END" && value == "VEVENT" -> { flush(); inEvent = false }
                !inEvent -> Unit
                key == "SUMMARY" -> summary = value
                key == "LOCATION" -> location = value
                key == "DTSTART" -> { startStr = value }
                key.startsWith("DTSTART;") -> {
                    tzName = key.substringAfter("TZID=", "").takeIf { it.isNotEmpty() && !it.contains(';') }
                    startStr = value
                }
                key == "DTEND" -> endStr = value
                key.startsWith("DTEND;") -> endStr = value
                key == "RRULE" -> {
                    val props = rruleRe.findAll(value).associate { it.groupValues[1] to it.groupValues[2] }
                    val freq = props["FREQ"] ?: ""
                    if (freq == "WEEKLY") {
                        interval = props["INTERVAL"]?.toIntOrNull() ?: 1
                        props["BYDAY"]?.let { bd ->
                            byDay = byDayOf(bd)
                        }
                        props["COUNT"]?.toIntOrNull()?.let { count = it }
                        props["UNTIL"]?.let { u ->
                            until = try {
                                val c = Calendar.getInstance()
                                c.time = if (u.endsWith("Z")) icsDateFmtZ.parse(u) else icsDateFmt.parse(u)
                                c
                            } catch (e: Exception) { null }
                        }
                    }
                }
            }
        }
        flush()
        return events
    }

    private fun byDayOf(raw: String): Int? {
        val first = raw.split(',').firstOrNull()?.trim()?.take(2)?.lowercase(Locale.US) ?: return null
        return dayNameMap[first]
    }

    private fun parseIcsDate(s: String, tzName: String?): Calendar? = try {
        val c = Calendar.getInstance()
        if (s.endsWith("Z")) {
            icsDateFmtZ.timeZone = TimeZone.getTimeZone("UTC")
            c.time = icsDateFmtZ.parse(s)
        } else if (tzName != null) {
            icsDateFmt.timeZone = TimeZone.getTimeZone(tzName)
            c.time = icsDateFmt.parse(s)
        } else {
            icsDateFmt.timeZone = TimeZone.getDefault()
            c.time = icsDateFmt.parse(s)
        }
        c
    } catch (e: Exception) {
        null
    }
}

/**
 * AI 导入：用户把课表图片/表格发给任意 AI，按 [PROMPT] 生成一份 JSON 或 CSV，
 * 再粘回（或选文件）这里解析。不依赖 OCR，也不限制课程名（老师名、任意课程都行）。
 */
object AiImporter {

    val PROMPT = """
你是课表整理助手。下面我会给你我的课表（图片、文字或表格）。请把它整理成 JSON，只输出 JSON，不要任何解释、不要代码块标记：

{
  "semesterStart": "2026-09-01",
  "periods": [
    {"name": "早读", "start": "07:20", "end": "07:35"},
    {"name": "第1节", "start": "08:00", "end": "08:45"}
  ],
  "courses": [
    {"day": "周一", "period": 2, "name": "语文", "teacher": "张老师", "room": "高二3班", "weeks": "1-20"}
  ]
}

规则：
1. day 用 周一/周二/…/周日。
2. period 从 1 开始，必须和 periods 的顺序一一对应；课表上如果印了时间，periods 就要按时间写上。
3. name 原样抄课程名或老师名，不要翻译、不要归并、不要替换成"科目"类通用词。
4. teacher、room、weeks 没有就不写；weeks 支持 "1-20"、"1,3,5"、"单周"、"双周"。
5. semesterStart 不知道就删掉这一行。
6. 看不清的格子，按位置照抄文字，别丢行。
""".trimIndent()

    fun parse(text: String): ImportResult {
        val raw = text.trim()
        if (raw.isEmpty()) return ImportResult(emptyList(), emptyList(), null, "没有可识别的内容")
        val jsonText = sliceJson(raw)
        return if (jsonText != null) parseJson(jsonText) else parseTable(raw)
    }

    private fun sliceJson(t: String): String? {
        val a = t.indexOf('{')
        val b = t.lastIndexOf('}')
        if (a >= 0 && b > a) return t.substring(a, b + 1)
        val c = t.indexOf('[')
        val d = t.lastIndexOf(']')
        if (c >= 0 && d > c) return t.substring(c, d + 1)
        return null
    }

    private fun dayOf(v: Any?): Int? {
        if (v == null) return null
        if (v is Number) return v.toInt().takeIf { it in 1..7 }
        val s = v.toString().trim().lowercase(Locale.US)
        dayNameMap[s]?.let { return it }
        s.toIntOrNull()?.let { if (it in 1..7) return it }
        return when {
            s.contains("一") -> 1
            s.contains("二") -> 2
            s.contains("三") -> 3
            s.contains("四") -> 4
            s.contains("五") -> 5
            s.contains("六") -> 6
            s.contains("日") || s.contains("七") -> 7
            else -> null
        }
    }

    private fun str(m: JSONObject, vararg keys: String): String {
        for (k in keys) {
            if (m.has(k) && !m.isNull(k)) {
                val v = m.opt(k)?.toString()?.trim()
                if (!v.isNullOrEmpty()) return v
            }
        }
        return ""
    }

    private fun parseJson(text: String): ImportResult {
        val root: JSONObject = try {
            JSONObject(text)
        } catch (e: Exception) {
            return ImportResult(emptyList(), emptyList(), null, "JSON 解析失败：${e.message}")
        }
        val periods = mutableListOf<Period>()
        val rows = mutableListOf<Triple<String, Int, String>>() // name, periodIndex(1-based), weeks
        val arr = root.optJSONArray("periods")
        if (arr != null) {
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val s = str(o, "start", "begin", "startTime").take(5)
                val e = str(o, "end", "finish", "endTime").take(5)
                if (!timeRe.matches(s) || !timeRe.matches(e)) continue
                periods.add(Period(periods.size + 1, s, e, str(o, "name", "title")))
            }
        }
        val coursesArr = root.optJSONArray("courses") ?: root.optJSONArray("lessons")
        if (coursesArr == null) {
            return ImportResult(emptyList(), emptyList(), null, "JSON 里没有 courses 数组")
        }
        var recognized = 0
        val courses = mutableListOf<Course>()
        for (i in 0 until coursesArr.length()) {
            val o = coursesArr.optJSONObject(i) ?: continue
            val day = dayOf(o.opt("day") ?: o.opt("dow") ?: o.opt("weekday")) ?: continue
            val name = str(o, "name", "course", "subject", "课程", "科目")
            if (name.isEmpty()) continue
            val teacher = str(o, "teacher", "professor", "老师", "教师")
            val room = str(o, "room", "location", "地点", "教室")
            val weeks = parseWeekList(o.opt("weeks") ?: o.opt("week"))
            var pid = 0
            val start = str(o, "start", "begin", "startTime").take(5)
            val end = str(o, "end", "finish", "endTime").take(5)
            if (timeRe.matches(start) && timeRe.matches(end)) {
                pid = periods.periodIdOf(start, end)
            } else {
                val pv = o.opt("period") ?: o.opt("index") ?: o.opt("节次")
                val n = when (pv) {
                    is Number -> pv.toInt()
                    is String -> pv.trim().toIntOrNull()
                    else -> null
                }
                if (n != null) {
                    val t = periods.firstOrNull { it.id == n } ?: periods.getOrNull(n - 1)
                    pid = t?.id ?: 0
                }
                if (pid == 0 && periods.size == 1) pid = periods[0].id
            }
            if (pid == 0) continue
            val (week, wl) = weekOf(weeks)
            courses.add(Course(day, pid, name, room, week, wl, teacher))
            recognized++
        }
        if (recognized == 0) {
            return ImportResult(emptyList(), emptyList(), null, "没识别到任何课程（检查 day/period/name 字段）")
        }
        val start = str(root, "semesterStart").takeIf { it.matches(Regex("\\d{4}-\\d{2}-\\d{2}")) }
        return ImportResult(
            periods.sortedBy { it.id }, courses, start,
            "识别完成：${courses.size} 节课 · ${periods.size} 个时段"
        )
    }

    /** 兜底：AI 直接给了一张 CSV/制表符表格时，按表头猜列 */
    private fun parseTable(text: String): ImportResult {
        val lines = text.lines().map { it.trim() }.filter { it.isNotEmpty() }
        if (lines.size < 2) return ImportResult(emptyList(), emptyList(), null, "内容太少，无法识别")
        val sep = if (lines[0].contains('\t')) '\t' else ','
        val header = lines[0].split(sep).map { it.trim().lowercase(Locale.US) }
        fun col(vararg names: String): Int {
            for (n in names) {
                val i = header.indexOfFirst { it.contains(n) }
                if (i >= 0) return i
            }
            return -1
        }
        val iDay = col("星期", "周", "day")
        val iPeriod = col("节次", "节", "period")
        val iName = col("课程", "科目", "name", "course")
        val iTeacher = col("老师", "教师", "teacher")
        val iRoom = col("地点", "教室", "room", "location")
        val iStart = col("开始", "start")
        val iEnd = col("结束", "end")
        if (iDay < 0 || iName < 0) {
            return ImportResult(emptyList(), emptyList(), null, "看不懂这份内容，请让 AI 按指令输出 JSON")
        }
        val periods = mutableListOf<Period>()
        val courses = mutableListOf<Course>()
        for (line in lines.drop(1)) {
            val c = line.split(sep).map { it.trim() }
            val day = dayOf(c.getOrNull(iDay)) ?: continue
            val name = c.getOrNull(iName)?.trim()?.trim('"') ?: continue
            if (name.isEmpty()) continue
            val pid: Int
            val s = if (iStart >= 0) c.getOrNull(iStart)?.trim().orEmpty() else ""
            val e = if (iEnd >= 0) c.getOrNull(iEnd)?.trim().orEmpty() else ""
            pid = if (timeRe.matches(s.take(5)) && timeRe.matches(e.take(5))) {
                periods.periodIdOf(s.take(5), e.take(5))
            } else {
                val n = c.getOrNull(iPeriod)?.trim()?.toIntOrNull()
                    ?: Regex("\\d+").find(c.getOrNull(iPeriod).orEmpty())?.value?.toIntOrNull()
                if (n == null) continue
                periods.firstOrNull { it.id == n }?.id ?: run {
                    val id = (periods.maxOfOrNull { it.id } ?: 0) + 1
                    periods.add(Period(id, "00:00", "00:00"))
                    id
                }
            }
            val teacher = if (iTeacher >= 0) c.getOrNull(iTeacher)?.trim().orEmpty() else ""
            val room = if (iRoom >= 0) c.getOrNull(iRoom)?.trim().orEmpty() else ""
            courses.add(Course(day, pid, name, room, 0, null, teacher))
        }
        if (courses.isEmpty()) return ImportResult(emptyList(), emptyList(), null, "表格里没识别到课程")
        val real = periods.filter { it.start != "00:00" }
        return ImportResult(
            real.sortedBy { it.id }, courses, null,
            "表格识别完成：${courses.size} 节课" + if (real.isEmpty()) "（没有时间列，请回设置里补时段）" else ""
        )
    }
}
