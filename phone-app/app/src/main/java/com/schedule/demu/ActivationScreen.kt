package com.schedule.demu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.InfiniteProgressIndicator
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.theme.MiuixTheme
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 会员激活二级页（卡片式，对齐 DemuSteps 登录页的视觉节奏）：
 * 卡外大标题 + 卡片内「当前状态 / 兑换码 / 立即兑换 / 说明」。
 * 后端 /api/redeem 的行为：校验兑换码未使用 → 从「当前到期时间与今天较晚者」往后叠加天数 → 写回 users.plan。
 */
@Composable
fun ActivationScreen(
    token: String,
    vip: Boolean,
    vipExpire: Long,
    onClose: () -> Unit,
    onActivated: (expireAt: Long) -> Unit,
    toast: (String) -> Unit,
) {
    val codeState = remember { TextFieldState() }
    var loading by remember { mutableStateOf(false) }
    var formError by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .background(MiuixTheme.colorScheme.surface)
    ) {
        val scroll = MiuixScrollBehavior()
        TopAppBar(
            title = "会员激活",
            largeTitle = "会员激活",
            scrollBehavior = scroll,
            navigationIcon = { TextButton("返回", onClick = onClose) }
        )

        Box(Modifier.fillMaxSize()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .imePadding()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
                    .padding(top = 24.dp, bottom = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Demu 会员",
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "云端课表备份与换机一键恢复",
                    fontSize = 14.sp,
                    color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(24.dp))

                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            text = "当前状态",
                            fontSize = 13.sp,
                            color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = if (vip && vipExpire > 0)
                                "会员已开通 · 有效期至 ${formatDate(vipExpire)}"
                            else "未开通会员",
                            fontSize = 17.sp,
                            color = if (vip) MiuixTheme.colorScheme.primary
                            else MiuixTheme.colorScheme.onBackground
                        )
                        if (vip && vipExpire > 0) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "剩余 ${daysLeft(vipExpire)} 天，续期会在当前到期时间上叠加",
                                fontSize = 12.sp,
                                color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            )
                        }
                        Spacer(Modifier.height(18.dp))

                        formError?.let { message ->
                            Text(
                                text = message,
                                color = Color(0xFFE5484D),
                                fontSize = 13.sp,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                        }

                        TextField(
                            label = "兑换码（DEMU-XXXX-XXXX）",
                            state = codeState,
                            enabled = !loading,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = {
                                val code = codeState.text.toString().trim().uppercase()
                                if (code.isEmpty()) {
                                    formError = "请输入兑换码"
                                    return@Button
                                }
                                loading = true
                                formError = null
                                scope.launch {
                                    try {
                                        val res: JSONObject = CloudApi.activate(token, code)
                                        val expire = res.optJSONObject("user")
                                            ?.let { CloudApi.planExpireOf(it) }
                                            ?.takeIf { it > 0L }
                                            ?: CloudApi.planExpireOf(res)
                                        toast("激活成功，有效期至 ${formatDate(expire)}")
                                        onActivated(expire)
                                    } catch (e: Exception) {
                                        formError = e.message ?: "激活失败，请稍后重试"
                                    } finally {
                                        loading = false
                                    }
                                }
                            },
                            enabled = !loading,
                            colors = ButtonDefaults.buttonColorsPrimary(),
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(if (loading) "兑换中…" else "立即兑换") }

                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "兑换码一码一次、兑换后立即绑定本账户；时长在当前到期日上叠加，无需重新登录。",
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                        )
                    }
                }
            }

            if (loading) {
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(MiuixTheme.colorScheme.surface.copy(alpha = 0.78f)),
                    contentAlignment = Alignment.Center
                ) { InfiniteProgressIndicator(size = 28.dp, color = MiuixTheme.colorScheme.onSurface) }
            }
        }
    }
}

fun formatDate(epochSec: Long): String {
    if (epochSec <= 0) return "—"
    val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.CHINA)
    return fmt.format(Date(epochSec * 1000))
}

private fun daysLeft(epochSec: Long): Int {
    val diff = epochSec * 1000 - System.currentTimeMillis()
    return if (diff <= 0) 0 else (diff / (24 * 3600 * 1000L)).toInt()
}
