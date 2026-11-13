package com.schedule.demu

import com.demu.account.ui.DemuAuthApi
import com.demu.account.ui.DemuAuthSession

/**
 * 本项目对 demu-account-ui 共享模块的网络适配层。
 * UI 只认 DemuAuthApi，具体请求走本项目已有的 CloudApi（account.handemu.com / api.handemu.com）。
 */
object DemuAuthAdapter : DemuAuthApi {

    override suspend fun login(identifier: String, password: String): DemuAuthSession {
        val r = CloudApi.login(identifier, password)
        return DemuAuthSession(r.token, r.email, r.username, r.nickname)
    }

    override suspend fun sendCode(email: String) {
        CloudApi.sendCode(email)
    }

    override suspend fun register(
        email: String,
        password: String,
        username: String,
        code: String,
        nickname: String,
    ): DemuAuthSession {
        val r = CloudApi.register(email, password, code, username, nickname.ifBlank { null })
        return DemuAuthSession(r.token, r.email, r.username, r.nickname)
    }

    override suspend fun forgotCode(identifier: String) {
        CloudApi.forgotCode(identifier)
    }

    override suspend fun resetPassword(
        identifier: String,
        code: String,
        password: String,
    ): DemuAuthSession {
        val r = CloudApi.resetPassword(identifier, code, password)
        return DemuAuthSession(r.token, r.email, r.username, r.nickname)
    }
}
