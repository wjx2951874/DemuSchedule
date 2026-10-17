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

## 2. 关键事实（不可改，除非用户明确要求）

| 项 | 值 |
| --- | --- |
| 应用名 | Demu课程表 |
| 包名（双端一致，用户锁定） | `com.schedule.demu` |
| 版本 | 1.0.0 |
| GitHub 仓库 | `wjx2951874/DemuSchedule`（**private**，默认分支 `main`） |
| Release | v1.0.0（CI 自动发布，页面 https://github.com/wjx2951874/DemuSchedule/releases/tag/v1.0.0 ） |
| 签名（双端必须一致） | `phone-app/keystore/keystore.jks`，alias `handemu`，store/key 密码 `handemu2026`；`phone-app/keystore.properties` 引用同一 jks；手环端 `band-app/sign/{debug,release}/{private,certificate}.pem` 由同一 jks 导出（互联前提：包名+签名一致） |
| GitHub 访问 | 使用用户提供的 PAT（已存 `~/.git-credentials`；`gh` CLI 未登录；`GITHUB_TOKEN` 环境变量无效 401）。调用 GitHub REST 一律：`curl -H "Authorization: token $PAT" ...` |
| 本机 JDK | Java 11（apt JDK17 会被还原，**不要在本机跑 APK 构建**） |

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
│       │   ├── logo.png       # 192×192 圆角整底课表网格图标
│       │   └── silence.wav    # 0.1s 静音音频（后台保活用，audio.play 循环）
│       ├── pages/index/index.ux   # 今日视图：当前节次卡 + 今日列表 + 教学周/提醒开关行
│       ├── pages/week/week.ux     # 本周视图：星期选择 + 当日列表
│       └── style/comm.css     # 192 基准大字号样式
├── phone-app/                 # 安卓端
│   └── app/src/main/java/com/schedule/demu/
│       ├── MainActivity.kt    # Miuix UI：设备卡片/AB周/网格/导入导出/提醒/同步
│       ├── Schedule.kt        # 数据模型 + AbWeek（教学周计算）+ CourseColors（课程配色）
│       ├── Importers.kt       # WakeUp / CSES(YAML) / ICS 三个导入器
│       └── BandSync.kt        # XMS SDK 封装：连接/权限/ping/分片同步（节流+重试）
├── release/                   # 本地交付副本（rpk + debug/release apk + 图标）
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
  "periods": [ { "id": 1, "start": "08:00", "end": "08:45", "name": "早读" } ],  // name 可选：时段名称（早读/午自习/晚自习…），空则显示"第N节"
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

互联消息协议（手机 ⇄ 手环）：
- 手机→手环：`{"t":"ping"}` → 手环回 `{"t":"pong"}`
- 手机→手环：`{"t":"c","i":总片数,"s":序号,"d":片段}`（分片，CHUNK_MAX_BYTES=380）
- 手环重组完整后保存，回 `{"t":"ack","ok":true,"msg":"已保存"}`；失败 `{"t":"ack","ok":false,"msg":"原因"}`
- 手环端重组超时 3s（缺片立即 ack 失败，避免手机端干等 20s）

## 5. 构建与发布（一切走 CI，本机只验证手环端）

### 手环端本地构建（唯一可在本机跑的验证）
```bash
cd band9-schedule/band-app
npm run build          # 产物 .temp_band-app/dist/com.schedule.demu.debug.1.0.0.rpk 与 dist/ 同文件
```
注意：构建器要求 manifest `config.background.features` 里的接口**同时**出现在顶层 `features` 列表（否则报 missing feature）。

### 安卓端：只能靠 CI（本机 APK 构建是死路：apt JDK 会被还原、/tmp 周期清空、Gradle 锁）
```bash
cd band9-schedule
git add -A && git commit -m "描述性提交信息" && git push origin main
# CI 自动：sdkmanager platforms;android-37.2 + build-tools;36.0.0 → gradlew assembleDebug/Release → gh release upload
```
查询 CI 结果（PAT 见 ~/.git-credentials）：
```bash
PAT=$(grep -oP 'password=\K.*' ~/.git-credentials)
curl -s -H "Authorization: token $PAT" "https://api.github.com/repos/wjx2951874/DemuSchedule/actions/runs?per_page=1"
curl -s -H "Authorization: token $PAT" "https://api.github.com/repos/wjx2951874/DemuSchedule/actions/runs/{run_id}/jobs"
curl -s -H "Authorization: token $PAT" "https://api.github.com/repos/wjx2951874/DemuSchedule/releases/tags/v1.0.0"
```

### 构建栈关键值（安卓，勿乱动，2026-10-17 最终对齐 HyperFlow beta 官方栈）
AGP **9.4.1** / **AGP 内置 Kotlin（不用 org.jetbrains.kotlin.android 插件）** / compose plugin **2.4.20** / Gradle **9.7.1** wrapper（文件名 `gradle-9.7.1-bin.zip`）/ JDK **21** /
compileSdk 37 / minSdk **33**（miuix-blur 硬性要求 RuntimeShader）/ targetSdk 36 / miuix **0.9.4** 四件套（ui/preference/blur/icons）/
androidx compose **BOM 2025.06.01（= compose 1.8.x，HyperFlow beta 真机验证组合）** / activity-compose **1.9.3** / `gradle.properties` 有 `android.suppressUnsupportedCompileSdk=37` /
官方 SDK 本地 aar `app/libs/xms-wearable-lib_1.4_release.aar` / snakeyaml 2.3（CSES 解析）。
**教训**：曾误升 compose **1.12.0**（配 miuix-blur 0.9.4 运行时闪退，就是本次用户反馈的液态玻璃崩溃根因）→ 连带 AGP 9.1 → Gradle 9.3.1 连环。**正确组合是 compose 1.8.x + miuix 0.9.4（HyperFlow beta 原样）**，不要再升 compose 大版本。

## 6. 已实现的全部功能（每项都有对应文件）

1. **双端互联同步**：手机编辑 → JSON → 380B 分片 → 60ms 节流发送 → 手环重组校验 → storage 持久化 → ack。
   失败自动重试 1 次（400ms 后）；看门狗 20s 可打断。
2. **自动同步**：手机端"自动同步"开关（默认开），编辑/导入/切 AB 周后自动推送。
3. **多格式导入**（Importers.kt + MainActivity 导入菜单）：
   - JSON（本应用备份）
   - ICS（WakeUp/超级课程表导出；支持 VEVENT+RRULE，INTERVAL=2 自动判单双周，推断学期起始日）
   - WakeUp（5 段 JSON：节次时间/科目/排课，type 1=单 2=双）
   - CSES（YAML：subjects+schedules，weeks all/odd/even 或 "1-5,7-11周"；奶酪课程表/ClassIsland 同款）
4. **AB 周（单双周）**：学期起始日设置（格式 yyyy-MM-dd，建议周一）+ 自动/强制单周/强制双周；
   手机端算好 `curWeek` + `curWeekType` 下发；手环端显示"第13周·单/双"；具体周次课程按 `weeks` 过滤。
5. **离线课前提醒**（手环端，息屏可用）：`app.ux` 30s tick 检查 → 命中上课时间-提前分钟 → `vibrator.vibrate({mode:'long'})`；
   后台保活 = manifest `config.background.features:["system.audio"]` + `app.ux` 播放 `silence.wav` 循环；
   手环首页铃铛快捷开关（storage `remind_on` '0'/'1'，优先于课表 remind 配置）；手机端设置提前分钟 0-60。
   **省电设计：提醒关闭时（课表配置关 或 铃铛关）自动 stopKeepalive，零后台耗电；提醒开启才拉保活。**
   ⚠️ 已知不确定点：手环 9 无扬声器，audio 保活是否真能让应用息屏常驻**需用户实测**；若失效，提醒仅在手环端打开 App 时生效。
   ⚠️ 耗电预估（待实测）：30s 轮询≈可忽略；静音音频循环保活是主要开销（音频通路常驻），估计为关闭提醒时多耗 3-10% 电量/天；震动仅命中瞬间一次，可忽略。
6. **教师字段 + 课程配色**：课程可填教师；手机网格按课程名稳定配色（CourseColors，10 色板）；
   手环端课程行**只显示教师名**（用户 2026-10-17 要求：教室不显示，仅教师名；教室数据保留在协议与手机端，需要时加回）。
7. **同步体验改进**：分片节流 60ms、失败自动重试、手环端重组超时 3s 快速报错、自动同步开关、进度显示。
8. **按天列表式录入**（替代点格子，用户 2026-10-17 反馈点格子不好用）：星期 tab + 每时段一行，行内直接输课程名自动保存（`snapshotFlow` 监听 TextFieldState，逐键写盘但不逐键推送，失焦/切天触发自动同步）；点左侧时段打开教师/地点/单双周弹窗。
9. **时段名称 + 高中作息模板**：`Period.name` 可选字段（协议第 4 节），节次时间弹窗可改名称（早读/午自习/晚自习…）与时间；内置「应用高中模板」一键填入 早读+上午4节+午自习+下午4节+晚读+晚自习3（14 节，`Schedule.highSchoolTemplate()`，时间为常见默认值）；换季作息只改时间，课程按 period.id 关联不丢。
10. **手环端时段名显示**：`schedule.js` 新增 `periodName()`（name 优先，否则"第N节"），`dayCourses` 输出 `periodName`，index/week 页的节次列与当前节次卡显示时段名。
11. **安卓三 Tab 重构**（v1.0.1）：设备 / 课程表 / 设置；`DemuApp`(主题持久化) → `DemuShell`(Tab 壳) → `DeviceTab`/`ScheduleTab`/`SettingsTab`；Tab 图标 MiuixIcons Regular：SearchDevice/Months/Settings。
12. **设置页复刻 HyperFlow**（v1.0.1）：GroupTitle + Card + SwitchPreference/ArrowPreference 结构；主题组（跟随系统 + 深色开关）、界面组（悬浮导航栏开关 + 液态玻璃联动）、课前提醒组、关于组（版本/作者/查看源代码/开源许可）；**无调试组**（用户要求"调试就算了"）。
13. **悬浮胶囊 + 液态玻璃**（v1.0.1）：从 HyperFlow/InstallerX Revived 移植 `liquid/{Lens,Vibrancy,CombinedBackdrop,InnerShadow}.kt`、`animation/{DampedDragAnimation,InteractiveHighlight}.kt`、`util/DragGestureInspector.kt`、`FloatingBottomBar.kt`、`LiquidNavBar.kt`（GPL-3.0）；MainActivity 用 `rememberLayerBackdrop{drawRect(surface);drawContent()}` 录整页 → 内容区 `graphicsLayer{DemuScroll.tick} + layerBackdrop`（滚动重录）→ 悬浮胶囊放录制容器外 overlay；普通模式走 LiquidNavBar(floatEnabled=false)=Miuix NavigationBar。
14. **手环端设置页**（v1.0.1，简洁不用 Miuix）：tabbar 今日/本周/设置；课前提醒开关（`remind_on`）、提前 1-60 分钟步进（`remind_minutes` 本地覆盖手机）、周型循环（`week_override` ''/'1'/'2'，仅影响显示）、编辑课程入口；**全部存手环本地，不回推手机**（用户明确要求）。
15. **手环端打字编辑课程**（v1.0.1）：`pages/edit` 星期选择 + 每时段一行；点行弹浮层（当前课程名/自习、快速选择 chips=已有课程名去重、打字输入/清除/完成）；打字输入用第三方 Vela 输入法（`components/InputMethod/`，fywmjj/better-Vela-IME 拷入，底层 NEORUAA/Vela_input_method）。踩坑：`<import name="input-method">` 必须写在 `<template>` 外且 template 只 1 根元素；组件标签 kebab-case `input-method`；事件不能内联表达式（写函数）；缺 `system.device` feature 报 missing feature；`screentype="pill-shaped"` 匹配 designWidth 192 仅全键盘。

## 7. 已知踩坑与死路（不要再试）

- 本机构建安卓 APK：JDK 被还原 / /tmp 清空 / Gradle 守护进程锁 → 放弃，全走 CI
- SDK platform 包名是 `platforms;android-37.2`（写 `android-37` 报 Failed to find package）
- **compose 1.12.0 配 miuix-blur 0.9.4 → 开启液态玻璃运行时闪退**（用户 2026-10-17 反馈，HyperFlow 当年同坑）。正解：**compose 降到 BOM 2025.06.01（1.8.x），miuix 保持 0.9.4，AGP 9.4.1 + Gradle 9.7.1 + JDK 21**（HyperFlow beta 官方组合）。不要升 compose 大版本。
- upload-artifact 配额满 → 改用 gh release create/upload；`create` 不能用 `--clobber`（那是 upload 的参数）
- rpk glob 在 CI 中不匹配 → 用 `find . -type f -name '*.rpk' | head -1` 定位
- 小米运动健康新版（3.59.1）"关于→调试"入口已隐藏，连点版本号无效 → 用 AstroBox（astrobox.online）装 rpk
- 手环空间不足装不上 → 清表盘/卸旧应用/重启手环
- 手环 9 不支持 `vibrator.start/stop`（仅 Xiaomi Watch S5 支持），只能用 `vibrator.vibrate({mode:'long'/'short'})`
- Compose 1.11.4 `TextFieldState.text` 是**只读**（val CharSequence），`edit{}` 的 receiver TextFieldBuffer 里也**没有 text 属性**；
  修改文本用 `state.setTextAndPlaceCursorAtEnd("新文本")`（或 `edit { replace(0, length, 新文本) }`）。
  ⚠️ `setTextAndPlaceCursorAtEnd` 是**顶层扩展函数，必须显式 import**：`import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd`，否则报 Unresolved reference。
  写 `edit { text = ... }` 报 Unresolved 'text'、写 `edit { it.text = ... }` 报 Unresolved 'it'（block 是 receiver 形式且无参数）——都是错误写法。

## 8. 后续可做 / 未完成（按优先级）

- [ ] 手环 audio 保活实测：若息屏提醒无效，探索替代保活方案或降级为前台提醒
- [ ] 安卓端"次日课程预告"通知（手机端本地通知，可顺手实现）
- [ ] 桌面小组件（今日课程 App Widget，Nexio 有）
- [ ] WebDAV 云备份（需要用户配置服务器，先问用户再动）
- [ ] 拍照/OCR 识别课表（AiTimetableImportActivity 同款，工作量大，需评估 OCR 能力）
- [ ] 拾光课程表格式导入（小众，等用户提供样例）
- [ ] 教务系统一键导入（依赖学校适配，用户是高中生无教务系统，优先级极低）

## 9. 接手后的标准工作流（供后续 AI 照做）

1. 先读本文档 → 再读 README.md → 再读要改动的文件本身（勿凭摘要假设内容）
2. 改双端协议时：`Schedule.kt`(Kotlin) ⇄ `schedule.js`(手环) ⇄ 本文档第 4 节，三处同步
3. 手环端改动 → `npm run build` 本地验证 → 更新 `release/` 副本
4. 安卓端改动 → 无法本地编译，直接提交推送等 CI（查询方式见第 5 节）
5. 每次功能完成 → 更新本文档 + README → 详细 commit message → push
6. 交付：rpk + 双 APK 通过 `present_files` 交付，产物链接同步写在对话里

## 10. 版本历史（commit 追溯）

- v1.0.0 初版：双端骨架 + 互联同步 + 蓝色图标 + CI 构建发布
- v1.0.0-2：图标 192 圆角整底 + designWidth 192 界面放大
- v1.0.0-3：同步体验改进（节流/重试/重组超时/自动同步）
- v1.0.0-4：多格式导入（JSON/ICS/WakeUp/CSES）+ AB 周/学期起始日 + 教师字段 + 课程配色 + 离线课前提醒（后台保活）+ AI_ONBOARDING 文档
- v1.0.0-5（2026-10-17 当晚）：手环端课程行只显示教师名（用户要求去掉教室显示）；修复安卓编译错误 4 类（Calendar import / buttonColors / bg 类型 / TextFieldState API），CI 待验证
- v1.0.0-6（2026-10-17）：按天列表式录入替代点格子 + 时段名称（Period.name）+ 高中作息模板一键应用 + 手环端时段名显示；仓库改名 DemuSchedule
- v1.0.1（2026-10-17）：安卓三 Tab（设备/课程表/设置）+ 设置页复刻 HyperFlow（主题跟随系统/悬浮/液态玻璃/关于，无调试）+ 悬浮胶囊液态玻璃引擎（HyperFlow/InstallerX 移植）+ 手环端设置页（提醒/提前分钟/周型，存本地）+ 打字编辑课程（Vela 输入法）+ 快速选择；构建链升级 AGP 9.1 / Gradle 9.3.1 / compose 1.12 / miuix 0.9.4 / minSdk 33
- v1.0.1-fix（2026-10-17 当晚）：**液态玻璃闪退修复**（compose 1.12 → BOM 2025.06.01 1.8.x，对齐 HyperFlow beta 官方栈 AGP 9.4.1/Gradle 9.7.1/JDK 21）；**主题跟随系统复刻 beta**（深色模式 ArrowPreference 三态循环：跟随系统/浅色/深色 + enableEdgeToEdge 系统栏联动 + theme_mode 持久化修复）；LiquidNavBar 对齐 beta（badge/离底 28dp）

## 11. 当前进度快照（2026-10-17 22:45 UTC+8，换工具交接点）

**已完成并推送到 GitHub main（commit 链见第 10 节）**：
- **v1.0.1 全部功能已提交并通过 CI 双端 success**，最新 HEAD = `e5c3c2c`；GitHub Release v1.0.0 产物已由 CI 自动更新：
  `app-debug.apk` 32221319B / `app-release.apk` 24794350B / `com.schedule.demu.debug.1.0.0.rpk` 182007B（2026-10-17T14:36~41Z）
- 三件套已下载到本地 `release/` 并已 `present_files` 交付用户（交付链接见对话记录）
- 手环端本地构建仍可用：`cd band-app && npm run build`（产物 `.temp_band-app/dist/com.schedule.demu.debug.1.0.0.rpk`）

**下一个 AI 接手第一步（按顺序）**：
1. 若用户报告 v1.0.1 真机问题：按功能定位（安卓 Tab/设置/液态玻璃 → MainActivity.kt；手环设置/编辑 → band-app/src/pages/settings、edit）
2. 离线提醒真机验证：audio 保活息屏是否常驻震动、耗电实测（一直待用户反馈）
3. 文档已更新到 v1.0.1；后续每轮功能完成仍按第 9 节流程更新文档 + README + 推送

**已知待验证/未决（用户需要实测反馈，或新 AI 继续做）**：
- 离线提醒：audio 保活能否让手环息屏常驻并震动（真机验证）
- 耗电：保活开启时一天多耗多少（估算 3-10%，待实测）
- 可选后续功能：手机端次日课程预告通知、桌面小组件、WebDAV 云备份（需用户配置服务器后再做）
