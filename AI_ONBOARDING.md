# Demu课程表 · AI 接续开发手册（AI_ONBOARDING）

> 本文档是本项目的「唯一事实来源 + 交接说明」。任何新的 AI 工具/开发者接手本仓库时，
> **先完整阅读本文档**，再动代码。所有关键事实、操作命令、协议、踩坑记录都在这里。
> 每次重大功能完成后，同步更新本文档与 `README.md`。

---

## 1. 项目是什么

给**小米手环 9（Vela 快应用）**做一款免费课程表（替代收费且已无法写入数据的 Var/VA2 课程表），
配套**安卓手机端**用于编辑与同步数据。双端成对开发：

- 手环端 = Vela JS 快应用（`.rpk` 安装包，经 AstroBox 装到手环）
- 手机端 = Kotlin + Compose + Miuix（小米 HyperOS 设计风格）的安卓 App（`.apk`）
- 双端通过**小米官方 XMS Wearable SDK / @system.interconnect 互联通道**同步课程表

**用户核心诉求**：全程不参与开发；功能对标 Var课程表（多格式导入、单双周）与 Nexio课程表（课前提醒、教师、配色）；
界面 Miuix 风格；源码托管 GitHub 私有仓库并用 GitHub Actions 云端构建。
**重要**：安卓端 UI（设置页/主题/液态玻璃/顶栏）要求**逐行复刻用户另一个项目 HyperFlow（beta 分支）**，
不要自作主张改样式——用户多次因"太圆滑/自己改了"打回，详见第 12 节。

## 2. 关键事实（不可改，除非用户明确要求）

| 项 | 值 |
| --- | --- |
| 应用名 | Demu课程表 |
| 包名（双端一致，用户锁定） | `com.schedule.demu` |
| 版本 | 1.0.0 |
| GitHub 仓库 | `wjx2951874/DemuSchedule`（**private**，注意大写 D；默认分支 `main`） |
| Release | v1.0.0（CI 每次成功自动 gh release upload 覆盖同 tag assets，页面 https://github.com/wjx2951874/DemuSchedule/releases/tag/v1.0.0 ） |
| 签名（双端必须一致） | `phone-app/keystore/keystore.jks`，alias `handemu`，store/key 密码 `handemu2026`；`phone-app/keystore.properties` 引用同一 jks；手环端 `band-app/sign/{debug,release}/{private,certificate}.pem` 由同一 jks 导出（互联前提：包名+签名一致） |
| GitHub 访问 | 用户提供 PAT（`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`，已存 `~/.git-credentials`；`gh` CLI 未登录；`GITHUB_TOKEN` 环境变量无效 401）。调用 GitHub REST 一律：`curl -H "Authorization: token $PAT" ...` |
| 本机 JDK | Java 11（apt JDK17 会被还原，**不要在本机跑 APK 构建**） |
| 参考项目 | `wjx2951874/HyperFlow`（**beta 分支**）——安卓端 UI 复刻的唯一蓝本 |

## 3. 目录结构

```
band9-schedule/
├── README.md                  # 对外文档（功能/协议/构建/安装）
├── AI_ONBOARDING.md           # 本文档（给接手 AI 的交接说明）
├── .github/workflows/build.yml# CI：双 job（band-rpk + android-apk）→ gh release 发布
├── band-app/                  # 手环端 Vela 快应用
│   └── src/
│       ├── app.ux             # 全局：后台保活 + 离线课前提醒调度（30s tick + vibrator）
│       ├── manifest.json      # designWidth 192；features 含 router/interconnect/storage/vibrator/audio；config.background.features=[system.audio]
│       ├── common/
│       │   ├── schedule.js    # 数据协议校验/周次过滤/当前节次计算（双端唯一事实来源之一）
│       │   ├── logo.png       # 192×192 快应用图标（v3方向D定稿：蓝渐变圆角方+白日历页+Demu字标，2026-10-24）
│       │   └── silence.wav    # 0.1s 静音音频（后台保活用，audio.play 循环）
│       ├── pages/index/index.ux   # 今日视图：当前节次卡 + 今日列表 + 教学周/提醒开关行
│       ├── pages/week/week.ux     # 本周视图：星期选择 + 当日列表
│       ├── pages/settings/         # 手环端设置页（时段名/时间/提醒分钟编辑 + 快速选择）
│       ├── pages/edit/             # 打字编辑页
│       └── style/comm.css     # 192 基准大字号样式
├── phone-app/                 # 安卓端
│   └── app/src/main/java/com/schedule/demu/
│       ├── MainActivity.kt    # 全部 UI：设备/课程表/设置 Tab + 大标题顶栏 + 弹窗（约 1100 行）
│       ├── Schedule.kt        # 数据模型 + AbWeek（教学周计算）+ CourseColors + 高中作息模板
│       ├── Importers.kt       # WakeUp / CSES(YAML) / ICS 三个导入器
│       ├── BandSync.kt        # XMS SDK 封装：连接/权限/ping/分片同步（节流+重试）
│       ├── FloatingBottomBar.kt    # 悬浮胶囊（液态/标准两种形态切换）
│       ├── LiquidNavBar.kt         # 液态玻璃导航栏（对齐 HyperFlow beta）
│       ├── liquid/                 # 液态玻璃引擎：CombinedBackdrop / Lens / Vibrancy / InnerShadow
│       ├── animation/              # DampedDragAnimation / InteractiveHighlight（悬浮胶囊拖拽/按压）
│       └── util/DragGestureInspector.kt
├── release/                   # 本地交付副本（rpk + debug/release apk）
└── var-analysis/              # 反编译 Var课程表 1.6.0 APK 的分析产物（jadx 输出，参考用）
```

## 4. 数据协议（双端对齐，改动必改两端+本文档）

顶层 JSON（`storage key = 'schedule'`）：
```json
{
  "v": 1,
  "updatedAt": 1750000000000,
  "curWeekType": 1,              // 当前周型：0=每周 1=单周 2=双周（同步到手环）
  "curWeek": 13,                 // 当前教学周（手机端按学期起始日算好下发，手环显示"第13周·单/双"）
  "semesterStart": "2026-02-23", // 学期起始日（建议周一）
  "remind": { "enabled": true, "minutes": 5 },  // 课前提醒：手环端离线震动
  "periods": [ { "id": 1, "start": "08:00", "end": "08:45", "name": "早读" } ],
  "courses": [
    {
      "dow": 1, "period": 1, "name": "语文", "location": "A101",
      "week": 0,                // 0=每周 1=单周 2=双周（weeks 为空时生效）
      "weeks": [1,3,5],         // 可选：具体周次列表（优先级高于 week；来自导入）
      "teacher": "王老师"        // 可选：任课教师
    }
  ]
}
```
- `Period.name` 为可选时段名（早读/午自习/晚自习等），空则手环显示"第N节"。
- 互联消息协议（手机 ⇄ 手环）：
  - 手机→手环：`{"t":"ping"}` → 手环回 `{"t":"pong"}`
  - 手机→手环：`{"t":"c","i":总片数,"s":序号,"d":片段}`（分片，CHUNK_MAX_BYTES=380）
  - 手环重组完整后保存，回 `{"t":"ack","ok":true,"msg":"已保存"}`；失败 `{"t":"ack","ok":false,"msg":"原因"}`
  - 手环端重组超时 3s（缺片立即 ack 失败，避免手机端干等 20s）

## 5. 构建与发布（一切走 CI，本机只验证手环端）

### 手环端本地构建（唯一可在本机跑的验证）
```bash
cd band9-schedule/band-app
npm run build          # 产物 dist/com.schedule.demu.debug.1.0.0.rpk
```
注意：构建器要求 manifest `config.background.features` 里的接口**同时**出现在顶层 `features` 列表（否则报 missing feature）。

### 安卓端：只能靠 CI（本机 APK 构建是死路：apt JDK 会被还原、/tmp 周期清空、Gradle 锁）
```bash
cd band9-schedule
git add -A && git commit -m "描述性提交信息" && git push origin main
# CI 自动：sdkmanager platforms;android-37.2 + build-tools;36.0.0 → gradlew assembleDebug/Release → gh release upload
```
查询 CI 结果（PAT 见第 2 节）：
```bash
PAT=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
curl -s -H "Authorization: token $PAT" "https://api.github.com/repos/wjx2951874/DemuSchedule/actions/runs?per_page=1"
curl -s -H "Authorization: token $PAT" "https://api.github.com/repos/wjx2951874/DemuSchedule/actions/runs/{run_id}/jobs"
curl -s -H "Authorization: token $PAT" "https://api.github.com/repos/wjx2951874/DemuSchedule/releases/tags/v1.0.0"
# 拉失败日志：runs/{run_id}/jobs → job id → actions/jobs/{id}/logs
```

### 构建栈关键值（安卓，勿乱动）
AGP **9.4.1**（必须 ≥9 才能装 miuix 0.9.4）/ Kotlin compose plugin **2.4.20** / Gradle **9.7.1** wrapper /
compileSdk 37 / minSdk 33 / targetSdk 36 / **Compose BOM 2025.06.01**（= compose 1.8.x，HyperFlow beta 官方栈）/
activity-compose 1.9.3 / **miuix 0.9.4** 四件：miuix-ui / miuix-preference / miuix-blur / miuix-icons /
**navigationevent-compose 1.1.2 + navigationevent 1.1.2**（液态玻璃/弹窗兜底，防闪退关键）/
snakeyaml 2.3（CSES 解析）/ 官方 SDK 本地 aar `app/libs/xms-wearable-lib_1.4_release.aar`。
`gradle.properties` 有 `android.suppressUnsupportedCompileSdk=37`。

## 6. 已实现的全部功能（每项都有对应文件）

### 手环端（Vela）
1. **今日视图**：当前节次卡 + 今日课程列表 + 教学周/单双周显示 + 提醒开关行。
2. **本周视图**：星期选择 + 当日列表；课程行显示**教师名**（用户要求：教室不显示，数据保留在协议）。
3. **时段名显示**：早读/午自习/晚自习（`Period.name`），空则显示"第N节"。
4. **离线课前提醒**：`app.ux` 30s tick → 命中上课时间-提前分钟 → `vibrator.vibrate({mode:'long'})`；
   后台保活 = `config.background.features:["system.audio"]` + 循环播放 `silence.wav`；
   手环首页铃铛快捷开关（storage `remind_on`，优先于课表 remind 配置）；提醒关闭时自动 stopKeepalive 零后台耗电。
5. **手环端设置页**：小设置按钮进入；可编辑时段名/开始结束时间/提醒分钟，打字编辑 + 快速选择（备选值点选），本地持久化。
6. **快应用图标**：v3 **方向D定稿（最终版，2026-10-24）**：蓝渐变圆角方底（#1E6FFF→#3D8BFF）+ 白色日历页造型（顶部挂耳标题条 + 页面内两个课程小格）+ 白色粗圆无衬线 "Demu" 字标；扁平少色、主体占画布约 70%。双端共用：`band-app/src/common/logo.png`（192×192，manifest 引用）+ `phone-app/app/src/main/res/mipmap-{m,h,x,xx,xxx}dpi/ic_launcher{,_round}.png`（48~192）。源资产见 `release/icon-v3/`（icon-D-master.png 原图 / icon-D-transparent.png 透明底 / icon-D-preview.png 预览；icon-A-* 为已弃用候选）。**多机型适配**：快应用图标同一套 RPK 自适应（手环9=192×490@DPR2.0，手环10/11=212×520，9Pro/10Pro 待官方规格表补充）；后续 UI 按 media-query 设备宽度适配。

### 安卓端（Miuix）
7. **Tab 结构**：设备 / 课程表 / 设置（miuix `NavigationBar` + `MiuixIcons`（从 miuix 图标库挑：SearchDevice/Calendar/Setting））。
8. **大标题顶栏（Miuix 原生折叠）**：`MiuixScrollBehavior()` + `TopAppBar(title + largeTitle = Tab名, scrollBehavior)` +
   `Scaffold(modifier = Modifier.nestedScroll(...))`；页面滚动时大标题向中间缩小收起为居中标题（HyperFlow v0.6.8 同款）。
9. **悬浮胶囊 + 液态玻璃**：`FloatingBottomBar`（悬浮形态，可拖拽 + InteractiveHighlight 按压动效）+ `liquid/` 引擎
   （CombinedBackdrop 捕获页面内容折射）；`LiquidNavBar` 对齐 beta：badge、离底 28dp。
10. **悬浮胶囊底部避让（v0.5.12 同款）**：开启悬浮/液态时三 Tab 页面底部 `Spacer(96dp)`，内容可滚到胶囊上沿不遮挡。
11. **主题跟随系统（复刻 beta）**：设置页三态循环（亮 → 暗 → 跟随系统）；`ThemeController` 切换 + 系统栏联动 + SharedPreferences 持久化。
12. **设置页完全复刻 HyperFlow beta SettingsScreen**：GroupTitle（body2+半透明+padding 16/16/8）、Card 默认圆角、
    关于区自绘版本行（Medium 标题+副文本+右箭头）、页面 padding 12dp。**严禁自行改样式**（见第 12 节）。
13. **「外观」设置**：悬浮/液态开关（`navFloat` 状态驱动 bottomBar 形态与 bottomPad/smartInset）；外观气泡 = miuix `OverlaySpinnerPreference`。
21. **云端账号 + 同步（2026-10-24）**：设置页「账号」组（登录/注册弹窗，DemuAccount 邮箱验证码；已登录显示会员状态/激活会员/退出）+「云端同步」组（上传/下载课表按钮）；网络层 `CloudApi.kt`（HttpURLConnection 零依赖，503 自动重试 3 次）；认证=account.handemu.com JWT，业务=api.handemu.com Bearer JWT（v1.2.0 远程验证）。
14. **设备页**：连接状态卡片、刷新/测试连接/申请权限/打开手环应用、自动同步开关、同步按钮+进度文本。
15. **课程表页（按天列表式录入，替代点格子）**：
    - 单双周 TabRow（自动/强制单周/强制双周）+ 学期起始日设置（含"设为本周一/清除/应用"）；
    - 周一~周日切换 TabRow，每时段一行：左侧时段名+时间，右侧课程名输入框（行内直接打字自动保存）；
    - **点左侧时段行** → 编辑弹窗：课程名、**开始/结束时间（改完同步更新节次时间）**、教师、地点、单双周、删除；
    - 「节次时间」批量弹窗（增删节次/改名/改时间/一键高中模板）；
    - 「清空课程」确认。
16. **节次管理**：增删节次、自定义名称与时间、**高中作息模板一键应用**（早读+上午4节+午自习+下午4节+晚读+晚自习3）。
17. **多格式导入**（Importers.kt + 导入菜单）：JSON（本应用备份）/ ICS（WakeUp/超级课程表导出，INTERVAL=2 自动判单双周、推断学期起始日）/ WakeUp（5 段 JSON）/ CSES（YAML，奶酪课程表/ClassIsland 同款）。
18. **AB 周（单双周）**：学期起始日 → 当前教学周计算；`curWeek` + `curWeekType` 下发手环；具体周次课程按 `weeks` 过滤。
19. **教师 + 课程配色**：课程可填教师；手机端按课程名稳定配色（CourseColors，10 色板）。
20. **双端互联同步**：380B 分片 + 60ms 节流 + 失败自动重试 1 次（400ms）+ 看门狗 20s 可打断；自动同步开关（默认开）。

## 7. 已知踩坑与死路（不要再试）

- 本机构建安卓 APK：JDK 被还原 / /tmp 清空 / Gradle 守护进程锁 → 放弃，全走 CI
- SDK platform 包名是 `platforms;android-37.2`（写 `android-37` 报 Failed to find package）
- miuix 0.9.4 需要 **AGP ≥ 9.1**（当前 AGP 9.4.1 + Gradle 9.7.1 已验证可过）；旧 AGP 8.13.2 + miuix 0.9.3 组合已弃用
- upload-artifact 配额满 → 改用 gh release create/upload；`create` 不能用 `--clobber`（那是 upload 的参数）
- rpk glob 在 CI 中不匹配 → 用 `find . -type f -name '*.rpk' | head -1` 定位
- 小米运动健康新版（3.59.1）"关于→调试"入口已隐藏 → 用 AstroBox（astrobox.online）装 rpk
- 手环 9 不支持 `vibrator.start/stop`（仅 Xiaomi Watch S5 支持），只能用 `vibrator.vibrate({mode:'long'/'short'})`
- **液态玻璃/弹窗点击闪退（重点！）**：miuix 提层组件（OverlaySpinnerPreference 等）需要
  `LocalNavigationEventDispatcherOwner` 兜底，否则点击即崩（HyperFlow beta31 根治方案）。
  做法：`CompositionLocalProvider(LocalNavigationEventDispatcherOwner provides remember { ... 空 dispatcher ... })` 包住最外层 + 依赖 navigationevent 1.1.2。
- **Compose TextFieldState 文本修改**：`state.text` 是只读；用 `setTextAndPlaceCursorAtEnd("...")`（**顶层扩展函数必须显式 import**：`androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd`）。
- **Kotlin 顶层扩展 import 易漏**：`androidx.compose.ui.Alignment`、`androidx.compose.material.icons.Icons/Filled.KeyboardArrowRight`、
  `androidx.compose.ui.unit.DpSize`、`top.yukonga.miuix.kmp.basic.Icon`——漏一个就 `Unresolved reference`，CI 失败（已踩 3 次）。
- **miuix 控件紧凑化**（用户嫌"太大"）：
  - `TextField` 无 height 参数 → 用 `insideMargin = DpSize(12.dp, 4.dp)` + `textStyle = MiuixTheme.textStyles.body2`；
  - `TabRow` 有 `height: Dp` 参数（默认 42dp，可传 32.dp）；
  - `TextButton` 有 `insideMargin: PaddingValues` + `textStyle` 参数；`Button` minHeight 默认 40dp。
- **快应用图标**：192×192 即可；用户嫌方形整底图标装上"太大、不是圆形" → 做成透明背景 + 圆形内容占画布 70%。
- 手环空间不足装不上 → 清表盘/卸旧应用/重启手环

## 8. 后续可做 / 未完成（按优先级）

- [ ] **真机验收本轮改动**（用户尚未反馈）：大标题折叠动画、悬浮胶囊底部避让、课程编辑弹窗时间、课程表页紧凑化、圆形图标、液态玻璃是否还闪退、外观气泡
- [ ] 手环 audio 保活实测：若息屏提醒无效，探索替代保活方案或降级为前台提醒（老待办）
- [ ] 耗电实测：保活开启时一天多耗多少（估算 3-10%）
- [ ] 不同学校作息**自定义模板**：现有一键"高中模板"，可考虑多套模板（初中等）或模板管理
- [ ] 手环端 UI 更简洁化（用户提过想要简洁 UI，欢迎给方向）
- [ ] 安卓端"次日课程预告"通知、桌面小组件（Nexio 有）、WebDAV 云备份（需用户配置服务器）、OCR 识别课表

## 9. 接手后的标准工作流（供后续 AI 照做）

1. 先读本文档 → 再读 README.md → 再读要改动的文件本身（勿凭摘要假设内容）
2. 改双端协议时：`Schedule.kt`(Kotlin) ⇄ `schedule.js`(手环) ⇄ 本文档第 4 节，三处同步
3. 手环端改动 → `npm run build` 本地验证 → 更新 `release/` 副本
4. 安卓端改动 → 无法本地编译，直接提交推送等 CI（查询方式见第 5 节）
5. **涉及 UI 时先读 HyperFlow beta 源码对照**（第 12 节），逐行复刻，不要自由发挥
6. 每次功能完成 → 更新本文档 + README → 详细 commit message → push
7. 交付：rpk + 双 APK 通过 `present_files` 交付，产物链接同步写在对话里

## 10. 版本历史（commit 追溯）

- v1.0.0 初版：双端骨架 + 互联同步 + 蓝色图标 + CI 构建发布
- v1.0.0-2~4：图标/界面放大；同步体验（节流/重试/重组超时/自动同步）；多格式导入 + AB 周 + 教师 + 配色 + 离线提醒
- v1.0.0-5（10-17 晚）：手环端课程行只显示教师名；修复安卓编译错误 4 类
- 10-17~18 轮（commit 链 98a327c→dc252a6）：
  1. 依赖升级：AGP 9.4.1 + Gradle 9.7.1 + miuix 0.9.4 四件套（对齐 HyperFlow beta 官方构建栈）
  2. 安卓 Tab 重构：设备/课程表/设置 + MiuixIcons 图标
  3. 设置页完全复刻 HyperFlow beta SettingsScreen（去掉全部自定义样式）
  4. 悬浮胶囊 + 液态玻璃引擎（FloatingBottomBar + liquid/）
  5. 手环端设置页 + 打字编辑 + 快速选择
  6. 修复液态玻璃闪退：navigationevent 兜底（beta31 根治方案）
  7. 主题跟随系统复刻 beta：三态循环 + 系统栏联动 + 持久化
  8. LiquidNavBar 对齐 beta（badge/离底 28dp）
  9. Miuix 大标题 TopAppBar（Tab 名作标题，滚动折叠）+ 悬浮胶囊底部避让 96dp + 课程编辑弹窗可设时间
  10. 课程表页控件紧凑化（TabRow 32dp / TextField 内边距缩小 / 按钮小号）
  11. 快应用图标改圆形缩小（透明背景+内容占 70%）

## 11. 当前进度快照（2026-10-18 交接点）

**已完成并推送到 GitHub main，最新 HEAD = `dc252a6`，工作区干净，CI 双端最后一次 success**：
- Release v1.0.0 assets 均最新：`app-release.apk`（25220538B）/ `app-debug.apk`（32876883B）/ `com.schedule.demu.debug.1.0.0.rpk`（185200B，圆形图标）
- 本地 `release/` 已同步最新三件套

**下一个 AI 接手第一步**：
1. 读本文档第 12 节（HyperFlow 复刻参照）→ 按需读 HyperFlow beta 对应源码
2. 用户反馈待处理项见第 8 节第一行（真机验收），按用户反馈逐个修
3. 交付流程照第 9 节第 7 条

**已知待验证/未决（用户需实测反馈，或新 AI 继续做）**：
- 液态玻璃/外观气泡是否还有闪退（已按 beta 根治方案修，待真机确认）
- 大标题折叠、悬浮避让、弹窗时间、紧凑化、圆形图标效果（待真机确认）
- 离线提醒 audio 保活是否生效（老待办，未实测）

## 12. HyperFlow 复刻参照（安卓端 UI 的唯一蓝本）

> 用户反复强调："复刻得不像/太圆滑/你自己肯定改了"。**凡是 HyperFlow beta 里有的样式，一律照抄，不要自由发挥。**

- 参考仓库：`wjx2951874/HyperFlow`，分支 **beta**（本地旧路径 `/home/user/.doubao/agent_mode/workspace/.sessions/*/agents/*/hyperflow`，新环境直接 GitHub 拉 beta 分支）
- **大标题顶栏**（v0.6.8）：`MiuixScrollBehavior()` + `Scaffold(modifier = Modifier.nestedScroll(behavior.nestedScrollConnection))` + `TopAppBar(title=页面名, largeTitle=页面名, color=surface, titleColor/largeTitleColor=onSurface, scrollBehavior=behavior)`；标题 = Tab 名，软件名放设置页关于区。
- **悬浮胶囊避让**（v0.5.12）：`bottomPad = if (悬浮/液态) 96.dp else 0.dp`；页面滚动容器尾部 `Spacer(bottomPad)`；弹窗智能移位 `smartInset = if (悬浮) 88.dp else 20.dp`。
- **液态玻璃闪退根治**（beta31）：`LocalNavigationEventDispatcherOwner` 兜底空 dispatcher 包最外层 + navigationevent 1.1.2。
- **主题三态**：设置页点按循环 亮→暗→跟随系统；`ThemeController` + 系统栏联动 + 持久化。
- **LiquidNavBar**：离底 28dp、badge 徽标。
- **设置页**（SettingsScreen）：GroupTitle = `textStyles.body2` + onBackground 半透明 + padding 16/16/8；Card 用默认（不加大圆角）；页面 padding 12dp；关于区版本行 = 自绘 Row（Medium 标题 + 副文本 + 右箭头），不用 ArrowPreference 简化。
## 13. 云端后端 DemuCloud（2026-10-24 新增）

> 用户商业化规划：云端账号 + 付费解锁。已完成第一版部署，详见 `demu-cloud/DEMU-CLOUD.md`。

- **架构**：Cloudflare Workers + D1（免费、免备案）；API 地址 **https://api.handemu.com**（自定义域名，国内可访问；workers.dev 备用地址大陆被墙）
- **功能**：统一账号注册/登录（users 表，未来所有项目共用）、课表云端同步（VIP 专属）、激活码激活（10 个已生成，本地 `demu-cloud/activation_codes.txt`，已 gitignore）
- **已接入域名**：handemu.com（Spaceship 注册）NS 已切到 Cloudflare（dahlia/lloyd），zone active
- **待办**：① 爱发电自动验证（用户提供 user_id 后接入，激活码共存）；② 安卓端登录/同步/激活界面；③ 网页端（Cloudflare Pages + 本 API）
- **凭据**：Cloudflare API Token / Spaceship Key+Secret / 爱发电 token 均**不写入仓库**，见 DEMU-CLOUD.md 第 2 节（用户个人保管）
- **接入新项目**：其他项目复用 users 表（统一账号），各建业务表即可


### 2026-10-24 图标 v3 定稿（最终 = 方向 D）
- 6 方向候选（A 课表网格 / B 字母D内嵌课表条 / C 一行三格 / D 日历页 / E 模块字母D-生成出错弃 / F 时钟8点）→ 先选 A、用户纠正后**最终定 D（日历日程标）**；A 资产保留于 release/icon-v3/ 备查
- 抠图：mediakit-cli image remove-image-background --scene general（Logo 场景必须 general，human/product 适用人像/商品）
- 双端资源已替换：安卓 mipmap 10 个文件 + 手环 logo.png；RPK 已重建（band-app npm run build）
- 屏幕规格：手环9=192×490(DPR2.0)、手环10=212×520、手环11=212×520（官方 multi-screens 文档）；图标同一套自适应，UI 按 media-query 适配
- 待办：手环9Pro/10Pro 规格补查；安卓 adaptive icon（anydpi-v26）后续可选优化


### 2026-10-24 手环端 UI v2（参考 Var 简洁风 + 奶酪手环版，全部原创代码）
- 触发：用户嫌 v1 深橙原始风"太难看"，点名参考 Var课程表；调研得 Var(iOS)"优雅简洁+当前/下一节+进度条"、奶酪课程表手环版(vela快应用)"黑底白字+绿进度条大卡片"
- 设计差异化（避免"像谁"）：品牌蓝 #4C8DFF 主强调（与图标/安卓端一致，非奶酪橙绿）；课程色点 10 色板与手机端 CourseColors 同算法；纯深底 #0b0d12 + 20px 大圆角
- v2 内容：今日页=当前课大卡片(课程名44px+色点+状态"还剩N分钟"+绿色进度条) + 列表行带色点+当前课"上课中"绿胶囊高亮；本周页=星期胶囊(选中蓝底白字)+同款列表；设置页=Var式分组卡片(提醒/课表)
- 代码改动：common/schedule.js +courseProgress/remainMinutes/courseColor(hm2m) ；comm.css 全量重写；index.ux/week.ux/settings.ux 模板与逻辑更新
- 产物：release/band-preview/band-preview-v2.png（模拟预览）；RPK 已重建 build success


### 2026-10-24 双向同步 + 小米穿戴同步开关（最新）

> 用户需求：①手环端不再显示"已连接"提示（连接状态只在手机端设备页显示）；②手机端设置页加"小米穿戴同步"开关，关闭时导航只有「课程表/设置」，开启后导航中间出现「设备」Tab（课程表/设备/设置）；③双向同步：手机→手环（设备页"同步到手环"）+ 手环→手机（手环设置页"同步到手机"或手机设备页"请求手环上传课表"）；④云端同步排期在后（等 DemuCloud）。

- **手环端改动**：index.ux/week.ux 删除顶部连接状态行（connLabel/connClass 逻辑保留无害，互联收发仍工作）；settings.ux 课表组新增"同步到手机"行（点击分片上传本地课表）；index.ux/week.ux onMessage 新增 `req_up` 分支（手机端请求上传时自动上传）；common/schedule.js 新增公共函数 `uploadScheduleToPhone(conn, scheduleData, onStatus)`（协议 {t:'c',i,s,d}，380B/片、60ms 节流，方向为手环→手机）
- **手机端改动**：
  - `MainActivity.kt`：页面标识常量 `PAGE_COURSE=0 / PAGE_DEVICE=1 / PAGE_SETTINGS=2`；`selectedTab` 存页面 id；`pageOrder` 按 `wear_sync` 开关动态 = 开`[课程表,设备,设置]` / 关`[课程表,设置]`；TopAppBar 标题与两个 LiquidNavBar 的 selectedTabIndex 全部改走 pageOrder 显示索引；默认启动页从"设备"改为"课程表"；设置页新增「手环同步」组 = "小米穿戴同步" SwitchPreference（持久化 prefs `wear_sync`），关闭时若在设备页自动跳回课程表，开启时自动刷新设备；设备页新增"请求手环上传课表"按钮（pull() → sync.sendRequestUpload 发 {t:'req_up'}）
  - `BandSync.kt`：重构为**单一常驻监听 centralListener**（解决多 listener 互相覆盖问题）；统一分发 pong→sendPing 回调、ack→sendSchedule 回调、`c`→分片重组（chunkBuf 64 片上限）；新增 `setUploadCallback`（手机端接收手环上传的课表，重组出 {t:'schedule',data} 后回调）、`ensureListener()`（refreshNode 成功后自动注册）、`sendRequestUpload()`（发 {t:'req_up'}）；sendPing/sendSchedule 不再各自 addListener
  - 接收应用：`LaunchedEffect(Unit)` 注册 uploadCb → `Schedule.fromJson` → `save(autoPush=false)` → toast"已从手环同步课表"
- **新协议**：手机→手环 新增 {t:'req_up'}；手环→手机 新增 {t:'c',i,s,d} 分片上传（重组后等价 {t:'schedule',data}）
- **构建状态**：手环 RPK build success（本机）；安卓 APK 由 GitHub Actions CI 构建（push 后验证）
- **验证方式**：真机需 ①手环端装新 RPK；②手机设置开"小米穿戴同步"→ 中间出现"设备"；③设备页"同步到手环"→ 手环课表更新；④手环设置"同步到手机"或手机设备页"请求手环上传课表"→ 手机课表更新。云端同步待 DemuCloud 登录/激活界面就绪后接入


### 2026-10-24 手环端底部导航圆弧化（胶囊 Tab + 圆形设置按钮）
- 触发：用户指出"手环是圆弧屏，方形高亮条（border-bottom 横条）不搭"，并要求"设置与关于用小按钮"（参考奶酪课程表手环版底部圆形 i 图标进关于页，猜测是官方能力）
- 结论：Vela 快应用无需官方特殊组件，纯 CSS 即可实现——圆形按钮 = border-radius:50%（或固定宽高圆角），与星期胶囊同理（.day 早已用 border-radius:22px 通过编译）
- 改动：
  - comm.css：.tab 去掉 border-bottom 方形横条高亮，改为 height:44px + border-radius:22px，选中态 background-color:#4c8dff 蓝底胶囊 + 白字（active-text 由蓝改白）
  - 新增 .round-btn（46×46 圆钮，bg #141920）+ .dot（6×6 白/灰三点=更多图标）；在设置页时 .round-btn.active 蓝底白点
  - 三页模板：底部导航从「今日/本周/设置」三 Tab 改为「今日/本周」两胶囊 Tab + 右侧圆形小按钮进设置；index.ux 今日激活、week.ux 本周激活、settings.ux 圆钮激活
  - settings.ux 新增「关于」组：版本 v1.0.0 / 应用 Demu课程表·com.schedule.demu
- 产物：release/band-preview/render_v3.py 已更新 tabbar 绘制（胶囊+圆钮），渲染 band-preview-v3.png（三页并排）
- RPK 重建 build success；预览上传 https://aka.doubaocdn.com/s/eWAcsOW3fy


### 2026-10-24 手环端 v4：微风天气形态 + 时间流 + 长按编辑 + 系统时间选择（用户 4 点反馈）
- 触发：①"当前课别钉顶，自动滚到上面、列表可滑动"；②"小学初中高中没有教学周概念，我们这边大多单周（部分双周课程）"；③"课程加长按编辑，时间编辑用系统闹钟那种交互"；④"设置和关于弄得很小放下面（微风）"
- 逆向分析微风天气环9-V2.3.1.rpk（用户提供，var-analysis/breeze-rpk/）：manifest deviceTypeList=watch；页面 192×490 黑底；**无底部导航**，header 高 80px、内容 paddingBottom 50px；设置/关于是页面内小标签（tag 字号 14px、蓝灰底 rgba(66,130,181,0.2)、主蓝 #3382ff）；btn-wide 高 80px 圆角 70px；返回图标 Back.png 72×72（显示约 36px）；小时滚动区 120px；智能标签 smart-tag 35px 蓝30%底
- 官方能力确认（Vela 文档）：①通用事件支持 **longpress**（iot.mi.com/vela 组件通用事件）；②list 组件支持 **scrollTo({index})**（doc.quickapp.cn widgets/list）；③**picker type=time** 系统滚轮时间选择器（hour/minute 双列，change 返回 {hour,minute}，支持 selected-color/font-size 等样式）——即用户要的"闹钟式"时间交互，无需自绘
- 改动：
  - comm.css v3：.top 改 column（head-nav 今日|本周 小文字胶囊 26px/圆角18px/激活蓝字浅蓝底 + .date 20px 小字）；新增 .flow-list/.flow-row/.flow-dot/.flow-main/.flow-name/.flow-time/.flow-hot-tag（可滑动时间流行，当前课行 #16203a 高亮）；**删除整个 .tabbar/.tab/.round-btn/.dot**，新增 .mini-dock/.mini-btn（24×24 圆钮三点）/ .mdot；新增 .time-entry/.picker-row/.picker-col/.picker-cap（picker 宽80高180、selected-font-size 30px、蓝 20% 选中底）；新增 .top-row/.back-btn；新增 .about-card（应用名+小标签+描述+开发者，微风风格）
  - index.ux：头部换 head-nav 胶囊+日期；**删除 now-card 大卡片**，正文改 <list class="flow-list"> 时间流（for todayList），进入自动 $element('flowList').scrollTo({index: hotIndex}) 定位当前课（不钉顶）；行 @longpress 跳编辑页（router.push pages/edit params {dow,period}）；底部 mini-btn 进设置
  - week.ux：同款 head-nav+mini-btn；课程行 @longpress 跳编辑（params dow=selDow,period）；保留星期胶囊
  - edit.ux：onReady 读 router.getParams() 预选 dow/period，数据就绪自动打开对应节浮层；浮层改双视图——课程名视图（新增"时间 08:50-09:35 ›"入口行）/ 时间视图（两个系统 time picker 并排，onStartPicked/onEndPicked 补零，saveTime 写回 schedule.periods 全局生效）；底部 mini-dock = "返回"文字钮（router.back）+ 设置小圆钮
  - settings.ux：标题改"设置与关于"，顶部"‹ 返回"（goToday）；关于组改 about-card 小标签风格；底部 mini-btn active 点亮
- 周次模型结论（对应②）：中小学=无教学周概念，全学期循环 + 每周/单周/双周（AB周）已实现（course.week 0每周/1单/2双 + week_override）；大学才需要 startWeek/endWeek 周次范围（暂未加 UI，后续加高级项）
- 产物：RPK 重建 build success；release/band-preview/render_v4.py + band-preview-v4.png（四页：今日/本周/设置与关于/编辑浮层）；预览 https://aka.doubaocdn.com/s/VXzDoqKz0N


## 14. 交接快照（2026-10-24 18:40 交接点 · 最新）

> **新 AI 工具接手时从这里开始。** 阅读顺序：本节 → 第 1~13 节按需。本节是"此刻仓库状态 + 下一步做什么"。

### 仓库状态（全部已同步，工作区干净）
- 最新 HEAD：**`32831d3`**（main，v4.1 底部小文字入口），远程一致；CI 最新 run 构建中（手环端改动不涉及安卓代码，预计均通过）
- Release v1.0.0 assets：`app-release.apk` / `app-debug.apk` / `com.schedule.demu.debug.1.0.0.rpk`（RPK 为 v4 最新构建，~200KB）
- 本地 `release/` 同步：rpk + 双 APK + band-preview（v2/v3/v4 预览图）+ icon-v3（图标 D 资产）

### 本轮已完成（手环端 v4，全部 build success）
1. **时间流今日页**：删掉"当前课钉顶大卡片"，正文改为可滑动 list（`flow-list`），进入自动 `$element('flowList').scrollTo({index})` 滚到当前课位置，当前课行高亮 + 绿"上课中"
2. **导航重构（微风天气形态）**：底部大导航整条删除 → header「今日|本周」小文字胶囊（26px，选中蓝字+浅蓝底）+ 底部中央 24px 极小圆钮（三点图标）进"设置与关于"
3. **长按编辑**：今日/本周课程行 `@longpress` → `router.push pages/edit params{dow,period}`，edit 页自动定位并打开该节浮层
4. **系统时间选择**：edit 浮层双视图（课程名 / 时间），时间视图用官方 `<picker type="time">` 系统滚轮（小时+分钟双列，闹钟式），`saveTime` 写回 `schedule.periods` 全局生效
5. **设置与关于页**：标题"设置与关于"+「‹ 返回」；关于区改微风风格 about-card（应用名 + 小标签 `v1.0.0 · com.schedule.demu` + 描述 + 开发者行）；底部圆钮在设置页点亮（active）
6. **周次模型结论**：中小学无教学周，=全学期循环+每周/单/双周（AB 周，已实现 `course.week` + `week_override`）；大学需 `startWeek/endWeek` 周次范围（**未实现，见待办**）

### 真机验证步骤（装新 RPK 后逐项确认，手环 9 = AstroBox 安装）
1. 今日页：进入自动滚到当前课；列表可滑动；长按课程弹编辑浮层
2. 编辑浮层：点"时间 08:50-09:35 ›"→ 系统滚轮选择 → 确定后时段时间全局更新
3. 本周页：header 胶囊切换；长按课程编辑（预选正确星期）
4. 设置与关于：底部小圆钮进入；「‹ 返回」回今日页；关于卡片显示正常
5. 双向同步回归：手机"同步到手环" / 手环"同步到手机" 仍正常
6. 离线提醒回归：到点震动

### 下一步（按优先级）
- [ ] **真机验证 v4 并收集用户反馈**（用户基本不参与开发，反馈后逐条修）
- [ ] 大学课表模型：`startWeek/endWeek` 周次范围（每课可选"第N-N周 + 每周/单/双"），手机端编辑 UI + 手环过滤逻辑（中小学默认不显示该选项）
- [ ] 全学段向导：首次启动选学段（小学/初中/高中/大学）→ 对应作息模板与默认配置（用户已采纳，未实现）
- [ ] 安卓端"小米穿戴同步"开关真机联调（上一轮已实现，等真机）
- [ ] 手环 9Pro/10Pro 官方规格表补查（上架前）
- [x] 云端：DemuAccount（**account.handemu.com**，2026-10-24 已部署验收）+ 业务端 JWT 切换（v1.2.0）+ **安卓端登录/激活/云端同步已接入**（设置页「账号」「云端同步」组，CloudApi.kt）

### 用户硬约束（新 AI 必须遵守，违反会被打回）
- 安卓端 UI **逐行复刻 HyperFlow beta**（第 12 节），严禁自由发挥样式；用户偏好"原封不动抄"参考 UI
- 手环端 UI 参考微风天气 / 奶酪课程表手环版形态（小按钮、小标签、无大导航），**先分析再抄，别自创**
- 全程留痕：每次改动更新本文档 + README + 详细 commit message；用户可能随时换 AI 工具
- 交付：rpk/APK 用 present_files；图片（预览/图标）用 RichMediaCard
- GitHub 同一把 PAT 不轮换（第 2 节）；不写入仓库的凭据（Cloudflare/Spaceship/爱发电）问用户要，见 DEMU-CLOUD.md
- 用户是高中生（山东莒县一中高二），说话用简体中文、务实直接，不用客套


### 2026-10-24 手环端 v4.1：底部圆钮改小文字入口（用户反馈"按钮太大"）
- 触发：用户看 v4 预览后反馈"他们的按钮都是微微小的，你这个太大了，用的应该不是同一个东西（可能是系统源码）"
- **深度复查微风天气解包源码**（settings.jsc / index.jsc 字节码字符串提取）得出真实形态：
  - 微风**没有底部导航、没有三点圆钮**；首页底部是 **footer / footer-text 一行小文字**（约 14px、rgba(255,255,255,0.4)、居中）——这就是进设置/关于的入口
  - 首页头部是 `clickable-header`（一行小字 + arrow_right.png 50×50 显示约 25px 右箭头）进子页；Back.png 72×72 显示约 36px 返回
  - 设置页 = 纯列表（header-title/header-sub + item-label/item-desc + divider-wide + about-card/app-name/tag(14px, rgba(66,130,181,0.2))/tag-text/desc/developer）+ btn-wide(80px 高、rgba(51,130,255,0.15) 底、主蓝 #3382ff)；**无任何导航条**
- 改动：
  - comm.css：**删除 .mini-dock/.mini-btn/.mdot**（24px 三点圆钮），新增 `.footer`（高 40px 居中）+ `.footer-text`（**font-size:14px、color rgba(255,255,255,0.40)、letter-spacing:2px**）+ `.footer-text.on`（蓝色调 rgba(76,141,255,0.65)）；.mini-text-btn 字号同步改 14px（兼容保留）
  - index.ux / week.ux：底部圆钮 → `<text class="footer-text" @click="goSettings">设 置 与 关 于</text>`（页面内小文字入口）
  - settings.ux：底部改为版本小字 `<text class="footer-text on">v1.0.0 · com.schedule.demu</text>`（微风 hint 风格）
  - edit.ux：底部改为两个小文字「‹ 返 回」「设 置」
- 结论（重要，别再画按钮）：Vela 快应用页面上"设置与关于"的官方/主流做法 = **页面底部或头部一行 14px 级小文字/小图标**，不是大按钮也不是导航条；用户对"按钮太大"零容忍
- 产物：RPK 重建 build success；render_v4.py 更新底部绘制；预览 https://aka.doubaocdn.com/s/UXJLIRsHf2
## 15. 交接补充（2026-10-25 · 云端主线完成 + 悬浮修复 + Nexio 分析）

> 本会话（m_0cwRqwWGmDX 接管后）完成内容，最新 HEAD 见 git log。接手 AI 从这里继续。

### 云端商业化（已完成 ✅）
1. **DemuAccount 认证服务**（另一个工作区部署，本会话确认）：`account.handemu.com`，
   Worker `demu-auth` + D1 `demu-auth-db`；邮箱验证码注册/登录/用户名/找回密码/JWT；
   全量验收通过（见 demusteps/demu-auth-worker/ACCEPTANCE.md，源码在 `wjx2951874/DemuSteps` 仓库）。
   对外品牌名「Demu 账户」；邮件主题【Demu 账户】验证码。
2. **业务端 JWT 化**（本会话完成，v1.2.0）：`api.handemu.com` 认证切换为 DemuAccount JWT；
   **远程验证**（转发 account.handemu.com/api/auth/me，不持密钥）；/api/register、/api/login 保留透传；
   用户身份 = JWT sub 整数 user_id；demu-db 只留 schedules/codes/vip_status（users 表废弃不再读写）。
   全链路验收通过（me/激活/课表存取/vip）；测试账号已清理、激活码已还原。
3. **安卓端接入云端**（本会话完成）：设置页新增「账号」组（登录/注册弹窗、会员状态、激活会员、退出）
   +「云端同步」组（上传/从云端恢复课表）；网络层 `CloudApi.kt`（HttpURLConnection 零依赖，
   503 自动重试 3 次）；登录态持久化 prefs（cloud_token/email/username/nickname/vip）。
   CI 构建通过（commit 720aa62→3c95770 修 TextButton 参数）。
4. **悬浮胶囊点击切换修复**（commit 6eecddb）：根因=FloatingBottomBar 点击读异步动画
   targetValue，快速点击/重组时拿到旧值→错乱；修复=按下/拖动同步记录 intentIndex，
   松手直接用。**待用户真机确认**。
5. **503 诊断结论**：api.handemu.com 间歇 503 为 CF 免费版国内链路问题（请求未进 Worker 即超时），
   代码层无异常；App 端已用重试兜底。根治需换国内/香港服务器（用户已知悉，暂用 CF）。

### Nexio 分析（2026-10-25，设计借鉴方向，未实施）
- 参考：https://haozai000.github.io/NexioSchedule/（HaoZai000/NexioSchedule，**AGPL-3.0**，Kotlin，193★）
- 结论：Nexio 主界面=**周视图时间网格**（左侧时间轴+顶部星期日期+课程三行色块：课名/@教室/老师）
  + 底部 今日/课程表/我的 + 中央 FAB。我们主界面=按天列表，直观性差→用户嫌"烂"。
- **许可证红线**：AGPL-3.0，抄代码必须整体开源（含云端）；借鉴设计/布局/交互理念不触发。
- 分析产物：`release/nexio-analysis/nexio-vs-demu.html`（对比图，已入库）
- 待用户确认方向后实施：①周视图网格主界面（最大收益）②中央 FAB ③今日页拆分 ④后置：次日提醒/桌面小组件

### 交接注意
- 云端凭据（CF token / Spaceship / 爱发电 / DEMU_JWT_SECRET / SMTP）一律不入仓库，见 DEMU-CLOUD.md 第 2 节
- 手环端最新：v4.1（微风形态，底部 14px 小文字入口）；图标 v3 方向D 定稿；双向同步 + 穿戴同步开关
- 安卓端构建只能走 CI（本机 JDK 不可用）；TextButton 是 text:String 参数形式（无 content lambda）
- 用户硬约束不变：安卓端 UI 复刻 HyperFlow beta；手环端参考微风/奶酪；交付 rpk/apk 用 present_files、预览图用 RichMediaCard
### 课前提醒上岛（2026-10-25 完成 ✅，commit ca67d64/dbfc605）
- 结论：**上岛不需要小米许可**。Android 16 公开 API（Promoted Ongoing Notification）：
  `setShortCriticalText`（芯片/岛短文本）+ `setRequestPromotedOngoing(true)` + 权限 `POST_PROMOTED_NOTIFICATIONS`；
  HyperOS 3/4 系统自己渲染成超级岛，零 Shizuku/root/白名单依赖。
- 逸风工具箱逆向结论：走的就是这条路（targetSdk 37，无 miui 特权权限）；Shizuku 只用于 settings put 美化。
- 我们实现：`ClassReminder.kt`（通知+上岛反射调用+降级）、AlarmManager 5min 后台 + 前台 1min 精确、
  dow/单双周/具体周次判断、同日同节次去重、开机恢复；设置页「课前提醒」组「手机提醒（上岛）」开关 + 通知权限请求。
- 注意：`setShortCriticalText`/`setRequestPromotedOngoing` 用反射（编译零风险，运行时 API36+ 生效）。



## 16. 2026-11-27 · 手环端接手第一轮（修 3 个实际缺陷）

- **① 二次进入页面课表空白（最严重）**：手环 `storage` 里存的是 `JSON.stringify(schedule)` 字符串，
  但 `pages/index` / `pages/week` / `pages/edit` 的 `load()` 都直接 `normalizeSchedule(data)`，
  而 `normalizeSchedule` 只接受对象 → 从手机同步后当前页能显示，**一离开再回来就解析失败变空白**。
  已改为 `normalizeSchedule` 内部兼容字符串/对象（`typeof input === 'string'` 时先 `JSON.parse`），
  三页无需改动即修复；`app.ux` 原有 `JSON.parse(data)` 写法继续可用。
- **② 课程配色双端不一致**：手机端 `Schedule.kt` 已下发 `course.color`（用户自定义色，`#RRGGBB`），
  手环 `normalizeSchedule` 之前把 `color` 丢了，只能用课程名哈希取色。已保留 `color` 字段，
  今日/本周页取色改为 `c.color || courseColor(c.name)`；`stage`（学段）也保留备用。
- **③ 「上课中」胶囊压住时间**：今日页 `.flow-row` 一行塞了 星期标 + 时间 + 状态胶囊，
  192 设计宽度下溢出。改为右侧 `.flow-right` 纵向排列（时间在上、状态在下），不再互相遮挡。
- 顺带：没有教学周（中小学常见）时，副标题从「未设置教学周」改为显示「每周/单周/双周」；
  `app.ux` 不再一启动就开 audio 保活（先按提醒开关判断，关提醒=零后台）；提醒去重表按日期清空并带年份。
- **CI 状态**：GitHub Actions 两个 job 均在 2~3 秒内失败且无任何 step（runner 未分配），
  与代码无关（前几次提交同样失败）。本轮产物用本机 `npm run build` 出的 RPK 兜底：
  `release/Demu课程表-手环端-1.0.0-数据修复.rpk`（201KB，含上述修复）。


## 17. 2026-11-27 · 手环端 v5：卡片式首页 + 今日/明日课程表

用户需求：首页做成卡片——「上课中 / 接下来」，并能点课程表看今天或明天的详细课程。

### 页面结构
- **`pages/index`（首页，重写）**：顶部日期 + 周型（右上「本周 ›」进周视图）；
  - 主卡片 `.hero-card` 三态：`live` 上课中（课程名 34px + 时间 + 绿色进度条 + 还剩 N 分钟）、
    `next` 下一节（开始时间 + 还有 N 分钟）、`done` 今天已下课（预告明天第一节，跨周会 +1 周并翻转单双）；
  - 「接下来」两张小卡片（时间 + 课程名 + 节次，点任意卡片进今日详情）；
  - 「课程表」组：今日 / 明日两张入口卡（显示节数），分别进 `pages/day?day=today|tomorrow`；
  - 底部保留「设置与关于」小文字。
- **`pages/day/day.ux`（新增详情页）**：返回 + 标题「课程表」+ 今天/明天胶囊切换 + 日期行；
  `list` 渲染全部节次行：时间列（开始/结束）、课程色条、课程名 + 副行（节次名/单双周/教师，上课中显示绿色“上课中”）；
  长按行进 `pages/edit`（明天跨周时按目标星期传参）；列表可滚动，底部「长按课程可编辑」。
- `manifest.json` 注册 `pages/day`。

### 关键实现点
- 主卡片点击 → 今日详情；「接下来」卡片 → 今日详情；入口卡 → 对应日详情。
- 首页 30s 定时 `refresh()`（进页面启动、`onHide` 停止），进度条/倒计时自动走。
- 192 设计宽度下的排版约束（**教训：v4 预览用 2x 画布直接按大字号画，实际会挤压**）：
  卡片内宽 128、两列入口卡内宽 52；课程名按长度降字号（≥4 字 27px、≥5 字 21px；
  接下来卡 4~5 字 16px、更多 13px；详情行 4 字 18px、5 字+ 15px）；
  详情页 `list` 依赖 `.page { height: 100% }` + `flex: 1` 才能滚动。
- 预览脚本 `release/band-preview/render_v5.py`（按 192 设计单位绘制，带 OVERFLOW 自检）→ `band-preview-v5.png`（3 屏：上课中/下一节/课程表详情）。
