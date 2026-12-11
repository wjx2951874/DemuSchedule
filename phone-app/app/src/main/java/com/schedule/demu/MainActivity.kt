package com.schedule.demu

import android.content.Context
import android.os.Build
import android.provider.Settings
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigationevent.NavigationEventDispatcher
import androidx.navigationevent.NavigationEventDispatcherOwner
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.toMutableStateList
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.graphics.luminance
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.demu.glass.DemuGlassShape
import com.demu.glass.DemuGlassStyle
import com.demu.glass.demuGlass
import com.demu.glass.demuGlassLive
import com.haooz.softglass.backdrop.backdrops.layerBackdrop as softGlassLayerBackdrop
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.runtime.rememberCoroutineScope
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.ListPopupColumn
import top.yukonga.miuix.kmp.basic.NavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarItem
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.PopupPositionProvider
import top.yukonga.miuix.kmp.overlay.OverlayListPopup
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.TabRow
import top.yukonga.miuix.kmp.basic.TabRowDefaults
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import com.demu.glass.DemuGlassBackdrop
import com.demu.glass.demuGlassDialogSurface
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.blur.layerBackdrop
import com.haooz.softglass.backdrop.backdrops.rememberLayerBackdrop as softRememberLayerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.ChevronForward
import top.yukonga.miuix.kmp.icon.extended.GridView
import top.yukonga.miuix.kmp.icon.extended.Home
import top.yukonga.miuix.kmp.icon.extended.Months
import top.yukonga.miuix.kmp.icon.extended.More
import top.yukonga.miuix.kmp.icon.extended.Delete
import top.yukonga.miuix.kmp.icon.extended.Timer
import top.yukonga.miuix.kmp.icon.extended.ConvertFile
import top.yukonga.miuix.kmp.icon.extended.Import
import top.yukonga.miuix.kmp.icon.extended.SearchDevice
import top.yukonga.miuix.kmp.icon.extended.Settings
import top.yukonga.miuix.kmp.overlay.OverlayDialog
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.preference.OverlaySpinnerPreference
import top.yukonga.miuix.kmp.preference.SwitchPreference
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController
import java.io.File
import java.util.Calendar

class MainActivity : ComponentActivity() {

    private lateinit var sync: BandSync
    private lateinit var store: ScheduleStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        sync = BandSync(this)
        store = ScheduleStore(File(filesDir, "schedule.json"))
        // 键盘弹出时不 resize Activity 窗口：否则底层页面（账户卡/课表）会被整页顶上去，
        // 只剩弹窗自己用 imePadding 跟随键盘 —— 这是"页面跳上去"的真正根因。
        window.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING)
        setContent {
            MiuixTheme(controller = remember { ThemeController(ColorSchemeMode.System) }) {
                DemuApp(sync, store)
            }
        }
    }
}

private val dayNames = listOf("一", "二", "三", "四", "五", "六", "日")
private val weekTabs = listOf("每周", "单周", "双周")
private val timeRe = Regex("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")

/** 时段显示名：优先自定义名称（如"早读""午自习"），否则回退"第N节" */
private fun periodLabel(p: Period): String =
    if (p.name.isNotBlank()) p.name else "第${p.id}节"

/**
 * 统一弹窗容器（与共享账户页 DemuSheetDialog 同一套实现）：
 * 全屏 Dialog 窗口 + 单层 imePadding，输入框弹窗不会出现"先上后下"的跳动；
 * 尺寸按小米原生弹窗：左右外距 16dp、底部离屏幕/键盘 24dp、内距 24dp、圆角 32dp。
 */
@Composable
fun SheetOverlay(
    title: String,
    summary: String? = null,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.42f))
                .clickable(
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                ),
            contentAlignment = Alignment.BottomCenter
        ) {
            val isLightDialog = MiuixTheme.colorScheme.surface.luminance() > 0.5f
            // 外层只管定位和键盘避让，不画任何东西
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp)
            ) {
            // 玻璃挂在面板本身上：这一层的边界就是面板边界，截图不用再按外距反推偏移
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .demuGlassDialogSurface(
                        androidx.compose.foundation.shape.RoundedCornerShape(32.dp),
                        isLightDialog,
                    )
                    // 只吞掉点击，不做 clickable：clickable 会请求焦点，点空白处就把输入框的焦点抢走，
                    // 键盘当场收起、再点输入框又弹出来，看起来就是"闪一下输入法"
                    .pointerInput(Unit) { detectTapGestures { } }
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 打开时把初始焦点交给这个 1dp 空节点：
                // 否则系统会把焦点直接给弹窗里第一个输入框，键盘一打开就自己弹出来
                val initialFocus = remember { androidx.compose.ui.focus.FocusRequester() }
                LaunchedEffect(Unit) { runCatching { initialFocus.requestFocus() } }
                Box(
                    Modifier
                        .size(1.dp)
                        .focusRequester(initialFocus)
                        .focusable()
                )
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                if (summary != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = summary,
                        style = MiuixTheme.textStyles.body1,
                        color = top.yukonga.miuix.kmp.layout.DialogDefaults.summaryColor(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Spacer(Modifier.height(14.dp))
                content()
            }
            }
        }
    }
}

/** 下拉弹层的玻璃材质：透明容器 + 采样模糊 + 高光边（Miuix popupModifier 专用） */
@Composable
fun Modifier.glassDropdownPopup(): Modifier {
    val isLight = MiuixTheme.colorScheme.surface.luminance() > 0.5f
    val shape = remember { com.haooz.softglass.shape.ContinuousRoundedRectangle(25.dp) }
    return this
        .shadow(
            18.dp, shape, clip = false,
            ambientColor = Color.Black.copy(alpha = 0.10f),
            spotColor = Color.Black.copy(alpha = 0.16f),
        )
        .demuGlassLive(
            backdrop = DemuGlassBackdrop.current,
            shape = com.demu.glass.DemuGlassShape.Rounded(25.dp),
            blurRadius = 26.dp,
            tint = if (isLight) Color.White else Color.Black,
            tintAlpha = if (isLight) 0.10f else 0.16f,
        )
        .border(1.dp, Color.White.copy(alpha = if (isLight) 0.75f else 0.22f), shape)
        .background(
            Brush.verticalGradient(
                0f to Color.White.copy(alpha = if (isLight) 0.12f else 0.06f),
                0.45f to Color.Transparent,
            ),
            shape,
        )
}

/** 设置页分组标题（HyperFlow beta CommonUi 原样） */
@Composable
fun GroupTitle(text: String) {
    Text(
        text,
        style = MiuixTheme.textStyles.body2,
        color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.5f),
        modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
    )
}

/** 全局滚动 tick：液态玻璃 backdrop 依赖它重录内容（滚动页会平移 graphicsLayer 不触发重绘） */
object DemuScroll {
    var tick by mutableIntStateOf(0)
}

/** 页面标识常量：selectedTab 存页面 id，导航显示顺序按「小米穿戴同步」开关动态调整 */
private const val PAGE_COURSE = 0
private const val PAGE_DEVICE = 1
private const val PAGE_SETTINGS = 2
private const val PAGE_TODAY = 3

@Composable
fun DemuApp(sync: BandSync, store: ScheduleStore) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("demu_prefs", 0)
    var themeMode by remember { mutableStateOf(prefs.getString("theme_mode", "system") ?: "system") }
    val controller = remember(themeMode) { ThemeController(themeColorMode(themeMode)) }
    // HyperFlow beta 同款：系统栏图标颜色随主题实时联动（App 内切深浅色时状态栏/导航栏图标即时翻转）
    val systemDark = isSystemInDarkTheme()
    val dark = when (themeMode) {
        "light" -> false
        "dark" -> true
        else -> systemDark
    }
    val activity = context as ComponentActivity
    SideEffect {
        activity.enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(0x00000000, 0x00000000) { dark },
            navigationBarStyle = SystemBarStyle.auto(0x00000000, 0x00000000) { dark }
        )
    }
    // 弹窗兜底返回分发器（HyperFlow beta31 根治）：miuix 菜单/气泡（外观 OverlaySpinnerPreference 等）
    // 提层到独立 composition 后读不到 entry 内的 owner，NavigationBackHandler 直接抛
    // "No NavigationEventDispatcher was provided" 闪退。这里在最外层提供空 dispatcher 兜底，
    // 与 beta AppNavigation 完全一致。
    val fallbackDispatcher = remember { NavigationEventDispatcher() }
    val fallbackOwner = remember(fallbackDispatcher) {
        object : NavigationEventDispatcherOwner {
            override val navigationEventDispatcher = fallbackDispatcher
        }
    }
    MiuixTheme(controller = controller) {
        CompositionLocalProvider(LocalNavigationEventDispatcherOwner provides fallbackOwner) {
            DemuShell(sync, store, prefs, themeMode, onThemeChange = { mode ->
                themeMode = mode
                prefs.edit().putString("theme_mode", mode).apply()
            })
        }
    }
}

/** 主题模式字符串 → ColorSchemeMode */
private fun themeColorMode(mode: String): ColorSchemeMode = when (mode) {
    "dark" -> ColorSchemeMode.Dark
    "light" -> ColorSchemeMode.Light
    else -> ColorSchemeMode.System
}

@Composable
private fun DemuShell(
    sync: BandSync,
    store: ScheduleStore,
    prefs: android.content.SharedPreferences,
    themeMode: String,
    onThemeChange: (String) -> Unit
) {
    val context = LocalContext.current
    fun toast(msg: String) = Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    // 通知使用权（「读取、回复和控制通知」）是否已授予本应用
    fun nlsGranted(): Boolean = runCatching {
        (Settings.Secure.getString(context.contentResolver, "enabled_notification_listeners") ?: "")
            .split(':')
            .any { it.contains(context.packageName) }
    }.getOrDefault(false)

    // 是否已被系统允许「忽略电池优化」
    fun batteryUnrestricted(): Boolean = runCatching {
        (context.getSystemService(android.os.PowerManager::class.java))
            ?.isIgnoringBatteryOptimizations(context.packageName) ?: false
    }.getOrDefault(false)

    /** 直达本 App 的省电策略页面：HyperOS/MIUI 专页 → 系统忽略电池优化弹窗 → 应用详情兜底 */
    fun openBatterySettings() {
        val pkg = context.packageName
        // 1) HyperOS/MIUI 应用省电策略（直达本应用）
        val miuiIntents = listOf(
            Intent("miui.intent.action.APP_POWER_MANAGEMENT")
                .putExtra("extra_pkgname", pkg)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            Intent("miui.intent.action.APP_POWER_MANAGEMENT")
                .putExtra("package_name", pkg)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            Intent().setComponent(
                android.content.ComponentName(
                    "com.miui.powerkeeper",
                    "com.miui.powerkeeper.ui.HiddenAppsConfigActivity"
                )
            ).putExtra("package_name", pkg).putExtra("package_label", "Demu课程表")
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
        for (it in miuiIntents) {
            val ok = runCatching { context.startActivity(it); true }.getOrDefault(false)
            if (ok) return
        }
        // 2) 标准：请求忽略电池优化（系统弹窗，点允许即生效）
        if (!batteryUnrestricted()) {
            val req = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)
                .setData(android.net.Uri.parse("package:$pkg"))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            if (runCatching { context.startActivity(req); true }.getOrDefault(false)) return
        }
        // 3) 兜底：本应用详情页（可进电池/耗电管理）
        val detail = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
            .setData(android.net.Uri.parse("package:$pkg"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        runCatching { context.startActivity(detail) }
            .onFailure { toast("无法打开系统设置") }
    }
    fun browse(url: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }.onFailure {
            toast("无法打开链接：$url")
        }
    }

    var schedule by remember { mutableStateOf(store.load()) }
    var deviceName by remember { mutableStateOf<String?>(null) }
    var appInstalled by remember { mutableStateOf<Boolean?>(null) }
    var permOk by remember { mutableStateOf<Boolean?>(null) }
    var syncing by remember { mutableStateOf(false) }
    var autoSync by remember { mutableStateOf(true) }
    var remindEnabled by remember { mutableStateOf(schedule.remind.enabled) }
    var remindMinutes by remember { mutableStateOf(schedule.remind.minutes) }
    // 手机端课前提醒（Android 16+ 上岛）
    var phoneRemind by remember { mutableStateOf(prefs.getBoolean("phone_remind", false)) }
    var silentRemind by remember { mutableStateOf(prefs.getBoolean(ClassReminder.KEY_SILENT, false)) }
    val notifyPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) toast("未授予通知权限，手机提醒无法弹出")
    }
    // App 在前台时每分钟精确检查一次（后台由 AlarmManager 每 5 分钟兜底）
    LaunchedEffect(phoneRemind) {
        while (phoneRemind) {
            ClassReminder.check(context)
            delay(60_000L)
        }
    }
    // 启动时恢复调度（App 被杀重启后 AlarmManager 可能已丢失）
    LaunchedEffect(Unit) {
        if (prefs.getBoolean("phone_remind", false)) ClassReminder.schedule(context)
    }
    var statusText by remember { mutableStateOf("尚未连接手环") }
    var progressText by remember { mutableStateOf("") }
    var editCell by remember { mutableStateOf<Pair<Int, Int>?>(null) } // (dow, period)
    var showPeriods by remember { mutableStateOf(false) }
    var showClear by remember { mutableStateOf(false) }
    var showImportMenu by remember { mutableStateOf(false) }
    var showCourseMenu by remember { mutableStateOf(false) }
    var importFormat by remember { mutableStateOf("json") }
    // AB 周：weekMode 持久化到本地设置；semesterStart 跟随课表数据
    var weekMode by remember { mutableStateOf(prefs.getString("week_mode", "auto") ?: "auto") }
    var selectedTab by remember { mutableStateOf(PAGE_COURSE) }
    var navFloat by remember { mutableStateOf(prefs.getBoolean("nav_float", false)) }
    var glassEffect by remember { mutableStateOf(prefs.getBoolean("glass_effect", false)) }
    // 小米穿戴同步开关：关闭时导航只有「课程表/设置」；开启后在中间出现「设备」Tab
    var wearSync by remember { mutableStateOf(prefs.getBoolean("wear_sync", false)) }
    // ---------- 云端账号（Demu 账户 / DemuCloud） ----------
    var cloudToken by remember { mutableStateOf(prefs.getString("cloud_token", "") ?: "") }
    var cloudEmail by remember { mutableStateOf(prefs.getString("cloud_email", "") ?: "") }
    var cloudIsAdmin by remember { mutableStateOf(prefs.getBoolean("cloud_is_admin", false)) }
    var cloudUsername by remember { mutableStateOf(prefs.getString("cloud_username", "") ?: "") }
    var cloudNickname by remember { mutableStateOf(prefs.getString("cloud_nickname", "") ?: "") }
    var cloudAvatar by remember { mutableStateOf(prefs.getString("cloud_avatar", "") ?: "") }
    var cloudCreatedAt by remember { mutableStateOf(prefs.getString("cloud_created_at", "") ?: "") }
    var cloudVip by remember { mutableStateOf(prefs.getBoolean("cloud_vip", false)) }
    var cloudVipExpire by remember { mutableStateOf(prefs.getLong("cloud_vip_expire", 0L)) }
    var showLogin by remember { mutableStateOf(false) }
    var showActivate by remember { mutableStateOf(false) }
    var showLogoutConfirm by remember { mutableStateOf(false) }
    var showAccount by remember { mutableStateOf(false) }
    var showAdmin by remember { mutableStateOf(false) }
    var tokenInvalid by remember { mutableStateOf(false) }
    var showScheduleSettings by remember { mutableStateOf(false) }
    var showStagePicker by remember { mutableStateOf(false) }
    var showTune by remember { mutableStateOf(false) }
    var tuneStage by remember { mutableStateOf("senior") }
    var tuneMinutes by remember { mutableStateOf(45) }
    var tuneMorning by remember { mutableStateOf(1) }
    var tuneClass by remember { mutableStateOf(8) }
    var tuneNoon by remember { mutableStateOf(0) }
    var tuneEvening by remember { mutableStateOf(3) }
    var todayOffset by remember { mutableStateOf(0) }
    var hideWeekend by remember { mutableStateOf(prefs.getBoolean("hide_weekend", false)) }
    var showOtherWeek by remember { mutableStateOf(prefs.getBoolean("show_other_week", true)) }
    var viewWeek by remember {
        mutableStateOf(schedule.semesterStart?.let { runCatching { AbWeek.currentWeek(it) }.getOrNull() })
    }
    val cloudScope = rememberCoroutineScope()

    // 首次启动（或还没选过学段）弹一次学段向导：学段决定了默认节次与作息形态
    LaunchedEffect(Unit) {
        if (schedule.stage.isBlank() && !prefs.getBoolean("stage_onboarded", false)) showStagePicker = true
    }

    // 启动时刷新账户资料：头像/昵称/注册时间从 /api/auth/me 拉一次（本地只做缓存）
    LaunchedEffect(Unit) {
        if (cloudToken.isBlank()) return@LaunchedEffect
        runCatching { CloudApi.me(cloudToken) }.onFailure { e ->
            // 云端说 token 已失效：本地仍留着 token 会出现「界面显示已登录、同步却提示未登录」的撕裂
            if (e is CloudAuthExpired) tokenInvalid = true
        }.onSuccess { me ->
            cloudAvatar = me.avatar
            cloudCreatedAt = me.createdAt
            cloudIsAdmin = me.isAdmin
            if (me.nickname.isNotBlank()) cloudNickname = me.nickname
            prefs.edit()
                .putString("cloud_avatar", me.avatar)
                .putString("cloud_created_at", me.createdAt)
                .putString("cloud_nickname", cloudNickname)
                .putBoolean("cloud_is_admin", me.isAdmin)
                .apply()
        }
        // 会员状态也要每次启动跟云端对一次：以前只在登录那一刻拉，激活后重启/换设备就显示"未开通"
        runCatching { CloudApi.bizMe(cloudToken) }.onSuccess { (user, vip) ->
            val expire = user.optLong("planExpire", 0L)
            cloudVip = vip
            if (expire > 0L) cloudVipExpire = expire
            prefs.edit().putBoolean("cloud_vip", vip).putLong("cloud_vip_expire", cloudVipExpire).apply()
        }
    }

    // 打开账户页时再对一次会员状态（云端为准），避免本地缓存 outdated
    LaunchedEffect(showAccount) {
        if (!showAccount || cloudToken.isBlank()) return@LaunchedEffect
        runCatching { CloudApi.bizMe(cloudToken) }.onSuccess { (user, vip) ->
            val expire = user.optLong("planExpire", 0L)
            cloudVip = vip
            if (expire > 0L) cloudVipExpire = expire
            prefs.edit().putBoolean("cloud_vip", vip).putLong("cloud_vip_expire", cloudVipExpire).apply()
        }
    }

    fun saveCloud(token: String, email: String, username: String, nickname: String) {
        cloudToken = token; cloudEmail = email; cloudUsername = username; cloudNickname = nickname
        prefs.edit().putString("cloud_token", token).putString("cloud_email", email)
            .putString("cloud_username", username).putString("cloud_nickname", nickname).apply()
        // 登录后拉一次账户态（头像 / 注册时间）与业务态（VIP）
        cloudScope.launch {
            try {
                val me = CloudApi.me(token)
                cloudAvatar = me.avatar
                cloudCreatedAt = me.createdAt
                if (cloudNickname.isBlank() && me.nickname.isNotBlank()) cloudNickname = me.nickname
                prefs.edit()
                    .putString("cloud_avatar", me.avatar)
                    .putString("cloud_created_at", me.createdAt)
                    .putString("cloud_nickname", cloudNickname)
                    .apply()
            } catch (_: Exception) {}
            try {
                val (_, vip) = CloudApi.bizMe(token)
                cloudVip = vip
                prefs.edit().putBoolean("cloud_vip", vip).apply()
            } catch (_: Exception) {}
        }
    }

    fun clearCloud(silent: Boolean = false) {
        cloudToken = ""; cloudEmail = ""; cloudUsername = ""; cloudNickname = ""
        cloudAvatar = ""; cloudCreatedAt = ""; cloudIsAdmin = false
        cloudVip = false; cloudVipExpire = 0L
        prefs.edit().remove("cloud_token").remove("cloud_email").remove("cloud_username")
            .remove("cloud_nickname").remove("cloud_avatar").remove("cloud_created_at")
            .remove("cloud_vip").remove("cloud_vip_expire")
            .putBoolean("cloud_is_admin", false).apply()
        if (!silent) toast("已退出登录")
    }

    /** 凭证失效：本地立即退出登录态，关掉所有依赖账户的页面，直接回登录页 */
    LaunchedEffect(tokenInvalid) {
        if (tokenInvalid) {
            tokenInvalid = false
            clearCloud(silent = true)
            toast("登录已过期，请重新登录")
        }
    }

    fun sessionExpired() {
        clearCloud(silent = true)
        showAdmin = false
        showAccount = false
        showActivate = false
        toast("登录已过期，请重新登录")
        showLogin = true
    }
    val semesterStartState = remember(schedule.semesterStart) { TextFieldState(schedule.semesterStart ?: "") }

    /** 真正执行同步（供手动按钮和自动同步共用，避免重入） */
    fun startSync(node: com.xiaomi.xms.wearable.node.Node, s: Schedule) {
        if (syncing) return
        syncing = true
        progressText = "准备同步…"
        statusText = "正在同步…"
        sync.sendSchedule(
            node,
            s.toJson().toString(),
            onProgress = { sent, total -> progressText = "同步中 $sent/$total" },
            onResult = { ok, msg ->
                syncing = false
                progressText = ""
                statusText = if (ok) "同步成功：$msg" else "同步失败：$msg"
            }
        )
    }

    /** 保存课程表；开启自动同步且已连接时，保存后自动推送。保存时统一重算教学周与周型 */
    fun save(s: Schedule, autoPush: Boolean = true) {
        val semesterStart = s.semesterStart?.ifBlank { null }
        val final = s.copy(
            semesterStart = semesterStart,
            curWeek = semesterStart?.let { AbWeek.currentWeek(it) },
            curWeekType = AbWeek.resolveWeekType(weekMode, semesterStart),
            remind = RemindConfig(remindEnabled, remindMinutes)
        )
        schedule = final
        store.save(final)
        if (autoPush && autoSync && !syncing) {
            val node = sync.currentNode
            if (node != null && appInstalled != false && permOk != false) {
                statusText = "已保存，自动同步…"
                startSync(node, final)
            }
        }
    }

    // 手环 → 手机：常驻接收手环端上传的课表，重组后应用（保存 + 刷新 UI）
    // 注意：必须在 save() 定义之后，Kotlin 局部函数不可前向引用
    LaunchedEffect(Unit) {
        // 首次进入自动发现手环（默认停在课程表页，用户无需先进设备页）
        sync.refreshNode { }
        // 手环端打开课程表后会发 req_data，这里立刻整包回推（不依赖用户手动点同步）
        sync.onRequestData = { n ->
            statusText = "手环请求课表，正在下发…"
            startSync(n, schedule)
        }
        sync.setUploadCallback { obj ->
            runCatching {
                if (obj.optString("t") != "schedule") return@setUploadCallback
                val data = obj.optJSONObject("data")
                if (data == null) {
                    statusText = "手环返回空数据，已取消覆盖，本机课表未改动"
                    toast("手环无有效数据，未覆盖本机课表")
                    return@setUploadCallback
                }
                val s = Schedule.fromJson(data.toString())
                if (s == null) {
                    statusText = "手环课表数据无法解析，已取消覆盖"
                    toast("手环数据异常，未覆盖本机课表")
                    return@setUploadCallback
                }
                // 关键校验：手环端没有任何课程/时段时，绝不覆盖手机已有课表
                if (s.courses.isEmpty()) {
                    statusText = "手环课表为空（0 门课），已取消覆盖，本机数据保持不变"
                    toast("手环没有课表，本机课表已保留")
                    return@setUploadCallback
                }
                if (s.periods.isEmpty()) {
                    statusText = "手环课表缺少节次时段，已取消覆盖，本机数据保持不变"
                    toast("手环数据不完整，未覆盖本机课表")
                    return@setUploadCallback
                }
                save(s, autoPush = false)
                statusText = "已接收手环端课表（${s.courses.size} 门课）"
                toast("已从手环同步课表")
            }.onFailure { e ->
                Log.w("DemuBandSync", "apply band upload fail", e)
                statusText = "接收手环课表失败，本机数据保持不变"
            }
        }
    }

    /** 按天录入：行内输入课程名时实时更新内存并写盘（不逐键触发互联同步，避免抖动） */
    fun setCourseName(dow: Int, period: Int, raw: String) {
        val name = raw.trim()
        val courses = schedule.courses.toMutableList()
        val idx = courses.indexOfFirst { it.dow == dow && it.period == period }
        if (name.isEmpty()) {
            if (idx >= 0) {
                courses.removeAt(idx)
                save(schedule.copy(courses = courses), autoPush = false)
            }
        } else {
            if (idx >= 0) {
                courses[idx] = courses[idx].copy(name = name)
            } else {
                courses.add(Course(dow, period, name, "", 0, null, ""))
            }
            save(schedule.copy(courses = courses), autoPush = false)
        }
    }

    /** 导入解析结果写入课表（替换现有课程，保留/采纳学期起始日） */
    fun applyImport(r: ImportResult, label: String) {
        if (r.courses.isEmpty()) {
            statusText = r.message
            toast(r.message)
            return
        }
        val newSemesterStart = schedule.semesterStart ?: r.suggestedSemesterStart
        save(
            Schedule(
                periods = r.periods.ifEmpty { schedule.periods }.toMutableList(),
                courses = r.courses.toMutableList(),
                semesterStart = newSemesterStart
            )
        )
        statusText = "${r.message}，已自动同步"
        if (schedule.semesterStart == null && r.suggestedSemesterStart != null) {
            toast("已按课表推断学期起始日 $newSemesterStart，可在单双周设置中修改")
        }
    }

    fun refreshDevice() {
        statusText = "正在刷新设备…"
        sync.refreshNode { node ->
            if (node == null) {
                deviceName = null
                appInstalled = null
                permOk = null
                statusText = "未检测到手环，请先在小米运动健康中配对"
            } else {
                deviceName = node.name
                statusText = "已连接：${node.name}"
                sync.isAppInstalled(node) { ok ->
                    appInstalled = ok
                    if (!ok) statusText = "手环端未安装 Demu课程表（rpk）"
                }
                sync.checkPermission(node) { dm, nt ->
                    permOk = dm && nt
                    if (permOk == false) statusText = "需要申请设备管理权限"
                    else statusText = "已连接：${node.name}，权限正常"
                }
            }
        }
    }

    fun ping() {
        val node = sync.currentNode ?: run { refreshDevice(); return }
        sync.sendPing(node) { ok, msg -> statusText = msg }
    }

    fun push() {
        val node = sync.currentNode ?: run { refreshDevice(); return }
        if (appInstalled == false) { statusText = "手环端未安装 Demu课程表（rpk）"; return }
        if (permOk == false) { statusText = "请先申请权限"; return }
        startSync(node, schedule)
    }

    /** 请求手环端把本地课表上传回手机（手环 index 页收到 req_up 后分片发送） */
    fun pull() {
        val node = sync.currentNode ?: run { refreshDevice(); return }
        statusText = "正在请求手环上传课表…"
        sync.sendRequestUpload(node) { ok, msg ->
            statusText = msg
            toast(msg)
        }
    }

    fun exportJson(s: Schedule) {
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Demu课程表 数据")
            putExtra(Intent.EXTRA_TEXT, s.toJson().toString(2))
        }
        context.startActivity(Intent.createChooser(send, "导出课程表 JSON"))
    }

    fun exportIcs(s: Schedule) {
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/calendar"
            putExtra(Intent.EXTRA_SUBJECT, "Demu课程表 ICS")
            putExtra(Intent.EXTRA_TEXT, toIcs(s))
        }
        context.startActivity(Intent.createChooser(send, "导出课程表 ICS"))
    }

    // 头像：系统相册选图 → 压缩成 data URL（worker 上限 200KB）→ 上传
    val avatarLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        cloudScope.launch {
            try {
                val dataUrl = withContext(Dispatchers.IO) { uriToAvatarDataUrl(context, uri) }
                if (dataUrl == null) {
                    toast("读取图片失败")
                    return@launch
                }
                if (dataUrl.length > 200 * 1024) {
                    toast("图片太大，请换一张（上限 200KB）")
                    return@launch
                }
                val me = CloudApi.updateProfile(cloudToken, avatar = dataUrl)
                cloudAvatar = me.avatar.ifBlank { dataUrl }
                prefs.edit().putString("cloud_avatar", cloudAvatar).apply()
                toast("头像已同步到 Demu 账户")
            } catch (e: Exception) {
                toast("头像上传失败：${e.message ?: "网络异常"}")
            }
        }
    }

    var showAiImport by remember { mutableStateOf(false) }
    var aiText by remember { mutableStateOf("") }
    var aiPreview by remember { mutableStateOf<ImportResult?>(null) }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val uri: Uri? = result.data?.data
        if (uri != null) {
            val text = try {
                context.contentResolver.openInputStream(uri)
                    ?.bufferedReader()?.use { it.readText() }
            } catch (e: Exception) {
                null
            }
            if (text != null) {
                when (importFormat) {
                    "wakeup" -> applyImport(WakeupImporter.parse(text), "WakeUp")
                    "cses" -> applyImport(CsesImporter.parse(text), "CSES")
                    "ics" -> applyImport(IcsImporter.parse(text, schedule.semesterStart), "ICS")
                    "ai" -> {
                        aiText = text
                        aiPreview = AiImporter.parse(text)
                        showAiImport = true
                    }
                    else -> {
                        val s = Schedule.fromJson(text)
                        if (s != null) {
                            save(s.copy(periods = if (s.periods.isEmpty()) Schedule.defaultPeriods() else s.periods))
                            statusText = "JSON 导入成功，已自动同步"
                        } else {
                            statusText = "导入失败：JSON 格式不正确"
                        }
                    }
                }
            } else {
                statusText = "导入失败：无法读取文件"
            }
        }
    }

    // ================= 设备 Tab =================
    @Composable
    fun DeviceTab(innerPadding: PaddingValues) {
        val scrollState = rememberScrollState()
        LaunchedEffect(scrollState) {
            snapshotFlow { scrollState.value }.collect { DemuScroll.tick++ }
        }
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            // ---------- 设备卡片 ----------
            Card(cornerRadius = 28.dp, insideMargin = PaddingValues(20.dp)) {
                Text(
                    "已连接设备",
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant
                )
                Text(
                    deviceName ?: "未连接",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    statusText,
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    TextButton("刷新设备", onClick = { refreshDevice() }, modifier = Modifier.weight(1f))
                    TextButton("测试连接", onClick = { ping() }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton("连接诊断", onClick = {
                        statusText = "诊断中…"
                        sync.diagnose { statusText = it }
                    }, modifier = Modifier.weight(1f))
                    Spacer(Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    TextButton("申请权限", onClick = {
                        val node = sync.currentNode ?: run { refreshDevice(); return@TextButton }
                        sync.checkPermission(node) { dm, _ ->
                            if (dm) {
                                statusText = "互联权限已就绪"
                            } else {
                                sync.requestPermission(node) { ok ->
                                    statusText = if (ok) "权限已申请，请在小米运动健康里确认"
                                    else "权限申请失败：请到小米运动健康 → 设备 → 应用管理 手动允许"
                                }
                            }
                        }
                    }, modifier = Modifier.weight(1f))
                    TextButton("打开手环应用", onClick = {
                        val node = sync.currentNode ?: run { refreshDevice(); return@TextButton }
                        sync.launchApp(node)
                        statusText = "已请求打开手环端课程表"
                    }, modifier = Modifier.weight(1f))
                }
            }

            Spacer(Modifier.height(16.dp))

            // ---------- 自动同步 + 同步到手环 ----------
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "自动同步",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    if (autoSync) "：编辑后自动推送到手环" else "：已关闭，需手动同步",
                    fontSize = 12.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant
                )
                Spacer(Modifier.weight(1f))
                TextButton(
                    if (autoSync) "关闭" else "开启",
                    onClick = { autoSync = !autoSync }
                )
            }
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = { push() },
                enabled = !syncing,
                colors = ButtonDefaults.buttonColorsPrimary(),
                cornerRadius = 18.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    if (syncing) "同步中…" else "同步到手环",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            if (progressText.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                Text(
                    progressText,
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onBackgroundVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(12.dp))
            // ---------- 手环 → 手机 ----------
            Button(
                onClick = { pull() },
                enabled = !syncing,
                colors = ButtonDefaults.buttonColors(),
                cornerRadius = 18.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(
                    "请求手环上传课表（手环 → 手机）",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                "手环端编辑课程后，可点击手环设置里的「同步到手机」推送给本机。",
                fontSize = 11.sp,
                color = MiuixTheme.colorScheme.onBackgroundVariant,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(if (navFloat) 96.dp else 28.dp))
        }
    }

    // ================= 课程表 Tab =================
    @Composable
    fun TodayTab(innerPadding: PaddingValues) {
        val scrollState = rememberScrollState()
        LaunchedEffect(scrollState) {
            snapshotFlow { scrollState.value }.collect { DemuScroll.tick++ }
        }
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            TodayTabContent(
                schedule = schedule,
                weekMode = weekMode,
                dayOffset = todayOffset,
                onDayChange = { todayOffset = it },
                onEditCourse = { d, p -> editCell = Pair(d, p) },
                onOpenSettings = { showScheduleSettings = true },
            )
            Spacer(Modifier.height(if (navFloat) 96.dp else 28.dp))
        }
    }

    @Composable
    fun ScheduleTab(innerPadding: PaddingValues) {
        val scrollState = rememberScrollState()
        LaunchedEffect(scrollState) {
            snapshotFlow { scrollState.value }.collect { DemuScroll.tick++ }
        }
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            // ---------- 课表（周视图网格，参照主流开源课表） ----------
            ScheduleGridCard(
                schedule = schedule,
                viewWeek = viewWeek,
                hideWeekend = hideWeekend,
                showOtherWeek = showOtherWeek,
                onWeekPrev = {
                    val base = viewWeek ?: schedule.curWeek
                    if (base == null) toast("先设置学期起始日") else if (base <= 1) toast("已经是第一周") else viewWeek = base - 1
                },
                onWeekNext = {
                    val base = viewWeek ?: schedule.curWeek
                    if (base == null) toast("先设置学期起始日") else viewWeek = base + 1
                },
                onSettings = { showScheduleSettings = true },
                onEditCell = { d, p -> editCell = Pair(d, p) }
            )
            // 导入/导出/节次/清空都收进右上角「⋮」菜单，不再在这里堆一排大灰块
            Spacer(Modifier.height(if (navFloat) 96.dp else 28.dp))
        }
    }

    // ================= 设置 Tab =================
    @Composable
    fun SettingsTab(innerPadding: PaddingValues) {
        val scrollState = rememberScrollState()
        LaunchedEffect(scrollState) {
            snapshotFlow { scrollState.value }.collect { DemuScroll.tick++ }
        }
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = 12.dp)
        ) {
            // ---------- 账号（Demu 账户 · 云端会员） ----------
            GroupTitle("Demu账户")
            Card(Modifier.fillMaxWidth()) {
                Column {
                    if (cloudToken.isEmpty()) {
                        ArrowPreference(
                            title = "登录 / 注册 Demu 账户",
                            summary = "邮箱验证码注册，云端同步与会员功能",
                            onClick = { showLogin = true }
                        )
                    } else {
                        // 登录后：头像 + 昵称 + 会员状态，整行可点进账户二级页
                        com.demu.account.ui.DemuAccountEntry(
                            profile = com.demu.account.ui.DemuProfile(
                                username = cloudUsername,
                                nickname = cloudNickname,
                                email = cloudEmail,
                                avatarUrl = cloudAvatar,
                                vip = cloudVip,
                                vipExpire = cloudVipExpire
                            ),
                            subtitle = if (cloudVip)
                                if (cloudVipExpire > 0) "会员有效期至 ${formatDate(cloudVipExpire)} · $cloudEmail"
                                else "会员已开通 · $cloudEmail"
                            else "未开通会员 · $cloudEmail",
                            onClick = { showAccount = true }
                        )
                        // 管理后台：账户卡内第二行（细分隔线分隔），仅管理员可见
                        if (cloudToken.isNotEmpty() && cloudIsAdmin) {
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                                    .height(0.6.dp)
                                    .background(MiuixTheme.colorScheme.onSurface.copy(alpha = 0.12f))
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showAdmin = true }
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text("管理后台", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        "兑换码 · 概览 · 作废",
                                        fontSize = 12.sp,
                                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                                    )
                                }
                                Icon(
                                    imageVector = MiuixIcons.Regular.ChevronForward,
                                    contentDescription = null,
                                    tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.35f),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // ---------- 课表：学段决定默认节次与作息形态（随账户云端同步） ----------
            GroupTitle("课表")
            Card(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showStagePicker = true }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("学段与作息", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = if (schedule.stage.isBlank())
                                "未设置 · 小学 / 初中 / 高中 / 大学"
                            else "${stageTitle(schedule.stage)} · 每节 ${prefs.getInt("stage_minutes", 45)} 分钟 · ${schedule.periods.size} 个时段",
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                        )
                    }
                    Icon(
                        imageVector = MiuixIcons.Regular.ChevronForward,
                        contentDescription = null,
                        tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.35f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // ---------- 云端同步（课表备份 / 恢复，仅登录后出现） ----------
            if (cloudToken.isNotEmpty()) {
            GroupTitle("云端同步")
            Card(Modifier.fillMaxWidth()) {
                Column {
                        ArrowPreference(
                            title = "上传课表到云端",
                            summary = "把当前课表备份到 handemu.com",
                            onClick = {
                                cloudScope.launch {
                                    try {
                                        CloudApi.schedulePut(cloudToken, schedule.toJson().toString())
                                        toast("已上传课表到云端")
                                    } catch (e: CloudAuthExpired) {
                                        sessionExpired()
                                    } catch (e: Exception) {
                                        toast(e.message ?: "上传失败")
                                    }
                                }
                            }
                        )
                        ArrowPreference(
                            title = "从云端恢复课表",
                            summary = "用云端备份覆盖本机课表",
                            onClick = {
                                cloudScope.launch {
                                    try {
                                        val s = CloudApi.scheduleGet(cloudToken)
                                        if (s == null) {
                                            toast("云端暂无课表，先上传一次")
                                        } else {
                                            val restored = Schedule.fromJson(s)
                                            if (restored != null) {
                                                save(restored, autoPush = false)
                                                toast("已从云端恢复课表")
                                            } else toast("云端数据格式错误")
                                        }
                                    } catch (e: CloudAuthExpired) {
                                        sessionExpired()
                                    } catch (e: Exception) {
                                        toast(e.message ?: "下载失败")
                                    }
                                }
                            }
                        )

                        ArrowPreference(
                            title = "云端连接自检",
                            summary = "依次访问账户 / 会员 / 课表接口，显示真实返回",
                            onClick = {
                                cloudScope.launch {
                                    val sb = StringBuilder()
                                    try {
                                        val me = CloudApi.me(cloudToken)
                                        sb.append("账户 OK(#").append(me.id).append(") ")
                                    } catch (e: Exception) {
                                        sb.append("账户 ").append(e.message ?: "失败").append(" ")
                                    }
                                    try {
                                        CloudApi.bizMe(cloudToken)
                                        sb.append("会员 OK ")
                                    } catch (e: Exception) {
                                        sb.append("会员 ").append(e.message ?: "失败").append(" ")
                                    }
                                    try {
                                        CloudApi.scheduleGet(cloudToken)
                                        sb.append("课表 OK")
                                    } catch (e: CloudAuthExpired) {
                                        sb.append("课表 凭证失效")
                                    } catch (e: Exception) {
                                        sb.append("课表 ").append(e.message ?: "失败")
                                    }
                                    toast(sb.toString())
                                }
                            }
                        )
                }
            }
            }

            // ---------- 主题（逐字对齐 HyperFlow 1.1.0 正式版 SettingsScreen） ----------
            GroupTitle("主题")
            Card(Modifier.fillMaxWidth()) {
                Column {
                    // 界面外观：跟随系统 / 浅色 / 深色（OverlaySpinnerPreference 勾选式）
                    val themeOptions = listOf("跟随系统", "浅色", "深色")
                    val themeValues = listOf("system", "light", "dark")
                    val themeIndex = themeValues.indexOf(themeMode).coerceAtLeast(0)
                    GlassSpinnerPreference(
                        title = "界面外观",
                        summary = "可单独设置App的界面外观",
                        options = themeOptions,
                        selectedIndex = themeIndex,
                        onSelectedIndexChange = { i -> onThemeChange(themeValues[i]) },
                    )
                    // 底栏形态：默认 / 悬浮 / 液态玻璃（1.1.0 起由两个开关合并为三选一）
                    val barOptions = listOf("默认", "悬浮", "液态玻璃")
                    val barValues = listOf("standard", "floating", "liquid")
                    val barIndex = when {
                        !navFloat -> 0
                        !glassEffect -> 1
                        else -> 2
                    }
                    GlassSpinnerPreference(
                        title = "底栏形态",
                        summary = "悬浮导航栏为胶囊样式，液态玻璃带模糊背景",
                        options = barOptions,
                        selectedIndex = barIndex,
                        onSelectedIndexChange = { i ->
                            navFloat = i >= 1
                            glassEffect = i == 2
                            prefs.edit()
                                .putBoolean("nav_float", navFloat)
                                .putBoolean("glass_effect", glassEffect)
                                .apply()
                        },
                    )
                }
            }

            // ---------- 手环同步（设备 Tab 开关：开启后导航中间出现「设备」） ----------
            GroupTitle("手环同步")
            Card(Modifier.fillMaxWidth()) {
                Column {
                    SwitchPreference(
                        title = "小米穿戴同步",
                        summary = if (wearSync) "已开启：导航栏显示「设备」，可双向同步课表"
                        else "已关闭：导航栏隐藏「设备」",
                        checked = wearSync,
                        onCheckedChange = { on ->
                            wearSync = on
                            prefs.edit().putBoolean("wear_sync", on).apply()
                            // 关闭开关且当前在设备页时，回到课程表页避免空白
                            if (!on && selectedTab == PAGE_DEVICE) selectedTab = PAGE_COURSE
                            if (on) {
                                refreshDevice()
                            }
                        }
                    )
                    if (wearSync) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "手机 → 手环：设备页同步按钮推送；手环 → 手机：手环端「同步到手机」或设备页请求上传。云端同步排期在后。",
                                fontSize = 11.sp,
                                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // ---------- 课前提醒 ----------
            GroupTitle("课前提醒")
            Card(Modifier.fillMaxWidth()) {
                Column {
                    SwitchPreference(
                        title = "课前提醒",
                        summary = if (remindEnabled) "已开启：上课前手环震动" else "已关闭：手环不震动",
                        checked = remindEnabled,
                        onCheckedChange = { on ->
                            remindEnabled = on
                            save(schedule)
                        }
                    )
                    SwitchPreference(
                        title = "手机提醒（上岛）",
                        summary = if (phoneRemind)
                            "Android 16+ 自动上岛（超级岛/灵动岛），低版本为普通通知"
                        else "已关闭：手机不弹课前提醒",
                        checked = phoneRemind,
                        onCheckedChange = { on ->
                            phoneRemind = on
                            prefs.edit().putBoolean("phone_remind", on).apply()
                            if (on) {
                                if (Build.VERSION.SDK_INT >= 33 &&
                                    context.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                                    != android.content.pm.PackageManager.PERMISSION_GRANTED
                                ) {
                                    notifyPermLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                                }
                                ClassReminder.schedule(context)
                                toast("手机课前提醒已开启")
                            } else {
                                ClassReminder.cancel(context)
                            }
                        }
                    )
                    if (phoneRemind) {
                        SwitchPreference(
                            title = "仅同步手环（不上岛）",
                            summary = if (silentRemind)
                                "已开启：只发静默通知，手环震动，手机不弹出不上岛"
                            else "已关闭：手机端上岛提醒 + 手环同步",
                            checked = silentRemind,
                            onCheckedChange = { on ->
                                silentRemind = on
                                prefs.edit().putBoolean(ClassReminder.KEY_SILENT, on).apply()
                                toast(if (on) "已切换为静默手环提醒" else "已切换为超级岛提醒")
                            }
                        )
                        ArrowPreference(
                            title = "立即提醒",
                            summary = if (silentRemind)
                                "发一条静默提醒：手环会震动，手机不弹出"
                            else "马上弹一条提醒，倒计时按上面的「提前提醒」分钟数，验证上岛效果",
                            onClick = {
                                if (Build.VERSION.SDK_INT >= 33 &&
                                    context.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                                    != android.content.pm.PackageManager.PERMISSION_GRANTED
                                ) {
                                    // 没授权就先申请，授权后再点；别在没有权限时假装已经发出去
                                    notifyPermLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                                    toast("请先授予通知权限，授权后再点「立即提醒」")
                                } else {
                                    ClassReminder.notifyTest(context, schedule, remindMinutes)
                                    toast("已发送测试提醒（按当前提前 ${remindMinutes.coerceAtLeast(1)} 分钟倒计时）")
                                }
                            }
                        )
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                        ) {
                            Text(
                                ClassReminder.diagnose(context),
                                fontSize = 10.sp,
                                color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                            )
                        }
                        ArrowPreference(
                            title = "本应用通知设置",
                            summary = "检查「提升通知/实况通知」开关（上岛的关键）",
                            onClick = {
                                runCatching {
                                    context.startActivity(
                                        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                                            .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    )
                                }.onFailure { toast("无法打开系统设置") }
                            }
                        )
                        ArrowPreference(
                            title = "通知使用权（可选）",
                            summary = if (nlsGranted()) "已授权（上岛提醒本身不依赖它）"
                            else "未授权（上岛提醒本身不依赖它）",
                            onClick = {
                                runCatching {
                                    context.startActivity(
                                        Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)
                                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    )
                                }.onFailure { toast("无法打开系统设置") }
                            }
                        )
                        ArrowPreference(
                            title = "省电策略 / 电池优化",
                            summary = if (batteryUnrestricted()) "已设为不限制，后台提醒正常"
                            else "可能被限制，点此直达本应用设为「无限制」",
                            onClick = { openBatterySettings() }
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "提前提醒",
                            fontSize = 13.sp,
                            color = MiuixTheme.colorScheme.onBackgroundVariant,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                        Spacer(Modifier.weight(1f))
                        TextButton(
                            "－",
                            onClick = {
                                if (remindMinutes > 0) {
                                    remindMinutes--
                                    save(schedule)
                                }
                            }
                        )
                        Text(
                            "$remindMinutes 分钟",
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                        TextButton(
                            "＋",
                            onClick = {
                                if (remindMinutes < 60) {
                                    remindMinutes++
                                    save(schedule)
                                }
                            }
                        )
                    }
                    Text(
                        "离线提醒：手环端常驻后台，到点自动震动（息屏也可）。关闭提醒时手环零后台耗电（首页铃铛可一键开关）。",
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.onBackgroundVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
            }

            // ---------- 关于（HyperFlow beta SettingsScreen 原样结构）----------
            GroupTitle("关于")
            Card(Modifier.fillMaxWidth()) {
                Column {
                    // 版本行：自绘 Row（标题 Medium + 副文本 + 右箭头），beta 同款
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                "版本",
                                style = MiuixTheme.textStyles.body1,
                                fontWeight = FontWeight.Medium,
                                color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.9f)
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "已是最新版本 · v1.0.0",
                                style = MiuixTheme.textStyles.body2,
                                fontWeight = FontWeight.Light,
                                color = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.55f)
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MiuixTheme.colorScheme.onBackground.copy(alpha = 0.45f)
                        )
                    }
                    ArrowPreference(
                        title = "作者",
                        summary = "GitHub @wjx2951874",
                        onClick = { browse("https://github.com/wjx2951874") }
                    )
                    ArrowPreference(
                        title = "查看源代码",
                        summary = "在 GitHub 上查看源代码",
                        onClick = { browse("https://github.com/wjx2951874/DemuSchedule") }
                    )
                    ArrowPreference(
                        title = "开放源代码许可",
                        summary = "查看本应用所使用的第三方开源库及其许可证信息",
                        onClick = { toast("开源许可详情见 GitHub 仓库 LICENSE") }
                    )
                }
            }
            Spacer(Modifier.height(if (navFloat) 96.dp else 28.dp))
        }
    }

    // 页面标识（selectedTab 存页面 id，导航显示顺序按 wearSync 动态调整）
    val pageOrder = if (wearSync) listOf(PAGE_TODAY, PAGE_COURSE, PAGE_DEVICE, PAGE_SETTINGS)
    else listOf(PAGE_TODAY, PAGE_COURSE, PAGE_SETTINGS)
    val tabTitles = pageOrder.map {
        when (it) {
            PAGE_TODAY -> "日程"
            PAGE_COURSE -> "课程表"
            PAGE_DEVICE -> "设备"
            else -> "设置"
        }
    }
    val tabIcons = pageOrder.map {
        when (it) {
            PAGE_TODAY -> MiuixIcons.Regular.Home
            PAGE_COURSE -> MiuixIcons.Regular.GridView
            PAGE_DEVICE -> MiuixIcons.Regular.SearchDevice
            else -> MiuixIcons.Regular.Settings
        }
    }
    val tabItems: List<Pair<ImageVector, String>> = tabIcons.zip(tabTitles)
    fun pageTitle(p: Int) = when (p) {
        PAGE_TODAY -> "日程"
                    PAGE_COURSE -> "课程表"
        PAGE_DEVICE -> "设备"
        else -> "设置"
    }
    // v0.6.8 同款：Miuix 大标题 TopAppBar（largeTitle 随内容滚动收起，Tab 名作标题）
    val topBarScroll = MiuixScrollBehavior()
    // 液态玻璃 backdrop：捕获整页内容供悬浮胶囊折射（InstallerX/HyperFlow 同款结构）
    val glassSurface = MiuixTheme.colorScheme.surface
    val glassBackdrop = rememberLayerBackdrop {
        drawRect(glassSurface)
        drawContent()
    }
    // SoftGlass 采样层：顶栏玻璃按钮采的是页面真实内容（与系统一致的白色玻璃）
    val softGlassBackdrop = softRememberLayerBackdrop()
    DemuGlassBackdrop.current = softGlassBackdrop
    Scaffold(
        modifier = Modifier.nestedScroll(topBarScroll.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = pageTitle(selectedTab),
                largeTitle = pageTitle(selectedTab),
                color = MiuixTheme.colorScheme.surface,
                titleColor = MiuixTheme.colorScheme.onSurface,
                largeTitleColor = MiuixTheme.colorScheme.onSurface,
                scrollBehavior = topBarScroll,
                actions = {
                    // 课程表页右上角「⋮」
                    // 菜单用 Miuix 原生 OverlayListPopup：锚在这颗按钮上展开、自带圆角/底色/缩放动画/点外关闭
                    if (selectedTab == PAGE_COURSE || selectedTab == PAGE_TODAY) {
                        val moreInteraction = remember { MutableInteractionSource() }
                        val morePressed by moreInteraction.collectIsPressedAsState()
                        Box {
                            // 参考实现：收起态玻璃不吃图标；玻璃透明度跟着顶栏滚动走，
                            // 页面在顶部时只有三个点，滚动后才浮出材质（ThemeFill 白 0.55 / 黑 0.45）
                            val scrollLimit = topBarScroll.state.heightOffsetLimit
                            val scrollFrac = if (scrollLimit > 0f) {
                                (topBarScroll.state.heightOffset / scrollLimit).coerceIn(0f, 1f)
                            } else if (topBarScroll.state.collapsedFraction > 0f) 1f else 0f
                            val isLightTheme = MiuixTheme.colorScheme.surface.luminance() > 0.5f
                            Box(
                                Modifier
                                    .size(42.dp)
                                    .clip(androidx.compose.foundation.shape.CircleShape)
                                    .clickable(
                                        interactionSource = moreInteraction,
                                        indication = null
                                    ) {
                                        if (selectedTab == PAGE_COURSE) showCourseMenu = true
                                        else showScheduleSettings = true
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                // 面板展开时按钮（玻璃 + 图标）整体退场：参考实现里面板是直接把按钮"吃掉"的，
                                // 留着玻璃会和半透明面板叠成一块灰雾
                                val buttonAlpha by androidx.compose.animation.core.animateFloatAsState(
                                    targetValue = if (showCourseMenu) 0f else 1f,
                                    animationSpec = androidx.compose.animation.core.tween(160),
                                    label = "more-button-alpha",
                                )
                                Box(Modifier.matchParentSize()) {
                                    Box(
                                        Modifier
                                            .matchParentSize()
                                            .graphicsLayer { alpha = scrollFrac * buttonAlpha }
                                            .demuGlassLive(
                                                backdrop = softGlassBackdrop,
                                                tint = if (isLightTheme) Color.White else Color.Black,
                                                tintAlpha = if (isLightTheme) 0.55f else 0.45f,
                                            )
                                    )
                                    Icon(
                                        imageVector = MiuixIcons.Regular.More,
                                        contentDescription = "更多",
                                        tint = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .graphicsLayer { alpha = buttonAlpha }
                                            .size(23.dp)
                                    )
                                }
                            }
                            if (selectedTab == PAGE_COURSE) {
                            OverlayListPopup(
                                show = showCourseMenu,
                                alignment = PopupPositionProvider.Align.End,
                                onDismissRequest = { showCourseMenu = false },
                                enableWindowDim = false,
                                popupPositionProvider = DemuMenuPositionProvider,
                            ) {
                                // 参数取自参考实现：200dp 宽 / 25dp 连续圆角 / 上下 8dp /
                                // 浅色白 0.76、深色黑 0.84 半透明材质
                                val menuShape = remember {
                                    com.haooz.softglass.shape.ContinuousRoundedRectangle(25.dp)
                                }
                                val isLight = MiuixTheme.colorScheme.surface.luminance() > 0.5f
                                val menuProgress by androidx.compose.animation.core.animateFloatAsState(
                                    targetValue = if (showCourseMenu) 1f else 0.2f,
                                    animationSpec = androidx.compose.animation.core.tween(220),
                                    label = "menu-grow",
                                )
                                Column(
                                    Modifier
                                        .graphicsLayer {
                                            val p = menuProgress
                                            scaleX = 0.2f + 0.8f * p
                                            scaleY = 0.2f + 0.8f * p
                                            alpha = ((p - 0.2f) / 0.8f).coerceIn(0f, 1f)
                                            transformOrigin = TransformOrigin(1f, 0f)
                                        }
                                        .width(200.dp)
                                        .shadow(
                                            18.dp, menuShape, clip = false,
                                            ambientColor = Color.Black.copy(alpha = 0.10f),
                                            spotColor = Color.Black.copy(alpha = 0.16f),
                                        )
                                        // 兜底底色：万一 backdrop 在 Popup 窗口里取不到，面板也不至于全透
                                        .background(
                                            if (isLight) Color(0xFFFAFAFA).copy(alpha = 0.26f)
                                            else Color(0xFF242424).copy(alpha = 0.30f),
                                            menuShape,
                                        )
                                        .demuGlassLive(
                                            backdrop = softGlassBackdrop,
                                            shape = com.demu.glass.DemuGlassShape.Rounded(25.dp),
                                            blurRadius = 26.dp,
                                            tint = if (isLight) Color.White else Color.Black,
                                            tintAlpha = if (isLight) 0.10f else 0.16f,
                                        )
                                        // 玻璃的高光边 + 内侧顶部反光：纯白背景上靠这两样才看得出"是块玻璃"
                                        .border(
                                            1.dp,
                                            Color.White.copy(alpha = if (isLight) 0.75f else 0.22f),
                                            menuShape,
                                        )
                                        .background(
                                            Brush.verticalGradient(
                                                0f to Color.White.copy(alpha = if (isLight) 0.12f else 0.06f),
                                                0.45f to Color.Transparent,
                                            ),
                                            menuShape,
                                        )
                                        .clip(menuShape)
                                        .padding(vertical = 8.dp)
                                ) {
                                        CourseMenuItem("导入课表", MiuixIcons.Regular.Import) {
                                            showCourseMenu = false
                                            showImportMenu = true
                                        }
                                        CourseMenuItem("导出 JSON", MiuixIcons.Regular.ConvertFile) {
                                            showCourseMenu = false
                                            exportJson(schedule)
                                        }
                                        CourseMenuItem("导出 ICS", MiuixIcons.Regular.ConvertFile) {
                                            showCourseMenu = false
                                            exportIcs(schedule)
                                        }
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp, vertical = 3.dp)
                                                .height(1.dp)
                                                .background(
                                                    MiuixTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                                                )
                                        )
                                        CourseMenuItem("课表设置", MiuixIcons.Regular.Settings) {
                                            showCourseMenu = false
                                            showScheduleSettings = true
                                        }
                                        CourseMenuItem("节次时间", MiuixIcons.Regular.Timer) {
                                            showCourseMenu = false
                                            showPeriods = true
                                        }
                                        CourseMenuItem("清空课程表", MiuixIcons.Regular.Delete, danger = true) {
                                            showCourseMenu = false
                                            showClear = true
                                        }
                                }
                            }
                            }
                        }
                    }
                },
            )
        },
        bottomBar = {
            // 底栏始终组合，切换「底栏形态」时不再销毁/重建 bar：
            // FloatingBottomBar 内部持有 rememberCoroutineScope，组件被销毁后动画再 launch 会闪退
            Box(
                Modifier.then(if (navFloat) Modifier.height(0.dp) else Modifier)
            ) {
                LiquidNavBar(
                    selectedTabIndex = pageOrder.indexOf(selectedTab).coerceAtLeast(0),
                    onTabSelected = { di -> selectedTab = pageOrder[di]; DemuScroll.tick++ },
                    items = tabItems,
                    floatEnabled = false,
                    glassEnabled = false,
                    backdrop = null
                )
            }
        },
        containerColor = MiuixTheme.colorScheme.surface,
    ) { innerPadding ->
        // HyperFlow beta 同款双层结构（v0.5.10.1）：
        // 外层内容 Box 不带 backdrop；内层【录制容器】只录页面内容。
        // 悬浮胶囊必须放在录制容器【之外】——否则 LayerBackdropNode.draw() 里 recordLayer
        // 重放 drawContent() 时会把胶囊自身的 LiquidGlass 绘制卷进录制层，而胶囊又 drawLayer
        // 采样同一 layer → 递归记录 → 闪退（HyperFlow 当年同坑）。
        Box(
            Modifier
                .fillMaxSize()
                .background(MiuixTheme.colorScheme.surface)
        ) {
            // 录制容器：液态玻璃开启时只把页面内容录进 glassBackdrop
            Box(
                Modifier
                    .fillMaxSize()
                    .background(MiuixTheme.colorScheme.surface)
                    .graphicsLayer { DemuScroll.tick }
                    .then(if (glassEffect) Modifier.layerBackdrop(glassBackdrop) else Modifier)
                    .then(Modifier.softGlassLayerBackdrop(softGlassBackdrop))
            ) {
                when (selectedTab) {
                    PAGE_TODAY -> TodayTab(innerPadding)
                    PAGE_COURSE -> ScheduleTab(innerPadding)
                    PAGE_DEVICE -> DeviceTab(innerPadding)
                    PAGE_SETTINGS -> SettingsTab(innerPadding)
                }
            }
            // 悬浮胶囊 overlay：在录制容器【之外】（不污染录制层）、内容 Box 之内（采样坐标合法）
            // 同样常驻组合（隐藏时高度 0），避免切换形态时销毁持有 scope 的 bar
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                Box(Modifier.then(if (!navFloat) Modifier.height(0.dp) else Modifier)) {
                    androidx.compose.runtime.key(tabItems.size) {
                    LiquidNavBar(
                        selectedTabIndex = pageOrder.indexOf(selectedTab).coerceAtLeast(0),
                        onTabSelected = { di -> selectedTab = pageOrder[di]; DemuScroll.tick++ },
                        items = tabItems,
                        floatEnabled = true,
                        glassEnabled = glassEffect,
                        backdrop = if (glassEffect) glassBackdrop else null
                    )
                    }
                }
            }
        }
    }

    // ---------- 导入格式选择弹窗 ----------
    if (showImportMenu) {
        SheetOverlay(
title = "导入课表",
    summary = "选择要导入的文件格式",
    onDismiss = { showImportMenu = false }
) {
            Column {
                val formats = listOf(
                    "json" to "JSON（Demu / 本应用备份）",
                    "ics" to "ICS（WakeUp、超级课程表等）",
                    "wakeup" to "WakeUp 课程表（备份/口令文件）",
                    "cses" to "CSES（奶酪课程表、ClassIsland）",
                    "ai" to "AI 生成的 JSON / CSV（推荐，任意课程和老师都能认）"
                )
                formats.forEach { (key, label) ->
                    Button(
                        onClick = {
                            importFormat = key
                            showImportMenu = false
                            if (key == "ai") {
                                showAiImport = true
                            } else {
                                importLauncher.launch(
                                    Intent(Intent.ACTION_GET_CONTENT).apply {
                                        type = if (key == "json") "application/json" else "*/*"
                                    }
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(),
                        cornerRadius = 14.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) { Text(label, fontSize = 14.sp) }
                }
            }
        }
    }

    // ---------- AI 导入（让 AI 按指令生成 JSON，不依赖 OCR） ----------
    if (showAiImport) {
        SheetOverlay(
            title = "AI 导入课表",
            summary = "把课表图片/截图发给豆包、ChatGPT 等，按指令让它输出 JSON，再贴回这里",
            onDismiss = { showAiImport = false },
        ) {
            Column(Modifier.fillMaxWidth()) {
                Button(
                    onClick = {
                        val cm = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                            as android.content.ClipboardManager
                        cm.setPrimaryClip(
                            android.content.ClipData.newPlainText("Demu 课表导入指令", AiImporter.PROMPT)
                        )
                        toast("指令已复制，发给 AI 让它按格式整理")
                    },
                    colors = ButtonDefaults.buttonColors(),
                    cornerRadius = 14.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("① 复制指令给 AI", fontSize = 14.sp) }
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {
                        importFormat = "ai"
                        importLauncher.launch(
                            Intent(Intent.ACTION_GET_CONTENT).apply { type = "*/*" }
                        )
                    },
                    colors = ButtonDefaults.buttonColors(),
                    cornerRadius = 14.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("② 选 AI 生成的文件（JSON / CSV）", fontSize = 14.sp) }
                Spacer(Modifier.height(10.dp))
                Box(
                    Modifier
                        .fillMaxWidth()
                        .heightIn(min = 96.dp, max = 150.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(MiuixTheme.colorScheme.onSurface.copy(alpha = 0.06f))
                        .padding(10.dp)
                ) {
                    androidx.compose.foundation.text.BasicTextField(
                        value = aiText,
                        onValueChange = { aiText = it; aiPreview = null },
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onSurface,
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        decorationBox = { inner ->
                            if (aiText.isEmpty()) {
                                Text(
                                    "③ 或把 AI 的回复直接粘贴在这里",
                                    fontSize = 12.sp,
                                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                )
                            }
                            inner()
                        },
                    )
                }
                Spacer(Modifier.height(8.dp))
                TextButton(
                    "识别这段内容",
                    onClick = { aiPreview = AiImporter.parse(aiText) },
                    modifier = Modifier.fillMaxWidth(),
                )
                aiPreview?.let { r ->
                    Text(
                        r.message,
                        fontSize = 12.sp,
                        color = if (r.courses.isEmpty()) MiuixTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        else MiuixTheme.colorScheme.primary,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    if (r.courses.isNotEmpty()) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            r.courses.take(4).joinToString("、") { "${dayNames.getOrElse(it.dow - 1) { "" }}${it.name}" } +
                                if (r.courses.size > 4) "…" else "",
                            fontSize = 11.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            maxLines = 2,
                            modifier = Modifier.fillMaxWidth(),
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(Modifier.height(8.dp))
                        TextButton(
                            "导入这 ${r.courses.size} 节课",
                            onClick = {
                                applyImport(r, "AI")
                                showAiImport = false
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
    }

    // ---------- 统一返回键：二级/三级页逐级返回，不退出桌面 ----------
    BackHandler(
        enabled = showLogoutConfirm || showActivate || showLogin || showAccount || showAdmin ||
            showPeriods || showClear || showImportMenu || showAiImport || editCell != null || showScheduleSettings ||
            showStagePicker || showTune || showCourseMenu
    ) {
        when {
            showCourseMenu -> showCourseMenu = false
            showLogoutConfirm -> showLogoutConfirm = false
            showActivate -> { showActivate = false; showAccount = true }
            showLogin -> showLogin = false
            showAccount -> showAccount = false
            showAdmin -> showAdmin = false
            showTune -> showTune = false
            showStagePicker -> { showStagePicker = false; prefs.edit().putBoolean("stage_onboarded", true).apply() }
            showScheduleSettings -> showScheduleSettings = false
            showPeriods -> showPeriods = false
            showClear -> showClear = false
            showImportMenu -> showImportMenu = false
            showAiImport -> showAiImport = false
            editCell != null -> editCell = null
        }
    }

    // ---------- 登录 / 注册全屏页（二级页，参照 DemuSteps） ----------
    if (showLogin) {
        Box(
            Modifier
                .fillMaxSize()
                .background(MiuixTheme.colorScheme.surface)
                .imePadding()
        ) {
            // 共享账户模块（demu-account-ui）：全屏 Miuix 二级页，表单直铺
            com.demu.account.ui.DemuAccountScreen(
                api = DemuAuthAdapter,
                onLoggedIn = { session ->
                    saveCloud(session.token, session.email, session.username, session.nickname)
                    showLogin = false
                    toast("已登录：${session.email}")
                    cloudScope.launch {
                        runCatching { CloudApi.me(session.token) }.onSuccess { me ->
                            cloudAvatar = me.avatar
                            cloudCreatedAt = me.createdAt
                            cloudIsAdmin = me.isAdmin
                            if (me.nickname.isNotBlank()) cloudNickname = me.nickname
                            prefs.edit()
                                .putString("cloud_avatar", me.avatar)
                                .putString("cloud_created_at", me.createdAt)
                                .putString("cloud_nickname", cloudNickname)
                                .putBoolean("cloud_is_admin", me.isAdmin)
                                .apply()
                        }
                    }
                },
                onClose = { showLogin = false },
                subtitle = "Demu课程表 · 登录后同步课表与手环数据"
            )
        }
    }

    // ---------- 账户详情二级页 ----------
    if (showAccount) {
        Box(
            Modifier
                .fillMaxSize()
                .background(MiuixTheme.colorScheme.surface)
        ) {
            com.demu.account.ui.DemuAccountPage(
                profile = com.demu.account.ui.DemuProfile(
                    username = cloudUsername,
                    nickname = cloudNickname,
                    email = cloudEmail,
                    avatarUrl = cloudAvatar,
                    createdAt = cloudCreatedAt,
                    vip = cloudVip,
                    vipExpire = cloudVipExpire
                ),
                onBack = { showAccount = false },
                onLogout = { showAccount = false; showLogoutConfirm = true },
                onActivate = { showAccount = false; showActivate = true },
                onPickAvatar = { avatarLauncher.launch("image/*") },
                onSendEmailCode = { target, newEmail ->
                    CloudApi.sendEmailChangeCode(cloudToken, target, newEmail)
                },
                onChangeEmail = { oldCode, newCode, newEmail ->
                    val me = CloudApi.changeEmail(cloudToken, oldCode, newCode, newEmail)
                    cloudEmail = me.email
                    prefs.edit().putString("cloud_email", me.email).apply()
                    com.demu.account.ui.DemuProfile(
                        username = cloudUsername,
                        nickname = cloudNickname,
                        email = me.email,
                        avatarUrl = cloudAvatar,
                        createdAt = cloudCreatedAt,
                        vip = cloudVip,
                        vipExpire = cloudVipExpire,
                    )
                },
                onChangePassword = { oldPwd, newPwd ->
                    val (newToken, msg) = CloudApi.changePassword(cloudToken, oldPwd, newPwd)
                    cloudToken = newToken
                    prefs.edit().putString("cloud_token", newToken).apply()
                    toast(msg)
                    msg
                },
                onUpdateNickname = { name ->
                    cloudScope.launch {
                        try {
                            val me = CloudApi.updateProfile(cloudToken, nickname = name)
                            cloudNickname = me.nickname.ifBlank { name }
                            prefs.edit().putString("cloud_nickname", cloudNickname).apply()
                            toast("昵称已更新")
                        } catch (e: Exception) {
                            toast("昵称保存失败：${e.message ?: "网络异常"}")
                        }
                    }
                }
            )
        }
    }

    // ---------- 平台管理二级页（仅管理员） ----------
    if (showAdmin) {
        Box(
            Modifier
                .fillMaxSize()
                .background(MiuixTheme.colorScheme.surface)
        ) {
            AdminScreen(
                token = cloudToken,
                onBack = { showAdmin = false },
                onMessage = { toast(it) },
                onAuthExpired = { sessionExpired() }
            )
        }
    }

    // ---------- 会员激活二级页 ----------
    if (showActivate) {
        Box(
            Modifier
                .fillMaxSize()
                .background(MiuixTheme.colorScheme.surface)
        ) {
            ActivationScreen(
                token = cloudToken,
                vip = cloudVip,
                vipExpire = cloudVipExpire,
                onClose = { showActivate = false },
                onActivated = { expire ->
                    cloudVip = true
                    cloudVipExpire = expire
                    prefs.edit().putBoolean("cloud_vip", true)
                        .putLong("cloud_vip_expire", expire)
                        .apply()
                    showActivate = false
                },
                toast = { toast(it) }
            )
        }
    }

    // ---------- 编辑课程弹窗 ----------
    editCell?.let { cell ->
        val dow = cell.first
        val period = cell.second
        val existing = schedule.courses.firstOrNull { it.dow == dow && it.period == period }
        val pLabel = schedule.periods.firstOrNull { it.id == period }?.let { periodLabel(it) } ?: "第${period}节"
        var name by remember(dow, period) { mutableStateOf(existing?.name ?: "") }
        var loc by remember(dow, period) { mutableStateOf(existing?.location ?: "") }
        var teacher by remember(dow, period) { mutableStateOf(existing?.teacher ?: "") }
        var weekType by remember(dow, period) { mutableStateOf(existing?.week ?: 0) }
        var colorIdx by remember(dow, period) { mutableStateOf(existing?.color) }
        SheetOverlay(
title = "周${dayNames[dow - 1]} · $pLabel",
    onDismiss = { editCell = null }
) {
            Column {
                TextField(
                    value = name,
                    onValueChange = { name = it },
                    label = "课程名称",
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = loc,
                    onValueChange = { loc = it },
                    label = "上课地点（可选）",
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = teacher,
                    onValueChange = { teacher = it },
                    label = "任课教师（可选）",
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                TabRow(
                    tabs = weekTabs,
                    selectedTabIndex = weekType.coerceIn(0, 2),
                    onTabSelected = { weekType = it },
                    // 轨道/未选中按钮默认取 theme.surface（纯黑），玻璃面板上会露出一条纯黑横条；
                    // 面板本身是 PixelCopy 模糊玻璃，轨道直接透明透出，选中态保留 surfaceContainer
                    colors = TabRowDefaults.tabRowColors(
                        backgroundColor = Color.Transparent,
                        selectedBackgroundColor = MiuixTheme.colorScheme.surfaceContainer,
                        contentColor = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                        selectedContentColor = MiuixTheme.colorScheme.onBackground
                    )
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    repeat(courseToneCount()) { i ->
                        val tone = courseToneOf("", i)
                        val on = colorIdx == i
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(26.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(tone.bg)
                                .clickable { colorIdx = if (on) null else i },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (on) {
                                Box(
                                    Modifier
                                        .size(8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(tone.fg)
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    "课程颜色（不选则按课程名自动配色）",
                    fontSize = 11.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                )
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    if (existing != null) {
                        TextButton("删除", onClick = {
                            save(
                                schedule.copy(
                                    courses = schedule.courses
                                        .filterNot { it.dow == dow && it.period == period }
                                        .toMutableList()
                                )
                            )
                            editCell = null
                        }, modifier = Modifier.weight(1f))
                    }
                    TextButton("取消", onClick = { editCell = null }, modifier = Modifier.weight(1f))
                    Button(
                        onClick = {
                            val nameText = name.trim()
                            if (nameText.isEmpty()) {
                                toast("请填写课程名称")
                            } else {
                                val newCourses = schedule.courses
                                    .filterNot { it.dow == dow && it.period == period }
                                    .toMutableList()
                                newCourses.add(
                                    Course(dow, period, nameText, loc.trim(), weekType, null, teacher.trim(), colorIdx)
                                )
                                save(schedule.copy(courses = newCourses))
                                editCell = null
                            }
                        },
                        colors = ButtonDefaults.buttonColorsPrimary(),
                        modifier = Modifier.weight(1f)
                    ) { Text("保存") }
                }
            }
        }
    }

    // ---------- 课表设置弹窗（单双周 / 学期起始日） ----------
    if (showScheduleSettings) {
        ScheduleSettingsDialog(
            schedule = schedule,
            weekMode = weekMode,
            onWeekMode = { m ->
                weekMode = m
                prefs.edit().putString("week_mode", m).apply()
                save(schedule.copy())
            },
            onSemesterStart = { ss ->
                save(schedule.copy(semesterStart = ss))
                viewWeek = ss?.let { runCatching { AbWeek.currentWeek(it) }.getOrNull() }
                toast(if (ss != null) "已设置学期起始日" else "已清除学期起始日")
            },
            startState = semesterStartState,
            hideWeekend = hideWeekend,
            onHideWeekend = { on ->
                hideWeekend = on
                prefs.edit().putBoolean("hide_weekend", on).apply()
            },
            showOtherWeek = showOtherWeek,
            onShowOtherWeek = { on ->
                showOtherWeek = on
                prefs.edit().putBoolean("show_other_week", on).apply()
            },
            onOpenPeriods = { showPeriods = true },
            onDismiss = { showScheduleSettings = false },
            toast = ::toast
        )
    }

    // ---------- 学段与作息弹窗 ----------
    if (showStagePicker) {
        StagePickerDialog(
            currentStage = schedule.stage,
            currentMinutes = prefs.getInt("stage_minutes", 45),
            onApply = { st, minutes, morning, noon, evening ->
                val newPeriods = stageTemplate(st, minutes, morning, noon, evening)
                val maxId = newPeriods.maxOfOrNull { it.id } ?: 0
                val kept = schedule.courses.filter { it.period <= maxId }.toMutableList()
                val dropped = schedule.courses.size - kept.size
                prefs.edit().putString("stage_key", st).putInt("stage_minutes", minutes)
                    .putBoolean("stage_onboarded", true).apply()
                save(schedule.copy(stage = st, periods = newPeriods, courses = kept))
                showStagePicker = false
                toast(
                    if (dropped > 0)
                        "已应用${stageTitle(st)}作息（${newPeriods.size} 个时段），移除 $dropped 门超出节次的课程"
                    else "已应用${stageTitle(st)}作息 · ${newPeriods.size} 个时段"
                )
                if (cloudToken.isNotEmpty()) {
                    cloudScope.launch {
                        runCatching { CloudApi.schedulePut(cloudToken, schedule.toJson().toString()) }
                            .onSuccess { toast("学段与作息已同步到账户") }
                            .onFailure { toast("同步失败：${it.message ?: "网络错误"}") }
                    }
                }
            },
            onDismiss = {
                showStagePicker = false
                prefs.edit().putBoolean("stage_onboarded", true).apply()
            },
            onOpenTune = { st, m, mo, cl, no, ev ->
                tuneStage = st
                tuneMinutes = m
                tuneMorning = mo
                tuneClass = cl
                tuneNoon = no
                tuneEvening = ev
                showStagePicker = false
                prefs.edit().putBoolean("stage_onboarded", true).apply()
                showTune = true
            }
        )
    }

    // ---------- 自定义作息（节数 + 滚轮时间） ----------
    if (showTune) {
        PeriodTuneDialog(
            stage = tuneStage,
            initialMinutes = tuneMinutes,
            initialMorning = tuneMorning,
            initialClass = tuneClass,
            initialNoon = tuneNoon,
            initialEvening = tuneEvening,
            onApply = { periods, minutes ->
                val maxId = periods.maxOfOrNull { it.id } ?: 0
                val kept = schedule.courses.filter { it.period <= maxId }.toMutableList()
                val dropped = schedule.courses.size - kept.size
                prefs.edit().putString("stage_key", tuneStage).putInt("stage_minutes", minutes)
                    .putBoolean("stage_onboarded", true).apply()
                save(schedule.copy(stage = tuneStage, periods = periods.toMutableList(), courses = kept))
                showTune = false
                toast(
                    if (dropped > 0)
                        "已应用自定义作息（${periods.size} 个时段），移除 $dropped 门超出节次的课程"
                    else "已应用自定义作息 · ${periods.size} 个时段"
                )
                if (cloudToken.isNotEmpty()) {
                    cloudScope.launch {
                        runCatching { CloudApi.schedulePut(cloudToken, schedule.toJson().toString()) }
                            .onSuccess { toast("作息已同步到账户") }
                            .onFailure { toast("同步失败：${it.message ?: "网络错误"}") }
                    }
                }
            },
            onDismiss = { showTune = false }
        )
    }

    // ---------- 节次时间弹窗 ----------
    if (showPeriods) {
        PeriodEditorDialog(
            schedule = schedule,
            onSave = { save(it) },
            onDismiss = { showPeriods = false },
            toast = ::toast
        )
    }

    // ---------- 退出登录确认 ----------
    if (showLogoutConfirm) {
        SheetOverlay(
            title = "退出登录",
            summary = "将清除本机登录状态，课表与设置不受影响",
            onDismiss = { showLogoutConfirm = false }
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                TextButton("取消", onClick = { showLogoutConfirm = false }, modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        showLogoutConfirm = false
                        clearCloud()
                    },
                    colors = ButtonDefaults.buttonColorsPrimary(),
                    modifier = Modifier.weight(1f)
                ) { Text("退出") }
            }
        }
    }

    // ---------- 清空确认 ----------
    if (showClear) {
        SheetOverlay(
title = "清空课程表",
    summary = "将删除全部课程（保留节次时间设置）",
    onDismiss = { showClear = false }
) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                TextButton("取消", onClick = { showClear = false }, modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        save(schedule.copy(courses = mutableListOf()))
                        showClear = false
                        statusText = "课程已清空"
                    },
                    colors = ButtonDefaults.buttonColorsPrimary(),
                    modifier = Modifier.weight(1f)
                ) { Text("清空") }
            }
        }
    }
}

/** 节次时间编辑弹窗的行状态（各自持有独立的输入状态，避免重建时丢内容） */
private class PeriodRowState(val id: Int, start: String, end: String, name: String) {
    val nameState = TextFieldState(name)
    val startState = TextFieldState(start)
    val endState = TextFieldState(end)
}

@Composable
private fun PeriodEditorDialog(
    schedule: Schedule,
    onSave: (Schedule) -> Unit,
    onDismiss: () -> Unit,
    toast: (String) -> Unit
) {
    val rows = remember {
        schedule.periods.sortedBy { it.id }
            .map { PeriodRowState(it.id, it.start, it.end, it.name) }
            .toMutableStateList()
    }

    SheetOverlay(
title = "节次时间",
    summary = "可自定义时段名称与时间；换季作息只改时间，课程不会丢",
    onDismiss = { onDismiss() }
) {
        Column(
            modifier = Modifier
                .heightIn(max = 460.dp)
                .verticalScroll(rememberScrollState())
        ) {
            rows.forEach { row ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "第${row.id}节",
                        fontSize = 13.sp,
                        modifier = Modifier.width(52.dp)
                    )
                    TextField(
                        state = row.nameState,
                        label = "名称（如：早读/午自习）",
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "时间",
                        fontSize = 13.sp,
                        modifier = Modifier.width(52.dp)
                    )
                    TextField(
                        state = row.startState,
                        label = "开始",
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    TextField(
                        state = row.endState,
                        label = "结束",
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(4.dp))
                    TextButton("删", onClick = {
                        if (rows.size > 1) rows.remove(row)
                        else toast("至少保留一节")
                    })
                }
                Spacer(Modifier.height(8.dp))
            }
            TextButton("应用高中模板（早读+4节+午自习+4节+晚读+晚自习3）", onClick = {
                rows.clear()
                Schedule.highSchoolTemplate().forEach { rows.add(PeriodRowState(it.id, it.start, it.end, it.name)) }
                toast("已应用高中作息模板，可按自己学校微调")
            })
            TextButton("添加一节", onClick = {
                val maxId = rows.maxOfOrNull { it.id } ?: 0
                rows.add(PeriodRowState(maxId + 1, "08:00", "08:45", ""))
            })
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                TextButton("取消", onClick = { onDismiss() }, modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        var ok = true
                        var msg = ""
                        val newPeriods = mutableListOf<Period>()
                        for (r in rows) {
                            val s = r.startState.text.toString().trim()
                            val e = r.endState.text.toString().trim()
                            if (!timeRe.matches(s) || !timeRe.matches(e)) {
                                ok = false
                                msg = "第${r.id}节时间格式应为 HH:MM"
                                break
                            }
                            newPeriods.add(Period(r.id, s, e, r.nameState.text.toString().trim()))
                        }
                        if (ok) {
                            onSave(schedule.copy(periods = newPeriods.sortedBy { it.id }.toMutableList()))
                            onDismiss()
                        } else {
                            toast(msg)
                        }
                    },
                    colors = ButtonDefaults.buttonColorsPrimary(),
                    modifier = Modifier.weight(1f)
                ) { Text("保存") }
            }
        }
    }
}

/** 相册图片 → 最长边 256px、JPEG 65% 的 data URL（对齐 worker 的 200KB 上限） */
private fun uriToAvatarDataUrl(context: android.content.Context, uri: android.net.Uri): String? =
    runCatching {
        val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: return null
        val src = android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: return null
        val max = 256
        val scale = minOf(max.toFloat() / src.width, max.toFloat() / src.height, 1f)
        val dst = if (scale < 1f) {
            android.graphics.Bitmap.createScaledBitmap(
                src,
                (src.width * scale).toInt().coerceAtLeast(1),
                (src.height * scale).toInt().coerceAtLeast(1),
                true
            )
        } else src
        val out = java.io.ByteArrayOutputStream()
        dst.compress(android.graphics.Bitmap.CompressFormat.JPEG, 65, out)
        val b64 = android.util.Base64.encodeToString(out.toByteArray(), android.util.Base64.NO_WRAP)
        "data:image/jpeg;base64," + b64
    }.getOrNull()

/** 右上角浮层菜单的一行：MIUI 那种整行 50dp、左对齐、按下整行变亮 */
@Composable
private fun CourseMenuItem(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    danger: Boolean = false,
    onClick: () -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val fg = if (danger) Color(0xFFE5484D) else MiuixTheme.colorScheme.onSurface
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .clip(com.haooz.softglass.shape.ContinuousRoundedRectangle(17.dp))
            .background(
                if (pressed) MiuixTheme.colorScheme.onSurface.copy(alpha = 0.06f) else Color.Transparent
            )
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp, vertical = 10.5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = fg.copy(alpha = 0.9f),
            modifier = Modifier.size(23.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(text = text, fontSize = 15.6.sp, fontWeight = FontWeight.Medium, color = fg)
    }
}

/** 菜单顶边、右边与「更多」按钮对齐：展开后正好把按钮盖住（参考实现的容器变换效果）。 */
private object DemuMenuPositionProvider : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: androidx.compose.ui.unit.IntRect,
        windowSize: androidx.compose.ui.unit.IntRect,
        layoutDirection: androidx.compose.ui.unit.LayoutDirection,
        popupContentSize: androidx.compose.ui.unit.IntSize,
        popupBounds: androidx.compose.ui.unit.IntRect,
        align: PopupPositionProvider.Align,
    ): androidx.compose.ui.unit.IntOffset {
        val x = (anchorBounds.right - popupContentSize.width).coerceAtLeast(0)
        val maxY = (windowSize.height - popupContentSize.height).coerceAtLeast(0)
        val y = anchorBounds.top.coerceIn(0, maxY)
        return androidx.compose.ui.unit.IntOffset(x, y)
    }

    override fun getMargins(): androidx.compose.foundation.layout.PaddingValues =
        androidx.compose.foundation.layout.PaddingValues(0.dp)
}
