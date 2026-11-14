package com.schedule.demu

import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * 课程表数据模型与本地存储。
 *
 * 数据协议与手环端 `band-app/src/common/schedule.js` 完全一致：
 * 顶层 { v, updatedAt, curWeekType, curWeek?, semesterStart?, periods[], courses[] }
 * week / curWeekType：0=每周 1=单周 2=双周
 * weeks：具体周次列表（可空，优先级高于 week 三态），如 [1,2,3,4,5]
 */
data class Period(
    val id: Int,
    val start: String,
    val end: String,
    val name: String = "" // 时段名称（如"早读""午自习"），空则显示"第N节"
)

data class Course(
    val dow: Int,          // 星期 1..7（1=周一）
    val period: Int,       // 第几节
    val name: String,
    val location: String,
    val week: Int,         // 0=每周 1=单周 2=双周（weeks 为空时生效）
    val weeks: List<Int>? = null,  // 具体周次列表，优先于 week
    val teacher: String = "",      // 任课教师（可选）
    val color: Int? = null         // 自定义颜色索引（null = 按课程名哈希取色）
)

data class RemindConfig(
    val enabled: Boolean = false, // 手环端课前震动提醒总开关
    val minutes: Int = 5          // 上课前提前分钟数（0..60）
)

data class Schedule(
    val version: Int = 1,
    val updatedAt: Long = System.currentTimeMillis(),
    var curWeekType: Int = 0,          // 当前周型：0=每周 1=单周 2=双周（同步到手环）
    var curWeek: Int? = null,          // 当前教学周（1 起），由手机端根据学期起始日算好下发
    var semesterStart: String? = null, // 学期起始日 yyyy-MM-dd（建议为周一）
    var remind: RemindConfig = RemindConfig(),
    val periods: MutableList<Period> = mutableListOf(),
    val courses: MutableList<Course> = mutableListOf(),
    var stage: String = "",           // 学段：primary/junior/senior/college（空=未设置），随账户云端同步
) {
    fun toJson(): JSONObject {
        val p = JSONArray()
        periods.sortedBy { it.id }.forEach { pp ->
            val po = JSONObject().put("id", pp.id).put("start", pp.start).put("end", pp.end)
            if (pp.name.isNotBlank()) po.put("name", pp.name)
            p.put(po)
        }
        val c = JSONArray()
        courses.forEach { cc ->
            val jo = JSONObject()
                .put("dow", cc.dow)
                .put("period", cc.period)
                .put("name", cc.name)
                .put("location", cc.location)
                .put("week", cc.week)
            if (cc.teacher.isNotEmpty()) jo.put("teacher", cc.teacher)
            if (cc.color != null) jo.put("color", cc.color)
            if (cc.weeks != null) {
                val wa = JSONArray()
                cc.weeks.distinct().sorted().forEach { wa.put(it) }
                jo.put("weeks", wa)
            }
            c.put(jo)
        }
        val o = JSONObject()
            .put("v", version)
            .put("updatedAt", updatedAt)
            .put("curWeekType", curWeekType)
            .put("periods", p)
            .put("courses", c)
        if (curWeek != null) o.put("curWeek", curWeek)
        if (semesterStart != null) o.put("semesterStart", semesterStart)
        if (stage.isNotBlank()) o.put("stage", stage)
        o.put("remind", JSONObject().put("enabled", remind.enabled).put("minutes", remind.minutes))
        return o
    }

    companion object {
        /** 默认一天 8 节 */
        fun defaultPeriods(): MutableList<Period> {
            val times = listOf(
                "08:00" to "08:45", "08:55" to "09:40", "10:00" to "10:45", "10:55" to "11:40",
                "14:00" to "14:45", "14:55" to "15:40", "16:00" to "16:45", "16:55" to "17:40"
            )
            return times.mapIndexed { i, (s, e) -> Period(i + 1, s, e) }.toMutableList()
        }

        /**
         * 高中作息模板：早读 + 上午4节 + 午自习 + 下午4节 + 晚读 + 晚自习3 节（14 时段）。
         * 时间为常见默认值，用户可在「节次时间」中随时修改（换季作息只改时间，课程不丢）。
         */
        fun highSchoolTemplate(): MutableList<Period> = listOf(
            Period(1, "07:30", "07:50", "早读"),
            Period(2, "08:00", "08:45", "第1节"),
            Period(3, "08:55", "09:40", "第2节"),
            Period(4, "10:00", "10:45", "第3节"),
            Period(5, "10:55", "11:40", "第4节"),
            Period(6, "12:30", "13:10", "午自习"),
            Period(7, "14:00", "14:45", "第5节"),
            Period(8, "14:55", "15:40", "第6节"),
            Period(9, "16:00", "16:45", "第7节"),
            Period(10, "16:55", "17:40", "第8节"),
            Period(11, "18:20", "18:40", "晚读"),
            Period(12, "19:00", "20:00", "晚自习1"),
            Period(13, "20:10", "21:10", "晚自习2"),
            Period(14, "21:20", "22:00", "晚自习3")
        ).toMutableList()

        fun fromJson(text: String): Schedule? = try {
            val o = JSONObject(text)
            val periods = mutableListOf<Period>()
            o.optJSONArray("periods")?.let { pa ->
                for (i in 0 until pa.length()) {
                    val pp = pa.getJSONObject(i)
                    periods.add(
                        Period(
                            pp.optInt("id", 1),
                            pp.optString("start", "08:00"),
                            pp.optString("end", "08:45"),
                            pp.optString("name", "")
                        )
                    )
                }
            }
            val courses = mutableListOf<Course>()
            o.optJSONArray("courses")?.let { ca ->
                for (i in 0 until ca.length()) {
                    val cc = ca.getJSONObject(i)
                    var weeks: List<Int>? = null
                    cc.optJSONArray("weeks")?.let { wa ->
                        weeks = (0 until wa.length()).map { wa.optInt(it) }
                    }
                    courses.add(
                        Course(
                            cc.optInt("dow", 1),
                            cc.optInt("period", 1),
                            cc.optString("name", ""),
                            cc.optString("location", ""),
                            cc.optInt("week", 0),
                            weeks,
                            cc.optString("teacher", ""),
                            if (cc.has("color")) cc.optInt("color") else null
                        )
                    )
                }
            }
            Schedule(
                version = o.optInt("v", 1),
                updatedAt = o.optLong("updatedAt", System.currentTimeMillis()),
                curWeekType = o.optInt("curWeekType", 0),
                curWeek = if (o.has("curWeek")) o.optInt("curWeek") else null,
                semesterStart = o.optString("semesterStart", "").ifBlank { null },
                remind = o.optJSONObject("remind")?.let { r ->
                    RemindConfig(
                        enabled = r.optBoolean("enabled", false),
                        minutes = r.optInt("minutes", 5).coerceIn(0, 60)
                    )
                } ?: RemindConfig(),
                periods = periods,
                courses = courses,
                stage = o.optString("stage", "")
            )
        } catch (e: Exception) {
            null
        }
    }
}

/** AB 周工具：根据学期起始日与当前日期计算教学周与周型 */
object AbWeek {
    private val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    /** 解析 yyyy-MM-dd，失败返回 null */
    fun parse(date: String): Calendar? = try {
        val c = Calendar.getInstance()
        c.time = fmt.parse(date)
        c
    } catch (e: Exception) {
        null
    }

    fun format(c: Calendar): String = fmt.format(c.time)

    /**
     * 计算当前教学周（1 起）。
     * 规则：semesterStart 所在周为第 1 周，之后每周 +1；早于第 1 周返回 0。
     * 若 semesterStart 不是周一，向前取到本周一作为锚点（与 Var 课程表一致，提示用户设周一）。
     */
    fun currentWeek(semesterStart: String, now: Calendar = Calendar.getInstance()): Int {
        val start = parse(semesterStart) ?: return 0
        val anchor = start.clone() as Calendar
        // 向前对齐到周一（Calendar: SUNDAY=1 ... SATURDAY=7）
        val day = anchor.get(Calendar.DAY_OF_WEEK)
        val offset = (day + 5) % 7 // 周一=0 ... 周日=6
        anchor.add(Calendar.DAY_OF_YEAR, -offset)
        anchor.set(Calendar.HOUR_OF_DAY, 0); anchor.set(Calendar.MINUTE, 0)
        anchor.set(Calendar.SECOND, 0); anchor.set(Calendar.MILLISECOND, 0)

        val today = now.clone() as Calendar
        today.set(Calendar.HOUR_OF_DAY, 0); today.set(Calendar.MINUTE, 0)
        today.set(Calendar.SECOND, 0); today.set(Calendar.MILLISECOND, 0)

        val days = ((today.timeInMillis - anchor.timeInMillis) / 86400000L).toInt()
        if (days < 0) return 0
        return days / 7 + 1
    }

    /** 教学周数 → 周型：奇=单周(1)，偶=双周(2)；week<=0 返回每周(0) */
    fun weekTypeOf(weekNum: Int): Int = when {
        weekNum <= 0 -> 0
        weekNum % 2 == 1 -> 1
        else -> 2
    }

    /**
     * 计算同步到手环的周型（考虑强制模式）。
     * mode: "auto"=自动奇偶，"a"=强制单周，"b"=强制双周；无学期起始日返回每周。
     */
    fun resolveWeekType(mode: String, semesterStart: String?): Int {
        if (semesterStart == null) return 0
        return when (mode) {
            "a" -> 1
            "b" -> 2
            else -> weekTypeOf(currentWeek(semesterStart))
        }
    }
}

/** 本地 JSON 文件存储（保存于 App 私有目录） */
class ScheduleStore(private val file: File) {

    fun load(): Schedule {
        if (!file.exists()) return Schedule(periods = Schedule.defaultPeriods())
        return Schedule.fromJson(file.readText()) ?: Schedule(periods = Schedule.defaultPeriods())
    }

    fun save(s: Schedule) {
        try {
            file.parentFile?.mkdirs()
            file.writeText(s.toJson().toString())
        } catch (e: Exception) {
            // 忽略写入失败，下次同步前仍以内存数据为准
        }
    }
}

/** 课程配色：按课程名稳定取色（手机端网格与手环端色条共用同一算法） */
object CourseColors {
    private val palette = listOf(
        "#5B8DEF", "#F2994A", "#27AE60", "#9B51E0", "#EB5757",
        "#2D9CDB", "#F2C94C", "#00B8D9", "#FF8FB1", "#6FCF97"
    )

    fun of(name: String): String {
        var h = 0
        for (ch in name) h = h * 31 + ch.code
        val idx = Math.floorMod(h, palette.size)
        return palette[idx]
    }

    /** 解析 #RRGGBB → 0xAARRGGBB，失败返回深灰 */
    fun argb(hex: String): Int = try {
        val v = hex.removePrefix("#").toLong(16)
        0xFF000000.toInt() or v.toInt()
    } catch (e: Exception) {
        0xFF5B8DEF.toInt()
    }
}

/** 导出 ICS（每门课一个 VEVENT，单双周用 INTERVAL/WKST 近似，周次列表逐周展开） */
fun toIcs(s: Schedule): String {
    val anchor = s.semesterStart?.let { AbWeek.parse(it) } ?: run {
        val c = Calendar.getInstance()
        c.add(Calendar.DAY_OF_YEAR, -((c.get(Calendar.DAY_OF_WEEK) + 5) % 7))
        c
    }
    val totalWeeks = 20
    val sb = StringBuilder()
    sb.append("BEGIN:VCALENDAR\r\n")
    sb.append("VERSION:2.0\r\n")
    sb.append("PRODID:-//DemuSchedule//Demu 课程表//CN\r\n")
    sb.append("CALSCALE:GREGORIAN\r\n")
    sb.append("METHOD:PUBLISH\r\n")
    s.courses.filter { it.name.isNotBlank() }.forEachIndexed { idx, c ->
        val p = s.periods.firstOrNull { it.id == c.period } ?: return@forEachIndexed
        val weeksList: List<Int> = c.weeks?.takeIf { it.isNotEmpty() } ?: when (c.week) {
            1 -> (1..totalWeeks).filter { it % 2 == 1 }
            2 -> (1..totalWeeks).filter { it % 2 == 0 }
            else -> (1..totalWeeks).toList()
        }
        weeksList.sorted().forEach { wk ->
            val day = anchor.clone() as Calendar
            day.add(Calendar.DAY_OF_YEAR, (wk - 1) * 7 + (c.dow - 1))
            val ds = String.format(Locale.US, "%04d%02d%02d", day.get(Calendar.YEAR), day.get(Calendar.MONTH) + 1, day.get(Calendar.DAY_OF_MONTH))
            val hm = p.start.replace(":", "").padEnd(4, '0') + "00"
            val he = p.end.replace(":", "").padEnd(4, '0') + "00"
            sb.append("BEGIN:VEVENT\r\n")
            sb.append("UID:demu-$idx-$wk-${c.dow}-${c.period}@handemu.com\r\n")
            sb.append("SUMMARY:").append(c.name.replace("\n", " ")).append("\r\n")
            if (c.location.isNotBlank()) sb.append("LOCATION:").append(c.location).append("\r\n")
            if (c.teacher.isNotBlank()) sb.append("DESCRIPTION:").append("教师：").append(c.teacher).append("\r\n")
            sb.append("DTSTART;TZID=Asia/Shanghai:").append(ds).append("T").append(hm).append("\r\n")
            sb.append("DTEND;TZID=Asia/Shanghai:").append(ds).append("T").append(he).append("\r\n")
            sb.append("END:VEVENT\r\n")
        }
    }
    sb.append("END:VCALENDAR\r\n")
    return sb.toString()
}
