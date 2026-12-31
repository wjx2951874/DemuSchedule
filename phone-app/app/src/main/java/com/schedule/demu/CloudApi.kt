package com.schedule.demu

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

/**
 * 云端 API 网络层（DemuCloud + DemuAccount）
 *
 * 认证服务：https://account.handemu.com（注册/登录/验证码，返回 JWT）
 * 业务服务：https://api.handemu.com（me / 课表同步 / 一次性兑换码，Bearer JWT）
 *
 * 说明：
 * - 用 HttpURLConnection 零依赖实现（项目未引入 OkHttp/Retrofit）
 * - CF 免费版国内链路偶发 503（upstream connect error），统一在这里重试 3 次（间隔 1.5s）
 * - 错误统一抛 CloudException，UI 层 toast 即可
 */

open class CloudException(message: String) : Exception(message)

/** 凭证失效（401）：调用方应清掉本地登录态并回到登录页 */
class CloudAuthExpired(message: String) : CloudException(message)

data class CloudLogin(
    val token: String,
    val email: String,
    val username: String,
    val nickname: String,
)

data class CloudMe(
    val id: Long,
    val email: String,
    val username: String,
    val nickname: String,
    val emailVerified: Boolean,
    val createdAt: String,
    val avatar: String = "",
    val avatarPrevious: String? = null,
    val isAdmin: Boolean = false,
    /** /me 校验通过后回发的新令牌（滑动续期），落地后替换本地旧 token；没有则保持原样 */
    val token: String? = null,
)

object CloudApi {
    private const val AUTH = "https://account.handemu.com"
    private const val API = "https://api.handemu.com"
    private const val MAX_RETRY = 5

    // ---------- 底层请求（带重试，主线程外调用） ----------
    private fun rawRequest(method: String, url: String, body: String?, token: String?): Pair<Int, String> {
        var last: Pair<Int, String>? = null
        for (attempt in 1..MAX_RETRY) {
            try {
                val conn = URL(url).openConnection() as HttpURLConnection
                try {
                    if (method == "PATCH") {
                        conn.requestMethod = "POST"
                        runCatching {
                            val f = HttpURLConnection::class.java.getDeclaredField("method")
                            f.isAccessible = true
                            f.set(conn, "PATCH")
                        }
                    } else {
                        conn.requestMethod = method
                    }
                    conn.connectTimeout = 8000
                    conn.readTimeout = 12000
                    conn.setRequestProperty("Accept", "application/json")
                    conn.setRequestProperty("Content-Type", "application/json")
                    if (token != null) conn.setRequestProperty("Authorization", "Bearer $token")
                    if (body != null) {
                        conn.doOutput = true
                        conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
                    }
                    val code = conn.responseCode
                    val stream = if (code in 200..299) conn.inputStream else conn.errorStream
                    val text = if (stream != null) {
                        BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
                    } else ""
                    val result = code to text
                    // 5xx 与网关超时静默重试；其余（含 4xx）直接返回
                    if (code < 500) return result
                    last = result
                } finally {
                    conn.disconnect()
                }
            } catch (e: Exception) {
                last = -1 to ("网络异常（${e.javaClass.simpleName}）：${e.message ?: "无详细信息"}")
            }
            if (attempt < MAX_RETRY) Thread.sleep(1200L * attempt)
        }
        return last ?: (-1 to "网络错误")
    }

    private fun throwIfError(code: Int, text: String) {
        if (code in 200..299) return
        // 网络/网关类失败（已经静默重试过多次）：只给一句人话
        if (code <= 0 || code >= 500) throw CloudException("网络不太好，稍后会自动重试")
        val msg = try {
            val o = JSONObject(text)
            if (o.has("detail")) o.getString("detail")
            else if (o.has("error")) o.getString("error")
            else null
        } catch (_: Exception) { null }
        if (code == 401) {
            // 只有明确的凭证失效才退登；其它 401（比如后台权限）按普通错误提示
            val credentialIssue = msg == null ||
                listOf("未登录", "登录已过期", "无效凭证", "用户不存在").any { msg.contains(it) }
            if (credentialIssue) throw CloudAuthExpired(msg ?: "登录已过期，请重新登录")
            throw CloudException(msg ?: "请求失败（HTTP 401）")
        }
        throw CloudException(msg ?: "请求失败（HTTP $code）")
    }

    private fun parseLogin(text: String): CloudLogin {
        val o = JSONObject(text)
        val token = o.optString("token", "")
        if (token.isEmpty()) throw CloudException("登录响应缺少 token")
        return CloudLogin(
            token = token,
            email = o.optString("email", ""),
            username = o.optString("username", ""),
            nickname = o.optString("nickname", o.optString("email", "").substringBefore("@")),
        )
    }

    // ---------- 认证（DemuAccount） ----------
    suspend fun sendCode(email: String) = withContext(Dispatchers.IO) {
        val (code, text) = rawRequest("POST", "$AUTH/api/auth/send-code",
            JSONObject().put("email", email.trim()).toString(), null)
        throwIfError(code, text)
        JSONObject(text).optString("message", "验证码已发送")
    }

    suspend fun register(email: String, password: String, code: String, username: String, nickname: String?): CloudLogin =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
                .put("email", email.trim())
                .put("password", password)
                .put("code", code.trim())
                .put("username", username.trim())
            if (!nickname.isNullOrBlank()) body.put("nickname", nickname.trim())
            val (c, t) = rawRequest("POST", "$AUTH/api/auth/register", body.toString(), null)
            throwIfError(c, t)
            parseLogin(t)
        }

    /** 重置密码验证码（/api/auth/forgot-code，防止枚举：账号不存在也返回成功文案） */
    suspend fun forgotCode(identifier: String) = withContext(Dispatchers.IO) {
        val body = JSONObject().put("identifier", identifier.trim())
        val (c, t) = rawRequest("POST", "$AUTH/api/auth/forgot-code", body.toString(), null)
        throwIfError(c, t)
    }

    /** 验码重设密码并直接登录（/api/auth/reset-password，旧会话强制下线） */
    suspend fun resetPassword(identifier: String, code: String, password: String): CloudLogin =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
                .put("identifier", identifier.trim())
                .put("code", code.trim())
                .put("password", password)
            val (c, t) = rawRequest("POST", "$AUTH/api/auth/reset-password", body.toString(), null)
            throwIfError(c, t)
            parseLogin(t)
        }

    suspend fun login(identifier: String, password: String): CloudLogin = withContext(Dispatchers.IO) {
        val body = JSONObject().put("identifier", identifier.trim()).put("password", password)
        val (c, t) = rawRequest("POST", "$AUTH/api/auth/login", body.toString(), null)
        throwIfError(c, t)
        parseLogin(t)
    }

    suspend fun me(token: String): CloudMe = withContext(Dispatchers.IO) {
        val (c, t) = rawRequest("GET", "$AUTH/api/auth/me", null, token)
        throwIfError(c, t)
        val o = JSONObject(t)
        CloudMe(
            id = o.optLong("id", 0),
            email = o.optString("email", ""),
            username = o.optString("username", ""),
            nickname = o.optString("nickname", ""),
            emailVerified = o.optBoolean("email_verified", false),
            createdAt = o.optString("created_at", ""),
            avatar = o.optString("avatar").ifBlank { o.optString("avatarUrl") },
            avatarPrevious = o.optString("avatar_previous").takeIf { it.isNotBlank() },
            isAdmin = o.optBoolean("is_admin", false),
            token = o.optString("token").ifBlank { null },
        )
    }

    /** 修改昵称 / 头像（avatar 传 data URL，上限 200KB）；返回最新账户信息 */
    suspend fun updateProfile(token: String, nickname: String? = null, avatar: String? = null): CloudMe =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
            if (nickname != null) body.put("nickname", nickname)
            if (avatar != null) body.put("avatar", avatar)
            val (c, t) = rawRequest("PATCH", "$AUTH/api/auth/profile", body.toString(), token)
            throwIfError(c, t)
            val o = JSONObject(t)
            CloudMe(
                id = o.optLong("id", 0),
                email = o.optString("email", ""),
                username = o.optString("username", ""),
                nickname = o.optString("nickname", ""),
                emailVerified = o.optBoolean("email_verified", false),
                createdAt = o.optString("created_at", ""),
                avatar = o.optString("avatar", ""),
                avatarPrevious = o.optString("avatar_previous").takeIf { it.isNotBlank() },
                isAdmin = false,
            )
        }

    /** 头像写回：dataUrl 传 null 为清空（旧图入历史）；返回最新账户信息 */
    suspend fun updateAvatar(token: String, dataUrl: String?): CloudMe =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
            if (dataUrl == null) body.put("avatar", JSONObject.NULL)
            else body.put("avatar", dataUrl)
            val (c, t) = rawRequest("PATCH", "$AUTH/api/auth/profile", body.toString(), token)
            throwIfError(c, t)
            val o = JSONObject(t)
            CloudMe(
                id = o.optLong("id", 0),
                email = o.optString("email", ""),
                username = o.optString("username", ""),
                nickname = o.optString("nickname", ""),
                emailVerified = o.optBoolean("email_verified", false),
                createdAt = o.optString("created_at", ""),
                avatar = o.optString("avatar", ""),
                avatarPrevious = o.optString("avatar_previous").takeIf { it.isNotBlank() },
                isAdmin = false,
            )
        }

    /** 恢复上一次头像：后端把 avatar_previous 回填为当前头像 */
    suspend fun restoreAvatar(token: String): CloudMe =
        withContext(Dispatchers.IO) {
            val body = JSONObject().put("avatar", "__restore__")
            val (c, t) = rawRequest("PATCH", "$AUTH/api/auth/profile", body.toString(), token)
            throwIfError(c, t)
            val o = JSONObject(t)
            CloudMe(
                id = o.optLong("id", 0),
                email = o.optString("email", ""),
                username = o.optString("username", ""),
                nickname = o.optString("nickname", ""),
                emailVerified = o.optBoolean("email_verified", false),
                createdAt = o.optString("created_at", ""),
                avatar = o.optString("avatar", ""),
                avatarPrevious = o.optString("avatar_previous").takeIf { it.isNotBlank() },
                isAdmin = false,
            )
        }

    /** 用户名占用检测：true=未被占用；不可用 / 格式不符抛异常并带可读 message */
    suspend fun checkUsername(username: String): Boolean = withContext(Dispatchers.IO) {
        val body = JSONObject().put("username", username.trim())
        val (c, t) = rawRequest("POST", "$AUTH/api/auth/check-username", body.toString(), null)
        if (c in 200..299) {
            val available = runCatching { JSONObject(t).optBoolean("available", false) }.getOrNull()
            if (available == true) return@withContext true
        }
        val msg = runCatching { JSONObject(t).optString("detail") }.getOrNull()
        throw CloudException(msg ?: "用户名不可用，请更换")
    }

    /** 第一步预检：校验邮箱验证码是否正确，不消费验证码；404（老 Worker）直接放过 */
    suspend fun checkCode(email: String, code: String) = withContext(Dispatchers.IO) {
        val body = JSONObject().put("email", email.trim()).put("code", code.trim())
        val (c, t) = rawRequest("POST", "$AUTH/api/auth/check-code", body.toString(), null)
        if (c == 404) return@withContext
        throwIfError(c, t)
    }

    /** 已登录：给当前绑定邮箱发重置验证码，返回提示文案 */
    suspend fun sendResetCode(token: String): String = withContext(Dispatchers.IO) {
        val (c, t) = rawRequest("POST", "$AUTH/api/auth/send-reset-code", "{}", token)
        throwIfError(c, t)
        runCatching { JSONObject(t).optString("message") }.getOrNull() ?: "验证码已发送到当前邮箱"
    }

    /** 已登录：邮箱验证码重置密码，返回带新 token 的登录态（旧会话全部失效） */
    suspend fun resetPasswordByCode(token: String, code: String, password: String): CloudLogin =
        withContext(Dispatchers.IO) {
            val body = JSONObject().put("code", code.trim()).put("password", password)
            val (c, t) = rawRequest("POST", "$AUTH/api/auth/reset-password-by-code", body.toString(), token)
            throwIfError(c, t)
            parseLogin(t)
        }

    /** 换绑邮箱验证码：target="old" 发到当前邮箱，"new" 发到 newEmail */
    suspend fun sendEmailChangeCode(token: String, target: String, email: String = ""): String =
        withContext(Dispatchers.IO) {
            val body = JSONObject().put("target", target)
            if (email.isNotBlank()) body.put("email", email)
            val (c, t) = rawRequest("POST", "$AUTH/api/auth/change-email/send-code", body.toString(), token)
            throwIfError(c, t)
            JSONObject(t).optString("message", "验证码已发送")
        }

    /** 换绑邮箱：旧邮箱验证码 + 新邮箱验证码，成功后返回最新账户信息（一个月一次） */
    suspend fun changeEmail(token: String, oldCode: String, newCode: String, newEmail: String): CloudMe =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
                .put("oldCode", oldCode)
                .put("newCode", newCode)
                .put("newEmail", newEmail)
            val (c, t) = rawRequest("POST", "$AUTH/api/auth/change-email", body.toString(), token)
            throwIfError(c, t)
            val o = JSONObject(t)
            CloudMe(
                id = o.optLong("id", 0),
                email = o.optString("email", ""),
                username = o.optString("username", ""),
                nickname = o.optString("nickname", ""),
                emailVerified = o.optBoolean("email_verified", false),
                createdAt = o.optString("created_at", ""),
                avatar = o.optString("avatar", ""),
            )
        }

    /** 修改密码：成功后旧 token 全部失效，返回新 token（需替换本地保存的 token） */
    suspend fun changePassword(token: String, oldPassword: String, newPassword: String): Pair<String, String> =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
                .put("oldPassword", oldPassword)
                .put("newPassword", newPassword)
            val (c, t) = rawRequest("POST", "$AUTH/api/auth/change-password", body.toString(), token)
            throwIfError(c, t)
            val o = JSONObject(t)
            val newToken = o.optString("token", "")
            if (newToken.isBlank()) throw CloudException("服务器未返回新凭证，请重新登录")
            newToken to o.optString("message", "密码已更新")
        }

    // ---------- 管理后台（DemuCloud /api/admin/*，需 is_admin） ----------
    data class AdminOverview(val total: Int, val unused: Int, val used: Int, val disabled: Int)
    data class RedeemCode(
        val code: String,
        val days: Int,
        val usedBy: String,
        val usedAt: Long,
        val createdAt: Long,
        val note: String,
        val disabled: Boolean,
    )

    suspend fun adminOverview(token: String): AdminOverview = withContext(Dispatchers.IO) {
        val (c, t) = rawRequest("GET", "$API/api/admin/overview", null, token)
        throwIfError(c, t)
        val o = JSONObject(t)
        AdminOverview(
            total = o.optInt("total", 0),
            unused = o.optInt("unused", 0),
            used = o.optInt("used", 0),
            disabled = o.optInt("disabled", 0),
        )
    }

    suspend fun adminCodes(token: String, status: String = "all", limit: Int = 100): List<RedeemCode> =
        withContext(Dispatchers.IO) {
            val (c, t) = rawRequest("GET", "$API/api/admin/codes?status=$status&limit=$limit", null, token)
            throwIfError(c, t)
            val arr = JSONObject(t).optJSONArray("codes") ?: return@withContext emptyList()
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                RedeemCode(
                    code = o.optString("code"),
                    days = o.optInt("days", 0),
                    usedBy = o.optString("used_by"),
                    usedAt = o.optLong("used_at", 0),
                    createdAt = o.optLong("created_at", 0),
                    note = o.optString("note"),
                    disabled = o.optInt("disabled", 0) == 1,
                )
            }
        }

    suspend fun adminGenerateCodes(token: String, count: Int, days: Int, note: String): List<String> =
        withContext(Dispatchers.IO) {
            val body = JSONObject().put("count", count).put("days", days).put("note", note)
            val (c, t) = rawRequest("POST", "$API/api/admin/codes", body.toString(), token)
            throwIfError(c, t)
            val arr = JSONObject(t).optJSONArray("codes") ?: return@withContext emptyList()
            (0 until arr.length()).map { arr.getString(it) }
        }

    suspend fun adminSetCodeDisabled(token: String, codes: List<String>, disabled: Boolean): Int =
        withContext(Dispatchers.IO) {
            val body = JSONObject().put("codes", org.json.JSONArray(codes)).put("disabled", disabled)
            val (c, t) = rawRequest("POST", "$API/api/admin/codes/status", body.toString(), token)
            throwIfError(c, t)
            JSONObject(t).optInt("changed", 0)
        }

    // ---------- 业务（DemuCloud，Bearer JWT） ----------
    suspend fun bizMe(token: String): Pair<JSONObject, Boolean> = withContext(Dispatchers.IO) {
        // 返回 (user 对象, 是否 VIP)。会员到期时间字段各家后端叫法不一，统一由 planExpireOf 兜底解析
        val (c, t) = rawRequest("GET", "$API/api/me?project=demu", null, token)
        throwIfError(c, t)
        val o = JSONObject(t)
        val user = o.optJSONObject("user") ?: JSONObject()
        val expire = planExpireOf(user).let { if (it > 0L) it else planExpireOf(o) }
        val nestedVip = user.optJSONObject("projects")?.optJSONObject("demu")?.optBoolean("vip", false) ?: false
        val vip = o.optBoolean("vip", false) ||
            user.optBoolean("vip", false) ||
            nestedVip ||
            (expire > System.currentTimeMillis())
        if (expire > 0L) user.put("planExpire", expire)
        user.put("vip", vip)
        user to vip
    }

    /** 到期时间戳可能是毫秒/秒、字符串/数字，字段名也五花八门，全部扫一遍 */
    fun planExpireOf(o: JSONObject): Long {
        val keys = listOf("planExpire", "plan_expire", "vipExpire", "vip_expire", "expireAt", "expire_at", "vipExpireAt")
        for (k in keys) {
            if (!o.has(k) || o.isNull(k)) continue
            val raw = o.opt(k)
            var v = when (raw) {
                is Number -> raw.toLong()
                is String -> raw.trim().toLongOrNull() ?: parseDateToMillis(raw)
                else -> 0L
            }
            if (v in 1..9_999_999_999L) v *= 1000 // 秒 → 毫秒
            if (v > 0L) return v
        }
        return 0L
    }

    private fun parseDateToMillis(text: String): Long = runCatching {
        java.time.Instant.parse(text.replace(" ", "T").let { if (it.endsWith("Z")) it else it + "Z" })
            .toEpochMilli()
    }.getOrElse {
        runCatching {
            java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US)
                .apply { timeZone = java.util.TimeZone.getTimeZone("UTC") }
                .parse(text)?.time ?: 0L
        }.getOrDefault(0L)
    }

    suspend fun activate(token: String, code: String): JSONObject = withContext(Dispatchers.IO) {
        val body = JSONObject().put("code", code.trim().uppercase()).put("project", "demu")
        val (c, t) = rawRequest("POST", "$API/api/redeem", body.toString(), token)
        throwIfError(c, t)
        JSONObject(t)
    }

    suspend fun scheduleGet(token: String): String? = withContext(Dispatchers.IO) {
        val (c, t) = rawRequest("GET", "$API/api/schedule", null, token)
        throwIfError(c, t)
        val o = JSONObject(t)
        if (o.isNull("data")) null else o.get("data").toString()
    }

    suspend fun schedulePut(token: String, scheduleJson: String): Long = withContext(Dispatchers.IO) {
        val body = JSONObject().put("data", JSONObject(scheduleJson))
        val (c, t) = rawRequest("PUT", "$API/api/schedule", body.toString(), token)
        throwIfError(c, t)
        JSONObject(t).optLong("updatedAt", 0)
    }
}
