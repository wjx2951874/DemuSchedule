package com.schedule.demu

import android.service.notification.NotificationListenerService

/**
 * 通知使用权（读取、回复和控制通知）的轻量声明服务。
 *
 * 说明：
 * - 课前提醒上岛（promoted ongoing notification）**不依赖**本服务；
 * - 声明它只是为了让应用出现在系统「读取、回复和控制通知」列表中，便于用户按需授权；
 * - 当前不读取任何通知内容，只记录连接状态，遵循最小权限原则。
 * - 未来若做通知增强功能（如识别自己的通知状态），在此扩展。
 */
class DemuNotificationListener : NotificationListenerService() {

    override fun onListenerConnected() {
        super.onListenerConnected()
        getSharedPreferences(ClassReminder.PREFS, 0)
            .edit().putBoolean("nls_connected", true).apply()
    }

    override fun onListenerDisconnected() {
        super.onListenerDisconnected()
        getSharedPreferences(ClassReminder.PREFS, 0)
            .edit().putBoolean("nls_connected", false).apply()
    }
}
