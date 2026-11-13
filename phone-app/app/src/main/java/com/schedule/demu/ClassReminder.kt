package com.schedule.demu

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.SystemClock
import java.io.File
import java.util.Calendar

/**
 * 手机端课前提醒（支持 Android 16+ 系统「提升通知」→ HyperOS 超级岛 / 各家灵动岛）
 *
 * 实现要点（不需要 Shizuku / root / 厂商白名单）：
 * - 申请 POST_NOTIFICATIONS（Android 13+ 运行时）
 * - NotificationChannel IMPORTANCE_HIGH
 * - Android 16+ 反射调用 Notification.Builder#setShortCriticalText（芯片/岛短文本）
 *   + setRequestPromotedOngoing(true)（请求提升为持续活动）→ 系统自己渲染成岛
 * - 定时：AlarmManager 每 5 分钟检查一次 + App 在前台时每分钟精确检查
 * - 去重：同一天同一节次只提醒一次
 */
object ClassReminder {
    const val CHANNEL_ID = "class_reminder"
    const val PREFS = "demu_prefs"
    const val KEY_ENABLED = "phone_remind"
    const val KEY_LAST = "phone_remind_last"
    const val ACTION_CHECK = "com.schedule.demu.REMIND_CHECK"

    fun isEnabled(ctx: Context): Boolean =
        ctx.getSharedPreferences(PREFS, 0).getBoolean(KEY_ENABLED, false)

    fun ensureChannel(ctx: Context) {
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) == null) {
            nm.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "课前提醒", NotificationManager.IMPORTANCE_HIGH).apply {
                    description = "上课前的课程提醒（Android 16+ 自动上岛）"
                    enableVibration(true)
                }
            )
        }
    }

    private fun pending(ctx: Context): PendingIntent =
        PendingIntent.getBroadcast(
            ctx, 0x5C1,
            Intent(ctx, ClassReminderReceiver::class.java).setAction(ACTION_CHECK),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

    /** 每 5 分钟唤醒检查（后台粗粒度；App 前台另有 1 分钟精确检查） */
    fun schedule(ctx: Context) {
        ensureChannel(ctx)
        try {
            val am = ctx.getSystemService(AlarmManager::class.java) ?: return
            am.setInexactRepeating(
                AlarmManager.ELAPSED_REALTIME_WAKEUP,
                SystemClock.elapsedRealtime() + 60_000L,
                5 * 60_000L,
                pending(ctx)
            )
        } catch (_: Exception) {
        }
        check(ctx)
    }

    fun cancel(ctx: Context) {
        try {
            ctx.getSystemService(AlarmManager::class.java)?.cancel(pending(ctx))
        } catch (_: Exception) {
        }
        ctx.getSharedPreferences(PREFS, 0).edit().remove(KEY_LAST).apply()
    }

    private fun minutesOf(hm: String): Int? {
        val parts = hm.split(":")
        if (parts.size != 2) return null
        val h = parts[0].trim().toIntOrNull() ?: return null
        val m = parts[1].trim().toIntOrNull() ?: return null
        return h * 60 + m
    }

    /** 今天是否上这门课（dow + 具体周次/单双周） */
    private fun courseActiveToday(c: Course, sch: Schedule): Boolean {
        val weeks = c.weeks
        if (weeks != null && weeks.isNotEmpty()) {
            val cw = sch.curWeek
            return if (cw != null) weeks.contains(cw) else true
        }
        return when (c.week) {
            1 -> sch.curWeekType != 2
            2 -> sch.curWeekType != 1
            else -> true
        }
    }

    fun check(ctx: Context) {
        val prefs = ctx.getSharedPreferences(PREFS, 0)
        if (!prefs.getBoolean(KEY_ENABLED, false)) return
        val file = File(ctx.filesDir, "schedule.json")
        if (!file.exists()) return
        val sch = try {
            Schedule.fromJson(file.readText())
        } catch (_: Exception) {
            null
        } ?: return
        if (sch.periods.isEmpty()) return

        val cal = Calendar.getInstance()
        // Calendar: 周日=1 ... 周六=7 → 统一为 周一=1 ... 周日=7
        val dowToday = ((cal.get(Calendar.DAY_OF_WEEK) + 5) % 7) + 1
        val nowMin = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        val before = sch.remind.minutes.coerceIn(0, 60)

        sch.periods.sortedBy { it.id }.forEach { p ->
            val start = minutesOf(p.start) ?: return@forEach
            val diff = start - nowMin
            if (diff in 0..before) {
                val course = sch.courses.firstOrNull {
                    it.dow == dowToday && it.period == p.id && courseActiveToday(it, sch)
                }
                if (course != null) {
                    val key = "${cal.get(Calendar.YEAR)}-${cal.get(Calendar.DAY_OF_YEAR)}-${p.id}"
                    if (prefs.getString(KEY_LAST, "") != key) {
                        prefs.edit().putString(KEY_LAST, key).apply()
                        notify(ctx, course, p, diff, dowToday)
                    }
                }
            }
        }
    }

    /**
     * 立即弹一条提醒（设置页「立即提醒」按钮用）：
     * 优先用课表里真实的一节课构造，课表为空时用示例数据，便于立刻验证上岛效果。
     */
    fun notifyTest(ctx: Context) {
        val sch = runCatching {
            val f = File(ctx.filesDir, "schedule.json")
            if (f.exists()) Schedule.fromJson(f.readText()) else null
        }.getOrNull()
        val p = sch?.periods?.sortedBy { it.id }?.firstOrNull()
        val c = sch?.courses?.firstOrNull { pp -> p != null && pp.period == p.id }
            ?: sch?.courses?.firstOrNull()
        if (p != null && c != null) {
            notify(ctx, c, p, 5, 0)
        } else {
            notify(
                ctx,
                Course(1, 1, "语文", "高二(1)班", 0, null, "王老师"),
                Period(1, "08:00", "08:45"),
                5, 0
            )
        }
    }

    private fun notify(ctx: Context, c: Course, p: Period, diffMin: Int, dowToday: Int) {
        ensureChannel(ctx)
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        val short = when {
            diffMin <= 0 -> "即将开始"
            diffMin == 1 -> "1分钟后"
            else -> "${diffMin}分钟后"
        }
        val title = "${c.name} · ${p.start}"
        val detail = buildList {
            if (p.name.isNotBlank()) add(p.name)
            if (c.location.isNotBlank()) add("@${c.location}")
            if (c.teacher.isNotBlank()) add(c.teacher)
        }.joinToString(" · ")

        val intent = Intent(ctx, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val cpi = PendingIntent.getActivity(
            ctx, 0x5C2, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = Notification.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(detail.ifBlank { "上课提醒" })
            .setContentIntent(cpi)
            .setAutoCancel(true)
            .setCategory(Notification.CATEGORY_REMINDER)
            .setShowWhen(false)
            .setVibrate(longArrayOf(0, 200, 120, 200))

        // Android 16+：芯片/岛短文本 + 请求提升为持续活动（反射调用，失败静默降级普通通知）
        if (Build.VERSION.SDK_INT >= 36) {
            try {
                Notification.Builder::class.java
                    .getMethod("setShortCriticalText", CharSequence::class.java)
                    .invoke(builder, short)
            } catch (_: Throwable) {
            }
            try {
                Notification.Builder::class.java
                    .getMethod("setRequestPromotedOngoing", Boolean::class.javaPrimitiveType)
                    .invoke(builder, true)
            } catch (_: Throwable) {
            }
        }

        try {
            nm.notify(0x5C0 + p.id, builder.build())
        } catch (_: SecurityException) {
            // 未授予通知权限，静默；UI 侧引导用户开启
        }
    }
}

/** AlarmManager 触发 + 开机恢复 */
class ClassReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action != ClassReminder.ACTION_CHECK && action != Intent.ACTION_BOOT_COMPLETED) return
        ClassReminder.check(context)
        if (ClassReminder.isEnabled(context)) {
            try {
                val am = context.getSystemService(AlarmManager::class.java)
                val pi = PendingIntent.getBroadcast(
                    context, 0x5C1,
                    Intent(context, ClassReminderReceiver::class.java).setAction(ClassReminder.ACTION_CHECK),
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                am?.setInexactRepeating(
                    AlarmManager.ELAPSED_REALTIME_WAKEUP,
                    SystemClock.elapsedRealtime() + 5 * 60_000L,
                    5 * 60_000L,
                    pi
                )
            } catch (_: Exception) {
            }
        }
    }
}
