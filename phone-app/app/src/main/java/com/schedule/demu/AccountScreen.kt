package com.schedule.demu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 登录后的账户详情二级页（对齐 DemuConnect 的 AccountScreen 视觉）：
 * 头像 + 昵称 + @用户名 + 邮箱；会员状态（有效期/剩余天数）与「激活或续期」入口；退出登录。
 */
@Composable
fun AccountScreen(
    nickname: String,
    username: String,
    email: String,
    vip: Boolean,
    vipExpire: Long,
    onClose: () -> Unit,
    onActivate: () -> Unit,
    onLogout: () -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MiuixTheme.colorScheme.surface)
    ) {
        val scroll = MiuixScrollBehavior()
        TopAppBar(
            title = "Demu账户",
            largeTitle = "Demu账户",
            scrollBehavior = scroll,
            navigationIcon = { TextButton("返回", onClick = onClose) }
        )

        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp)
                .padding(bottom = 32.dp)
        ) {
            Spacer(Modifier.height(8.dp))
            SmallTitle("Demu账户")

            Card(Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Avatar(nickname.ifBlank { username }, size = 56)
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            nickname.ifBlank { username },
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            "@$username",
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                        )
                        if (email.isNotBlank()) {
                            Spacer(Modifier.height(2.dp))
                            Text(
                                email,
                                fontSize = 11.sp,
                                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            SmallTitle("会员")
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
                    Text(
                        if (vip && vipExpire > 0) "已开通 · 有效期至 ${formatDate(vipExpire)}"
                        else "未开通",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (vip) MiuixTheme.colorScheme.primary
                        else MiuixTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        if (vip && vipExpire > 0)
                            "剩余 ${daysLeftText(vipExpire)}；云端上传、换机恢复可用"
                        else "激活后可用云端课表备份与换机一键恢复",
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                    )
                    Spacer(Modifier.height(12.dp))
                    TextButton(
                        text = if (vip) "续期 / 输入激活码" else "输入激活码激活",
                        onClick = onActivate,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            Card(Modifier.fillMaxWidth()) {
                TextButton(
                    text = "退出登录",
                    onClick = onLogout,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                "退出只清除本机登录态，课表与设置保留；服务器 JWT 会在过期后自动失效。",
                fontSize = 11.sp,
                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                modifier = Modifier.padding(horizontal = 8.dp),
                textAlign = TextAlign.Start
            )
        }
    }
}

/** 圆形字母头像（昵称首字符），不拉网络图片 */
@Composable
fun Avatar(name: String, size: Int) {
    val ch = name.trim().take(1).ifBlank { "D" }.uppercase()
    Box(
        Modifier
            .size(size.dp)
            .background(MiuixTheme.colorScheme.primary.copy(alpha = 0.14f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            ch,
            fontSize = (size / 2.2f).sp,
            fontWeight = FontWeight.Bold,
            color = MiuixTheme.colorScheme.primary
        )
    }
}

/** 供设置页账户行使用：一行可点击头像信息 */
@Composable
fun AccountRow(
    nickname: String,
    username: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Avatar(nickname.ifBlank { username }, size = 44)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                nickname.ifBlank { username },
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.9f)
            )
            Spacer(Modifier.height(3.dp))
            Text(
                subtitle,
                fontSize = 12.sp,
                color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.55f)
            )
        }
        Text(
            "›",
            fontSize = 20.sp,
            color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.35f)
        )
    }
}

private fun daysLeftText(epochSec: Long): String {
    val diff = epochSec * 1000 - System.currentTimeMillis()
    if (diff <= 0) return "已到期"
    return "${(diff / (24 * 3600 * 1000L)).toInt()} 天"
}

