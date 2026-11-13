package com.schedule.demu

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
 * 课前提醒前台服务（上岛 + 手环同步载体）
 *
 * 一条通知、两段形态（通知栏始终只有一条）：
 * 1. 先用普通通知 startForeground → 小米运动健康把手环/手表同步过去（震动）
 * 2. 约 10 秒后同一通知原地换成实时通知 → 系统渲染成超级岛/灵动岛
 * 3. 每秒刷新 mm:ss 倒计时，到点显示"即将开始"，30 秒后关闭
 */
class ClassReminderService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var job: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val title = intent?.getStringExtra(EXTRA_TITLE) ?: "上课提醒"
        val detail = intent?.getStringExtra(EXTRA_DETAIL) ?: ""
        val minutes = (intent?.getIntExtra(EXTRA_MINUTES, 5) ?: 5).coerceAtLeast(1)
        val nid = intent?.getIntExtra(EXTRA_ID, 0x5C0) ?: 0x5C0

        ClassReminder.ensureChannel(this)
        ClassReminder.ensureWatchChannel(this)
        val nm = getSystemService(NotificationManager::class.java)

        // 第一段：普通通知（手环/手表可同步）
        val mirror = ClassReminder.buildWatchNotification(this, title, detail, minutes)
        if (Build.VERSION.SDK_INT >= 36) {
            try {
                startForeground(nid, mirror, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
            } catch (t: Throwable) {
                runCatching { nm?.notify(nid, mirror) }
                stopSelf()
                return START_NOT_STICKY
            }
        } else {
            runCatching { nm?.notify(nid, mirror) }
            stopSelf()
            return START_NOT_STICKY
        }

        job?.cancel()
        job = scope.launch {
            var left = minutes * 60 - ISLAND_DELAY_SEC
            delay(ISLAND_DELAY_SEC * 1000L)

            // 第二段：同一通知升级为实时通知 → 上岛
            val island = ClassReminder.buildNotification(this@ClassReminderService, title, detail, fmt(left))
            runCatching { startForeground(nid, island) }

            while (left > 0) {
                delay(1000L)
                left -= 1
                val n = ClassReminder.buildNotification(this@ClassReminderService, title, detail, fmt(left))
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

        /** 先让手环同步，再切换成岛 */
        private const val ISLAND_DELAY_SEC = 10

        private fun fmt(left: Int): String =
            if (left <= 0) "即将开始" else String.format("%d:%02d", left / 60, left % 60)
    }
}
