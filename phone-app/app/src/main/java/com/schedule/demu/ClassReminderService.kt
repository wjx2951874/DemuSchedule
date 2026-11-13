package com.schedule.demu

import android.app.Notification
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * 课前提醒前台服务（上岛载体）
 *
 * 参考逸风工具箱的实测实现：
 * - foregroundServiceType="specialUse"，startForeground 显示提醒通知
 * - 通知 extras 直接放 android.requestPromotedOngoing=true
 * - 每秒刷新通知（倒计时短文本），持续到上课
 * - Android 16+ 才走前台服务路径（低版本退化为普通通知）
 */
class ClassReminderService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var job: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val title = intent?.getStringExtra(EXTRA_TITLE) ?: "上课提醒"
        val detail = intent?.getStringExtra(EXTRA_DETAIL) ?: ""
        val minutes = intent?.getIntExtra(EXTRA_MINUTES, 5) ?: 5
        val nid = intent?.getIntExtra(EXTRA_ID, 0x5C0) ?: 0x5C0

        ClassReminder.ensureChannel(this)
        val nm = getSystemService(NotificationManager::class.java)
        val first = ClassReminder.buildNotification(
            this, title, detail, String.format("%d:00", minutes)
        )

        // 手环镜像：实时通知不会同步到手环，普通通知才会；30 秒后自动撤销
        ClassReminder.ensureWatchChannel(this)
        runCatching {
            nm?.notify(nid + 0x1000, ClassReminder.buildWatchNotification(this, title, detail, minutes))
        }

        if (Build.VERSION.SDK_INT >= 36) {
            try {
                startForeground(nid, first, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
            } catch (t: Throwable) {
                // 后台禁止启动前台服务等：退化为普通通知，保证提醒不丢
                runCatching { nm?.notify(nid, first) }
                stopSelf()
                return START_NOT_STICKY
            }
        } else {
            runCatching { nm?.notify(nid, first) }
            stopSelf()
            return START_NOT_STICKY
        }

        // 每秒刷新倒计时，持续到"即将开始"，之后 30 秒收起
        job?.cancel()
        job = scope.launch {
            var left = minutes.coerceAtLeast(1) * 60
            while (left > 0) {
                delay(1000L)
                left -= 1
                val short = if (left <= 0) "即将开始"
                else String.format("%d:%02d", left / 60, left % 60)
                val n = ClassReminder.buildNotification(this@ClassReminderService, title, detail, short)
                runCatching { nm?.notify(nid, n) }
            }
            delay(30_000L)
            stopForeground(STOP_FOREGROUND_REMOVE)
            stopSelf()
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        job?.cancel()
        super.onDestroy()
    }

    companion object {
        const val EXTRA_TITLE = "title"
        const val EXTRA_DETAIL = "detail"
        const val EXTRA_MINUTES = "minutes"
        const val EXTRA_ID = "id"
    }
}
