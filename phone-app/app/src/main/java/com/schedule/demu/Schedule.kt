package com.schedule.demu

import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * 课程表数据模型与本地存储。
 *
 * 数据协议与手环端 `band-app/src/common/schedule.js` 完全一致：
 * 顶层 { v, updatedAt, curWeekType, periods[], courses[] }
 * week / curWeekType：0=每周 1=单周 2=双周
 */
data class Period(val id: Int, val start: String, val end: String)

data class Course(
    val dow: Int,          // 星期 1..7（1=周一）
    val period: Int,       // 第几节
    val name: String,
    val location: String,
    val week: Int          // 0=每周 1=单周 2=双周
)

data class Schedule(
    val version: Int = 1,
    val updatedAt: Long = System.currentTimeMillis(),
    var curWeekType: Int = 0,
    val periods: MutableList<Period> = mutableListOf(),
    val courses: MutableList<Course> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val p = JSONArray()
        periods.sortedBy { it.id }.forEach { pp ->
            p.put(JSONObject().put("id", pp.id).put("start", pp.start).put("end", pp.end))
        }
        val c = JSONArray()
        courses.forEach { cc ->
            c.put(
                JSONObject()
                    .put("dow", cc.dow)
                    .put("period", cc.period)
                    .put("name", cc.name)
                    .put("location", cc.location)
                    .put("week", cc.week)
            )
        }
        return JSONObject()
            .put("v", version)
            .put("updatedAt", updatedAt)
            .put("curWeekType", curWeekType)
            .put("periods", p)
            .put("courses", c)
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
                            pp.optString("end", "08:45")
                        )
                    )
                }
            }
            val courses = mutableListOf<Course>()
            o.optJSONArray("courses")?.let { ca ->
                for (i in 0 until ca.length()) {
                    val cc = ca.getJSONObject(i)
                    courses.add(
                        Course(
                            cc.optInt("dow", 1),
                            cc.optInt("period", 1),
                            cc.optString("name", ""),
                            cc.optString("location", ""),
                            cc.optInt("week", 0)
                        )
                    )
                }
            }
            Schedule(
                version = o.optInt("v", 1),
                updatedAt = o.optLong("updatedAt", System.currentTimeMillis()),
                curWeekType = o.optInt("curWeekType", 0),
                periods = periods,
                courses = courses
            )
        } catch (e: Exception) {
            null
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
