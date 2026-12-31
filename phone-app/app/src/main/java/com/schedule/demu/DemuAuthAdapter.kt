package com.schedule.demu

import com.demu.account.ui.DemuAccountApi
import com.demu.account.ui.DemuAccountException
import com.demu.account.ui.DemuProfile
import com.demu.account.ui.DemuSession

/**
 * 本项目对 demu-account-ui 共享模块的网络适配层。
 * UI 只认 [DemuAccountApi]，具体请求走本项目已有的 CloudApi（account.handemu.com / api.handemu.com）。
 *
 * @param tokenProvider 每次调用现取当前登录 token，避免持有过期引用
 * @param onMeChanged 资料变更后回写最新资料，供宿主刷新缓存与账户卡片
 * @param onTokenUpdated 改密 / 重置拿到新 token 后回写
 */
class DemuAuthAdapter(
    private val tokenProvider: () -> String?,
    private val onMeChanged: (CloudMe) -> Unit = {},
    private val onTokenUpdated: (String) -> Unit = {},
) : DemuAccountApi {

    private fun requireToken(): String =
        tokenProvider()?.takeIf { it.isNotBlank() }
            ?: throw DemuAccountException("登录状态已失效，请重新登录")

    // ---------- 认证 ----------

    override suspend fun login(identifier: String, password: String): DemuSession =
        CloudApi.login(identifier, password).toSession()

    override suspend fun sendCode(email: String) {
        CloudApi.sendCode(email)
    }

    override suspend fun register(
        email: String,
        password: String,
        username: String,
        code: String,
        nickname: String,
    ): DemuSession {
        val r = CloudApi.register(email, password, code, username, nickname.ifBlank { null })
        if (nickname.isNotBlank()) {
            runCatching { CloudApi.updateProfile(requireToken(), nickname = nickname) }
        }
        return r.toSession()
    }

    override suspend fun forgotCode(identifier: String): String {
        CloudApi.forgotCode(identifier)
        return "验证码已发送"
    }

    override suspend fun resetPassword(identifier: String, code: String, password: String): DemuSession =
        CloudApi.resetPassword(identifier, code, password).toSession()

    override suspend fun checkUsername(username: String): Boolean =
        CloudApi.checkUsername(username)

    override suspend fun checkCode(email: String, code: String) {
        CloudApi.checkCode(email, code)
    }

    // ---------- 资料 / 头像 ----------

    override suspend fun me(): DemuProfile {
        val fresh = CloudApi.me(requireToken())
        fresh.token?.takeIf { it.isNotBlank() }?.let(onTokenUpdated)
        onMeChanged(fresh)
        return fresh.toProfile()
    }

    override suspend fun updateNickname(nickname: String): DemuProfile {
        val fresh = CloudApi.updateProfile(requireToken(), nickname = nickname)
        onMeChanged(fresh)
        return fresh.toProfile()
    }

    override suspend fun updateAvatar(dataUrl: String?): DemuProfile {
        val fresh = CloudApi.updateAvatar(requireToken(), dataUrl)
        onMeChanged(fresh)
        return fresh.toProfile()
    }

    override suspend fun restoreAvatar(): DemuProfile {
        val fresh = CloudApi.restoreAvatar(requireToken())
        onMeChanged(fresh)
        return fresh.toProfile()
    }

    // ---------- 邮箱 / 密码 ----------

    override suspend fun sendChangeEmailCode(target: String, newEmail: String): String =
        CloudApi.sendEmailChangeCode(requireToken(), target, newEmail)

    override suspend fun changeEmail(oldCode: String, newCode: String, newEmail: String): DemuProfile {
        val fresh = CloudApi.changeEmail(requireToken(), oldCode, newCode, newEmail)
        onMeChanged(fresh)
        return fresh.toProfile()
    }

    override suspend fun changePassword(oldPassword: String, newPassword: String): DemuSession {
        val (newToken, _) = CloudApi.changePassword(requireToken(), oldPassword, newPassword)
        onTokenUpdated(newToken)
        return DemuSession(token = newToken)
    }

    override suspend fun sendResetCode(): String =
        CloudApi.sendResetCode(requireToken())

    override suspend fun resetPasswordByCode(code: String, newPassword: String): DemuSession {
        val r = CloudApi.resetPasswordByCode(requireToken(), code, newPassword)
        onTokenUpdated(r.token)
        return r.toSession()
    }

    // ---------- 映射 ----------

    private fun CloudLogin.toSession(): DemuSession =
        DemuSession(
            token = token,
            email = email,
            username = username,
            nickname = nickname,
        )

    private fun CloudMe.toProfile(): DemuProfile =
        DemuProfile(
            id = id.toInt(),
            email = email,
            username = username,
            nickname = nickname,
            avatarUrl = avatar,
            avatarPrevious = avatarPrevious,
            createdAt = createdAt,
        )
}
