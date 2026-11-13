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
 * 岛与手环通知同时发，不分先后：
 * 1. startForeground 立即挂上实时通知 → 系统马上渲染成超级岛/灵动岛
 * 2. 同一时刻另发一条低重要级普通通知（静默、不弹横幅）→ 小米运动健康同步到手环/手表
 * 3. 每秒刷新 mm:ss 倒计时，到点显示"即将开始"，30 秒后关闭并清掉手环那条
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
        val island = ClassReminder.buildNotification(
            this, title, detail, String.format("%d:%02d", minutes, 0)
        )

        if (Build.VERSION.SDK_INT >= 36) {
            try {
                startForeground(nid, island, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
            } catch (t: Throwable) {
                // 后台禁止启动前台服务等：退化为普通通知，保证提醒不丢
                runCatching { nm?.notify(nid, island) }
                stopSelf()
                return START_NOT_STICKY
            }
        } else {
            runCatching { nm?.notify(nid, island) }
            stopSelf()
            return START_NOT_STICKY
        }

        // 手环同步：与岛同时发出，低重要级不弹横幅，结束随服务一起撤销
        runCatching {
            nm?.notify(nid + 0x1000, ClassReminder.buildWatchNotification(this, title, detail, minutes))
        }

        // 每秒刷新倒计时，持续到"即将开始"，之后 30 秒收起
        job?.cancel()
        job = scope.launch {
            var left = minutes * 60
            while (left > 0) {
                delay(1000L)
                left -= 1
                val n = ClassReminder.buildNotification(this@ClassReminderService, title, detail, fmt(left))
                runCatching { nm?.notify(nid, n) }
            }
            delay(30_000L)
            runCatching { nm?.cancel(nid + 0x1000) }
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

        private fun fmt(left: Int): String =
            if (left <= 0) "即将开始" else String.format("%d:%02d", left / 60, left % 60)
    }
}
