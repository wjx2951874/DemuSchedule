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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File
import java.util.Calendar

/**
 * 手机端课前提醒（支持 Android 16+ 系统「提升通知」→ HyperOS 超级岛 / 各家灵动岛）
 *
 * 上岛要点（不需要 Shizuku / root / 厂商白名单）：
 * - 通知必须是 **持续通知**（setOngoing(true)、不 autoCancel），否则系统只当普通通知
 * - Android 16+：setShortCriticalText（芯片/岛短文本）+ setRequestPromotedOngoing(true)
 * - 持续刷新通知（倒计时变化）更像"实时活动"，系统更愿意渲染成岛
 * - 定时：AlarmManager 每 5 分钟检查 + App 前台每分钟精确检查；同日同节次去重
 */
object ClassReminder {
    const val CHANNEL_ID = "class_reminder"
    const val PREFS = "demu_prefs"
    const val KEY_ENABLED = "phone_remind"
    const val KEY_LAST = "phone_remind_last"
    const val ACTION_CHECK = "com.schedule.demu.REMIND_CHECK"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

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

    /** 诊断信息：设置页展示，排查上岛能力 */
    fun diagnose(ctx: Context): String {
        val nm = ctx.getSystemService(NotificationManager::class.java)
        val canPost = if (Build.VERSION.SDK_INT >= 36) {
            runCatching { nm?.canPostPromotedNotifications() ?: false }.getOrDefault(false)
        } else false
        val hasShortText = runCatching {
            Notification.Builder::class.java.getMethod("setShortCriticalText", CharSequence::class.java)
        }.isSuccess
        val hasRequest = runCatching {
            Notification.Builder::class.java.getMethod("setRequestPromotedOngoing", Boolean::class.javaPrimitiveType)
        }.isSuccess
        val ch = nm?.getNotificationChannel(CHANNEL_ID)
        return "SDK ${Build.VERSION.SDK_INT} · 提升通知${if (canPost) "支持" else "不支持"} · " +
            "API ${if (hasShortText) "✓" else "✗"}${if (hasRequest) "✓" else "✗"} · " +
            "渠道 ${ch?.let { "ok/${it.importance}" } ?: "未创建"}"
    }

    private fun pending(ctx: Context): PendingIntent =
        PendingIntent.getBroadcast(
            ctx, 0x5C1,
            Intent(ctx, ClassReminderReceiver::class.java).setAction(ACTION_CHECK),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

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
                        startCountdown(ctx, course, p, diff)
                    }
                }
            }
        }
    }

    /**
     * 立即弹一条提醒（设置页「立即提醒」按钮）：
     * 优先用课表真实课程，课表为空用示例，便于立刻验证上岛。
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
            startCountdown(ctx, c, p, 5)
        } else {
            startCountdown(
                ctx,
                Course(1, 1, "语文", "高二(1)班", 0, null, "王老师"),
                Period(1, "08:00", "08:45"),
                5
            )
        }
    }

    /** 倒计时式「实时活动」：持续刷新短文本，minutes 分钟后自动收起 */
    fun startCountdown(ctx: Context, c: Course, p: Period, minutes: Int) {
        ensureChannel(ctx)
        val app = ctx.applicationContext
        val id = 0x5C0 + p.id
        scope.launch {
            var left = minutes.coerceAtLeast(1) * 60
            while (left > 0) {
                post(app, id, build(app, c, p, left / 60))
                delay(20_000L)
                left -= 20
            }
            post(app, id, build(app, c, p, 0))
            delay(60_000L)
            runCatching { app.getSystemService(NotificationManager::class.java)?.cancel(id) }
        }
    }

    private fun build(ctx: Context, c: Course, p: Period, diffMin: Int): Notification {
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
        }.joinToString(" · ").ifBlank { "上课提醒" }

        val intent = Intent(ctx, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val cpi = PendingIntent.getActivity(
            ctx, 0x5C2, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val b = Notification.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(detail)
            .setContentIntent(cpi)
            .setOngoing(true)          // 持续通知：上岛的前置条件
            .setOnlyAlertOnce(true)
            .setCategory(Notification.CATEGORY_STATUS)
            .setShowWhen(false)
            .setVibrate(longArrayOf(0, 200, 120, 200))

        if (Build.VERSION.SDK_INT >= 36) {
            runCatching {
                Notification.Builder::class.java
                    .getMethod("setShortCriticalText", CharSequence::class.java)
                    .invoke(b, short)
            }
            runCatching {
                Notification.Builder::class.java
                    .getMethod("setRequestPromotedOngoing", Boolean::class.javaPrimitiveType)
                    .invoke(b, true)
            }
        }
        return b.build()
    }

    private fun post(ctx: Context, id: Int, n: Notification) {
        try {
            ctx.getSystemService(NotificationManager::class.java)?.notify(id, n)
        } catch (_: SecurityException) {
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
