package com.schedule.demu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 登录 / 注册全屏页（二级页，不是弹窗）：
 * 顶部返回 + 标题，登录 / 注册切换，注册带邮箱验证码倒计时。
 * 结构参照 DemuSteps 的 LoginScreen。
 */
@Composable
fun LoginScreen(
    onClose: () -> Unit,
    onLoggedIn: (CloudLogin) -> Unit,
    toast: (String) -> Unit,
) {
    var isLogin by remember { mutableStateOf(true) }
    var busy by remember { mutableStateOf(false) }
    var cooldown by remember { mutableIntStateOf(0) }

    val identifier = remember { TextFieldState() }
    val email = remember { TextFieldState() }
    val username = remember { TextFieldState() }
    val password = remember { TextFieldState() }
    val code = remember { TextFieldState() }
    val nickname = remember { TextFieldState() }

    val scope = rememberCoroutineScope()

    fun tick() {
        cooldown = 60
        scope.launch {
            for (left in 59 downTo 0) {
                delay(1000)
                cooldown = left
                if (left == 0) break
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(MiuixTheme.colorScheme.surface)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton("返回", onClick = onClose)
            Spacer(Modifier.weight(1f))
        }
        Spacer(Modifier.height(8.dp))
        Text("Demu账户", style = MiuixTheme.textStyles.title2, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(4.dp))
        Text(
            if (isLogin) "登录后可在多台设备同步课表" else "注册 Demu 账户，同步课表并开通会员",
            fontSize = 12.sp,
            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
        )
        Spacer(Modifier.height(14.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(
                "登录",
                onClick = { isLogin = true },
                textStyle = MiuixTheme.textStyles.body1.copy(
                    fontWeight = if (isLogin) FontWeight.Medium else FontWeight.Normal,
                    color = if (isLogin) MiuixTheme.colorScheme.primary
                    else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            )
            TextButton(
                "注册",
                onClick = { isLogin = false },
                textStyle = MiuixTheme.textStyles.body1.copy(
                    fontWeight = if (!isLogin) FontWeight.Medium else FontWeight.Normal,
                    color = if (!isLogin) MiuixTheme.colorScheme.primary
                    else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            )
        }
        Spacer(Modifier.height(12.dp))

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                if (isLogin) {
                    TextField(state = identifier, label = "邮箱或用户名", modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    TextField(state = password, label = "密码", modifier = Modifier.fillMaxWidth())
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextField(state = email, label = "邮箱", modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(8.dp))
                        TextButton(
                            if (cooldown > 0) "${cooldown}s" else "获取验证码",
                            onClick = {
                                if (cooldown > 0 || busy) return@TextButton
                                val addr = email.text.toString().trim()
                                if (!addr.contains("@")) {
                                    toast("请输入正确的邮箱")
                                    return@TextButton
                                }
                                busy = true
                                scope.launch {
                                    try {
                                        val msg = CloudApi.sendCode(addr)
                                        toast(msg)
                                        tick()
                                    } catch (e: Exception) {
                                        toast(e.message ?: "验证码发送失败")
                                    } finally { busy = false }
                                }
                            }
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    TextField(state = code, label = "邮箱验证码", modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    TextField(state = username, label = "用户名（小写字母/数字/下划线）", modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    TextField(state = nickname, label = "昵称（可留空）", modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    TextField(state = password, label = "密码（6-64 位）", modifier = Modifier.fillMaxWidth())
                }
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (busy) return@Button
                        busy = true
                        scope.launch {
                            try {
                                val r = if (isLogin) {
                                    CloudApi.login(identifier.text.toString(), password.text.toString())
                                } else {
                                    CloudApi.register(
                                        email.text.toString(),
                                        password.text.toString(),
                                        code.text.toString(),
                                        username.text.toString(),
                                        nickname.text.toString().ifBlank { null }
                                    )
                                }
                                toast(if (isLogin) "登录成功" else "注册成功")
                                onLoggedIn(r)
                            } catch (e: Exception) {
                                toast(e.message ?: if (isLogin) "登录失败" else "注册失败")
                            } finally { busy = false }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(),
                    cornerRadius = 14.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (busy) "请稍候…" else if (isLogin) "登录" else "注册并登录",
                        fontSize = 15.sp
                    )
                }
            }
        }
        Spacer(Modifier.height(40.dp))
    }
}
