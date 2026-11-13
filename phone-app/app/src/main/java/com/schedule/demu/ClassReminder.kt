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
import android.widget.RemoteViews
import java.io.File
import java.util.Calendar

/**
 * 手机端课前提醒（Android 16+ 上岛）
 *
 * 实现对齐逸风工具箱实测方案（反编译确认）：
 * - 载体：前台服务 ClassReminderService（foregroundServiceType=specialUse）+ startForeground
 * - 渠道："Live Updates 实时通知"，IMPORTANCE_DEFAULT
 * - 上岛：通知 extras 直接放 android.requestPromotedOngoing=true + ONGOING/ONLY_ALERT_ONCE
 * - 每秒刷新倒计时 → 系统按"实时活动"渲染成超级岛/灵动岛
 * - Android 16 以下自动退化普通通知，不需要 Shizuku/root/厂商白名单
 */
object ClassReminder {
    const val CHANNEL_ID = "class_reminder_v2"

    /** 静默渠道：只同步手环/手表，手机端不弹出、不上岛（IMPORTANCE_MIN） */
    const val SILENT_CHANNEL_ID = "class_reminder_silent"
    /** 不上岛模式：一条正常普通通知（会提示，手环同步） */
    const val PLAIN_CHANNEL_ID = "class_reminder_plain"
    const val KEY_SILENT = "phone_remind_silent"

    fun isSilent(ctx: Context): Boolean =
        ctx.getSharedPreferences(PREFS, 0).getBoolean(KEY_SILENT, false)

    fun ensurePlainChannel(ctx: Context) {
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(PLAIN_CHANNEL_ID) == null) {
            nm.createNotificationChannel(
                NotificationChannel(PLAIN_CHANNEL_ID, "课前提醒", NotificationManager.IMPORTANCE_DEFAULT).apply {
                    description = "上课前的普通通知提醒（不上岛），会同步到手环"
                    enableVibration(true)
                }
            )
        }
    }

    /** 不上岛模式：一条完整的普通通知，手机正常提示 + 手环同步 */
    fun buildPlainNotification(ctx: Context, title: String, detail: String, short: String): Notification {
        val cpi = PendingIntent.getActivity(
            ctx, 0x5C5,
            Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val b = Notification.Builder(ctx, PLAIN_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_reminder)
            .setContentTitle(title)
            .setContentText("$short · $detail".trim(' ', '·'))
            .setContentIntent(cpi)
            .setAutoCancel(true)
        appIcon(ctx)?.let { b.setLargeIcon(it) }
        return b.build()
    }

    fun ensureSilentChannel(ctx: Context) {
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(SILENT_CHANNEL_ID) == null) {
            nm.createNotificationChannel(
                NotificationChannel(SILENT_CHANNEL_ID, "课前提醒（仅手环）", NotificationManager.IMPORTANCE_MIN).apply {
                    description = "不响铃、不弹出、不上岛，只同步到手环/手表"
                    setSound(null, null)
                    enableVibration(false)
                    setShowBadge(false)
                }
            )
        }
    }

    /** 静默提醒：普通通知（手环能同步），最低重要级（手机不打扰） */
    fun buildSilentNotification(ctx: Context, title: String, detail: String): Notification {
        val cpi = PendingIntent.getActivity(
            ctx, 0x5C4,
            Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val b = Notification.Builder(ctx, SILENT_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_reminder)
            .setContentTitle(title)
            .setContentText(detail)
            .setContentIntent(cpi)
            .setAutoCancel(true)
        appIcon(ctx)?.let { b.setLargeIcon(it) }
        return b.build()
    }

    /** 手环同步渠道：普通通知才会被小米运动健康镜像到手表/手环 */
    const val WATCH_CHANNEL_ID = "class_reminder_watch_v4"

    fun ensureWatchChannel(ctx: Context) {
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(WATCH_CHANNEL_ID) == null) {
            nm.createNotificationChannel(
                NotificationChannel(WATCH_CHANNEL_ID, "课前提醒（手环同步）", NotificationManager.IMPORTANCE_MIN).apply {
                    description = "只同步手环/手表：完全不弹出、不响铃、不占状态栏"
                    setSound(null, null)
                    enableVibration(false)
                }
            )
        }
    }

    /**
     * 手环镜像通知：HyperOS 的"实时通知"不会同步到手环，只有普通通知才会。
     * 因此额外发一条静默普通通知，30 秒后自动撤销——手环已留档，通知栏恢复只剩岛。
     */
    fun buildWatchNotification(ctx: Context, title: String, detail: String, minutes: Int): Notification {
        val cpi = PendingIntent.getActivity(
            ctx, 0x5C3,
            Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val b = Notification.Builder(ctx, WATCH_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_reminder)
            .setContentTitle(title)
            .setContentText(if (detail.isBlank()) "${minutes}分钟后上课" else "${minutes}分钟后上课 · $detail")
            .setContentIntent(cpi)
            .setAutoCancel(true)
            // 不自动撤销：手环需要时间同步；这条通知本身无声音、无图标、折叠在最低处
        appIcon(ctx)?.let { b.setLargeIcon(it) }
        return b.build()
    }
    const val PREFS = "demu_prefs"
    const val KEY_ENABLED = "phone_remind"
    const val KEY_LAST = "phone_remind_last"
    const val ACTION_CHECK = "com.schedule.demu.REMIND_CHECK"
    const val ACTION_DISMISS = "com.schedule.demu.REMIND_DISMISS"

    fun isEnabled(ctx: Context): Boolean =
        ctx.getSharedPreferences(PREFS, 0).getBoolean(KEY_ENABLED, false)

    fun ensureChannel(ctx: Context) {
        val nm = ctx.getSystemService(NotificationManager::class.java) ?: return
        if (nm.getNotificationChannel(CHANNEL_ID) == null) {
            nm.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "课前提醒（实时）", NotificationManager.IMPORTANCE_DEFAULT).apply {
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
            Notification.Builder::class.java.getMethod("setShortCriticalText", String::class.java)
        }.isSuccess
        val ch = nm?.getNotificationChannel(CHANNEL_ID)
        return "SDK ${Build.VERSION.SDK_INT} · 提升通知${if (canPost) "支持" else "不支持"} · " +
            "shortText ${if (hasShortText) "✓" else "✗"} · " +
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

    /** 立即弹一条提醒（设置页「立即提醒」按钮），优先真实课程，无课表用示例 */
    fun notifyTest(ctx: Context, schIn: Schedule? = null, minutesIn: Int? = null) {
        // 优先用界面内存里的课表与「提前提醒」分钟数（文件可能是旧值/未落盘）
        val sch = schIn ?: runCatching {
            val f = File(ctx.filesDir, "schedule.json")
            if (f.exists()) Schedule.fromJson(f.readText()) else null
        }.getOrNull()
        val minutes = (minutesIn ?: sch?.remind?.minutes ?: 5)
            .coerceIn(0, 60).let { if (it <= 0) 1 else it }
        val p = sch?.periods?.sortedBy { it.id }?.firstOrNull()
        val c = sch?.courses?.firstOrNull { pp -> p != null && pp.period == p.id }
            ?: sch?.courses?.firstOrNull()
        if (p != null && c != null) {
            startCountdown(ctx, c, p, minutes)
        } else {
            startCountdown(
                ctx,
                Course(1, 1, "语文", "高二(1)班", 0, null, "王老师"),
                Period(1, "08:00", "08:45"),
                minutes
            )
        }
    }

    /** 启动前台服务承载提醒（上岛）；后台启动受限时退化为普通通知 */
    fun startCountdown(ctx: Context, c: Course, p: Period, minutes: Int) {
        ensureChannel(ctx)
        // 岛胶囊是「标题 + 内容」两栏：标题放课程名、内容只放倒计时 → 左课程右倒计时
        val title = c.name
        val detail = buildList {
            if (c.location.isNotBlank()) add(c.location)
            if (c.teacher.isNotBlank()) add(c.teacher)
        }.joinToString(" · ").ifBlank { "上课提醒" }
        val id = 0x5C0 + p.id
        // 静默模式：只发一条最低重要级普通通知，手环同步、手机不打扰
        if (isSilent(ctx)) {
            // 不上岛：直接发一条正常普通通知（手机提示 + 手环同步）
            ensurePlainChannel(ctx)
            postNotification(
                ctx, id,
                buildPlainNotification(ctx, title, detail, "${minutes}分钟后上课")
            )
            return
        }
        val i = Intent(ctx, ClassReminderService::class.java)
            .putExtra(ClassReminderService.EXTRA_TITLE, title)
            .putExtra(ClassReminderService.EXTRA_DETAIL, detail)
            .putExtra(ClassReminderService.EXTRA_MINUTES, minutes.coerceAtLeast(1))
            .putExtra(ClassReminderService.EXTRA_ID, id)
        try {
            if (Build.VERSION.SDK_INT >= 26) ctx.startForegroundService(i) else ctx.startService(i)
        } catch (t: Throwable) {
            // Android 12+ 后台禁止启动前台服务：退化普通通知，提醒不丢
            val short = String.format("%d:00", minutes.coerceAtLeast(1))
            runCatching { postNotification(ctx, id, buildNotification(ctx, title, detail, short)) }
        }
    }

    /** 应用图标（大卡片左侧），缓存避免每秒重复解码 */
    @Volatile
    private var cachedIcon: android.graphics.Bitmap? = null

    /** 把文字画成方形位图当通知大图标：胶囊左侧就显示这段文字（逸风同款思路） */
    private fun textIcon(text: String, sizePx: Int = 168): android.graphics.Bitmap {
        val bmp = android.graphics.Bitmap.createBitmap(sizePx, sizePx, android.graphics.Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(bmp)
        val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.WHITE
            textAlign = android.graphics.Paint.Align.CENTER
            textSize = sizePx * (if (text.length <= 2) 0.44f else if (text.length <= 3) 0.32f else 0.24f)
            isFakeBoldText = true
        }
        val baseline = sizePx / 2f - (paint.descent() + paint.ascent()) / 2f
        canvas.drawText(text, sizePx / 2f, baseline, paint)
        return bmp
    }

    private fun appIcon(ctx: Context): android.graphics.Bitmap? {
        cachedIcon?.let { return it }
        val bmp = runCatching {
            android.graphics.BitmapFactory.decodeResource(ctx.resources, R.mipmap.ic_launcher)
        }.getOrNull()
        cachedIcon = bmp
        return bmp
    }

    /** 构建提醒通知（供前台服务复用） */
    fun buildNotification(ctx: Context, title: String, detail: String, short: String): Notification {
        val intent = Intent(ctx, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val cpi = PendingIntent.getActivity(
            ctx, 0x5C2, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val b = Notification.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_reminder)
            .setContentTitle(title)
            .setContentText(short)
            .setContentIntent(cpi)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setCategory(Notification.CATEGORY_STATUS)
            .setShowWhen(false)
            .setVibrate(longArrayOf(0, 200, 120, 200))

        // 通知上带「关闭」按钮：前台服务通知划不掉，给用户一个明确出口
        runCatching {
            val dismissPi = PendingIntent.getBroadcast(
                ctx, 0x5C4,
                Intent(ctx, ClassReminderReceiver::class.java).setAction(ACTION_DISMISS),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            b.addAction(
                Notification.Action.Builder(
                    android.graphics.drawable.Icon.createWithResource(ctx, R.drawable.ic_reminder),
                    "关闭",
                    dismissPi
                ).build()
            )
        }
        b.setColor(0xFF3DDC84.toInt())

        // 左侧 = 大图标（科目文字图），右侧 = 短文本（倒计时）。必须在 build() 之前设置
        if (Build.VERSION.SDK_INT >= 36) {
            runCatching {
                Notification.Builder::class.java
                    .getMethod("setShortCriticalText", String::class.java)
                    .invoke(b, "$title $short")
            }
        }
        val n = b.build()
        if (Build.VERSION.SDK_INT >= 36) {
            runCatching {
                n.extras.putCharSequence("android.title", title)
                n.extras.putCharSequence("android.text", "$title $short")
                n.extras.putBoolean("android.requestPromotedOngoing", true)
            }
        }
        return n
    }

    private fun postNotification(ctx: Context, id: Int, n: Notification) {
        runCatching { ctx.getSystemService(NotificationManager::class.java)?.notify(id, n) }
    }
}

/** AlarmManager 触发 + 开机恢复 */
class ClassReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action == ClassReminder.ACTION_DISMISS) {
            // 用户点「关闭」：停服务 + 撤掉岛和所有提醒通知
            runCatching { context.stopService(Intent(context, ClassReminderService::class.java)) }
            runCatching { context.getSystemService(NotificationManager::class.java)?.cancelAll() }
            return
        }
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
