# Demu课程表

小米手环 9（Vela 快应用）课程表 + Android 同步端（Miuix 风格），双端通过小米官方
`@system.interconnect` / XMS Wearable SDK 通道实时同步课程表数据。

> 替代收费且无法写入数据的 VA2 课程表：手机端编辑课程表，一键同步到手环，手环离线也能查看今日/本周课程。
>
> **给接手开发/维护的 AI 或开发者**：先读 [`AI_ONBOARDING.md`](AI_ONBOARDING.md)，那里有全部关键事实、操作命令与踩坑记录。

## 目录结构

```
band9-schedule/
├── README.md                  # 本文档（对外说明）
├── AI_ONBOARDING.md           # AI 接续开发手册（唯一事实来源 + 交接说明）
├── .github/workflows/build.yml# CI：手环 rpk + 安卓 apk 双 job，产物发布到 GitHub Release
├── band-app/                  # 手环端 Vela 快应用（rpk）
│   └── src/
│       ├── app.ux             # 全局：后台保活（audio）+ 离线课前提醒（30s 轮询 + 震动）
│       ├── common/schedule.js # 数据协议校验 / 单双周过滤 / 当前节次计算
│       ├── common/silence.wav # 0.1s 静音音频（后台保活用）
│       ├── pages/index/       # 今日视图（当前节次卡片 + 列表 + 教学周/提醒开关）
│       ├── pages/week/        # 本周视图（星期选择 + 当日列表）
│       └── manifest.json      # package: com.schedule.demu
└── phone-app/                 # 安卓同步端（Kotlin + Compose + Miuix）
    └── app/src/main/java/com/schedule/demu/
        ├── MainActivity.kt    # Miuix UI（三 Tab：设备/课程表/设置 + 大标题顶栏 + 编辑弹窗）
        ├── Schedule.kt        # 课程表模型 + AbWeek 教学周计算 + CourseColors 配色 + 高中作息模板
        ├── Importers.kt       # WakeUp / CSES(YAML) / ICS 三格式导入器
        ├── BandSync.kt        # XMS Wearable SDK 封装（分片发送/心跳/ack）
        ├── FloatingBottomBar.kt  # 悬浮胶囊（可拖拽，液态/标准形态）
        ├── LiquidNavBar.kt       # 液态玻璃导航栏（对齐 HyperFlow beta）
        ├── liquid/               # 液态玻璃引擎（CombinedBackdrop / Lens / Vibrancy / InnerShadow）
        └── animation/            # 悬浮胶囊拖拽/按压动效
```

## 功能

- 手机端：**按天列表式录入**（选星期 → 每时段一行直接填课程名，自动保存；点左侧时段可补地点、**任课教师**、单双周）
- **多格式导入**：JSON（本应用备份）/ ICS（WakeUp、超级课程表等导出）/ WakeUp（备份/口令文件）/ CSES（奶酪课程表、ClassIsland）
  - ICS 支持 RRULE（FREQ=WEEKLY；INTERVAL=2 自动判单双周；BYDAY；COUNT/UNTIL），自动推断学期起始日
  - WakeUp/CSES 支持 weeks 周次列表（如 `1-5,7,9-11周`）与 odd/even 单双周
- **AB 周（单双周）**：设置学期起始日（建议周一）→ 自动计算当前教学周与单/双周型；可强制单周/双周
- **课程配色**：按课程名稳定分配颜色，手机端彩色标识 + 手环端同步显示
- **离线课前提醒（手环端）**：常驻后台，上课前 N 分钟（手机可调 0-60）手环自动震动，息屏也可用、无需带手机
  - 提醒开启时才启动后台保活；关闭提醒则完全零后台耗电（手环首页铃铛可一键开关）
- **时段名称 + 高中作息模板**：节次可自定义名称（早读/午自习/晚自习…）与时间；一键应用高中模板（早读+上午4节+午自习+下午4节+晚读+晚自习3 共 14 节）；换季作息只改时间、课程不丢
- 大课程表自动分片发送（≤380 字节/片，60ms 节流），手环端重组校验并 ack 回执，失败自动重试
- 连接状态检测、权限申请、一键打开手环端应用、自动同步开关
- 安卓端 **三 Tab**（设备 / 课程表 / 设置）：设置页复刻 HyperFlow——**主题跟随系统**（+深色开关）、**悬浮导航栏**、**液态玻璃**（悬浮胶囊折射页面内容）、课前提醒、关于（版本/作者/源码/开源许可）
- **云端账号（Demu 账户）**：设置页登录/注册（邮箱验证码）、激活码开通会员、课表**上传/下载云端备份**（handemu.com，VIP 上传免费下载）
- **课前提醒（上岛）**：手机端课前通知，Android 16+ 自动上岛（HyperOS 超级岛/各家灵动岛），低版本降级普通通知；**零许可成本**（标准 API，不需要 Shizuku/root/厂商白名单）
- 手环端 **卡片式首页**：上课中/下一节主卡片（课程名、时间、进度条、倒计时）+「接下来」列表 + 今日/明日课程入口
- 手环端 **今日/明日课程表**：首页点「今日/明日」进入详情页，完整节次列表、节次名/教师/单双周，长按可编辑
- 手环端 **设置页**：课前提醒开关、提前 1-60 分钟、单双周循环，全部**存手环本地**（不回推手机）
- 手环端 **打字编辑课程**：星期选择 + 每时段一行，快速选择已有课程名或 Vela 输入法直接打字

## 数据协议

手环与手机通过 interconnect 消息通道交换 JSON（UTF-8）：

| 方向 | 消息 | 说明 |
| --- | --- | --- |
| 手机 → 手环 | `{"t":"c","i":总片数,"s":序号,"d":"片段"}` | 课程表大包分片，手环按 s 重组 |
| 手机 → 手环 | `{"t":"ping"}` | 连通性测试 |
| 手环 → 手机 | `{"t":"ack","ok":true,"msg":"已保存"}` | 同步结果回执 |
| 手环 → 手机 | `{"t":"pong"}` | ping 应答 |

课程表本体（手环端以 key `schedule` 存入 storage，改动须同步 `AI_ONBOARDING.md` 第 4 节）：

```json
{
  "v": 1,
  "updatedAt": 1690000000000,
  "curWeekType": 1,
  "curWeek": 13,
  "semesterStart": "2026-02-23",
  "remind": { "enabled": true, "minutes": 5 },
  "periods": [{"id": 1, "start": "08:00", "end": "08:45", "name": "早读"}],
  "courses": [{"dow": 1, "period": 1, "name": "语文", "location": "A101", "week": 0, "weeks": null, "teacher": "王老师"}]
}
```

- `week` / `curWeekType`：`0`=每周，`1`=单周，`2`=双周（单周只显示 0/1，双周只显示 0/2）
- `weeks`：具体周次列表（来自导入，优先级高于 `week`）；`teacher`：任课教师
- `periods[].name`：时段名称（可选，如"早读""午自习"），空则手环/手机显示"第N节"
- `curWeek`：当前教学周（手机端按学期起始日算好下发）；`semesterStart`：学期起始日（周一锚点）
- `remind`：课前提醒配置；手环端另有本地覆盖开关 `remind_on`（'0' 关 / '1' 开，首页铃铛）

## 构建

> 安卓端统一走 GitHub Actions 云端构建（本机 JDK 环境不可用）；手环端可在本机验证。

### 手环端 rpk（本机可跑）

```bash
cd band-app
npm install          # 已装好 aiot-toolkit
npm run build        # aiot build，产出 .temp_band-app/dist/com.schedule.demu.debug.1.0.0.rpk
```

### 安卓端 apk（CI）

```bash
git add -A && git commit -m "说明性提交信息" && git push origin main
# CI 自动构建双端并把产物发布到 Release（见“下载构建产物”）
```

## 下载构建产物

GitHub Actions 每次推送都会自动构建双端，并把产物发布到 Release：

- Release 页面：https://github.com/wjx2951874/DemuSchedule/releases/tag/v1.0.0
- `com.schedule.demu.debug.1.0.0.rpk` — 手环端安装包
- `app-debug.apk` — 安卓调试版（含完整日志，推荐先用它）
- `app-release.apk` — 安卓正式版（体积更小）

## 安装到手环

> 新版小米运动健康（3.59.x）「调试」入口已隐藏，请改用 **AstroBox**（https://astrobox.online）扫码安装 rpk。

1. 手机安装小米运动健康 App 并配对手环 9
2. 打开 AstroBox 官网，扫码或按提示安装 `com.schedule.demu.debug.1.0.0.rpk`
3. 手机安装 `app-debug.apk`，打开 Demu课程表
4. 点「刷新设备」→「申请权限」（首次需在手环确认 DEVICE_MANAGER / NOTIFY）
5. 编辑课程（或导入）后点「同步到手环」，手环端即显示课程表

## 签名一致性（重要）

interconnect 自动建连的前提：**手环 rpk 与安卓 apk 的包名、签名完全一致**。

- 包名统一为 `com.schedule.demu`
- 共用 `phone-app/keystore/keystore.jks`（alias `handemu`，见 `keystore.properties`）
- 手环端 `band-app/sign/{debug,release}/*.pem` 由同一 keystore 导出
- 换电脑重新构建时，务必沿用本仓库内的 keystore，否则手环无法与手机互联

## 常见问题

- **提示未连接**：确认手环已配对、已安装 rpk、权限已授权；点「刷新设备」重试
- **同步失败：手环无响应**：确认手环端 Demu课程表处于前台，重试
- **导入失败**：JSON 需符合上述协议结构；ICS/WakeUp/CSES 见各导入器提示
- **手环显示「暂无课程数据」**：先手机同步一次；手环端 storage 持久保存，断连也能看
- **手环空间不足装不上**：删除不用的表盘/应用后重试，必要时重启手环
- **耗电**：离线提醒开启时后台有轻量保活（30s 轮询 + 静音音频），正常上课日建议开启、放学/假期用手环首页铃铛一键关闭，关闭后零后台耗电

## 手环端安装注意（图标问题根因，已实机验证）

覆盖安装同一个包名时，**桌面图标不会刷新**，会一直显示旧包里的图标——表现就是"图标比系统应用大一圈，怎么改都没用"。
1.0.14 实测：先 `卸载` 课程表，再装新包，图标立即变成正确大小。

- 装包前务必先卸载旧包（Vela Box / 运动健康 Debug → 卸载 → 安装新包）。
- 排查图标时不要靠改 PNG 尺寸反复试，先确认装的是新包。
- 图标画布以 96×96（手环9 逻辑宽度 96dp、DPR2，即 48dp@2x）为基准，圆形满幅、四角透明，与 Vela Box 一致。
