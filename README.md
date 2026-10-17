# Demu课程表

小米手环 9（Vela 快应用）课程表 + Android 同步端（Miuix 风格），双端通过小米官方
`@system.interconnect` / XMS Wearable SDK 通道实时同步课程表数据。

> 替代收费且无法写入数据的 VA2 课程表：手机端编辑课程表，一键同步到手环，手环离线也能查看今日/本周课程。

## 目录结构

```
band9-schedule/
├── band-app/                 # 手环端 Vela 快应用（rpk）
│   ├── src/
│   │   ├── common/schedule.js   # 数据协议校验 / 单双周过滤 / 当前节次计算
│   │   ├── pages/index/         # 今日视图（当前节次卡片 + 课程列表）
│   │   ├── pages/week/          # 本周视图（星期选择 + 当日列表）
│   │   ├── style/comm.css       # 深色主题样式（designWidth 480，适配胶囊屏）
│   │   └── manifest.json        # package: com.schedule.demu
│   └── sign/                    # 与安卓端一致的签名（debug/release）
└── phone-app/                # 安卓同步端（Kotlin + Compose + Miuix）
    ├── app/src/main/java/com/schedule/demu/
    │   ├── MainActivity.kt      # MIUI X 风格界面（编辑/导入/导出/同步）
    │   ├── Schedule.kt          # 课程表模型 + 本地 JSON 存储
    │   └── BandSync.kt          # XMS Wearable SDK 封装（分片发送/心跳/ack）
    ├── app/libs/xms-wearable-lib_1.4_release.aar   # 官方 SDK
    └── keystore/keystore.jks    # 双端共用签名（alias: handemu）
```

## 功能

- 手机端：按星期×节次点格子编辑课程，支持课程名、地点、单双周标记
- 单双周设置：每周 / 单周 / 双周，一键切换并同步
- 节次时间自定义（默认 8 节，HH:MM 格式）
- JSON 导入 / 导出：可从其他课程表导出的 JSON 一键导入，也可导出备份
- 手环端：今日视图（当前节次卡片、今日课程列表）+ 本周视图（滑动选择星期）
- 大课程表自动分片发送（≤380 字节/片），手环端重组并 ack 回执
- 连接状态检测、权限申请、一键打开手环端应用

## 数据协议

手环与手机通过 interconnect 消息通道交换 JSON（UTF-8）：

| 方向 | 消息 | 说明 |
| --- | --- | --- |
| 手机 → 手环 | `{"t":"c","i":总片数,"s":序号,"d":"片段"}` | 课程表大包分片，手环按 s 重组 |
| 手机 → 手环 | `{"t":"ping"}` | 连通性测试 |
| 手环 → 手机 | `{"t":"ack","ok":true,"msg":"已保存"}` | 同步结果回执 |
| 手环 → 手机 | `{"t":"pong"}` | ping 应答 |

课程表本体（手环端以 key `schedule` 存入 storage）：

```json
{
  "v": 1,
  "updatedAt": 1690000000000,
  "curWeekType": 0,
  "periods": [{"id": 1, "start": "08:00", "end": "08:45"}],
  "courses": [{"dow": 1, "period": 1, "name": "语文", "location": "A101", "week": 0}]
}
```

`week` / `curWeekType`：`0`=每周，`1`=单周，`2`=双周（单周只显示 0/1，双周只显示 0/2）。

## 构建

### 手环端 rpk

```bash
cd band-app
npm install          # 已装好 aiot-toolkit
npm run build        # aiot build，产出 .temp_band-app/dist/com.schedule.demu.debug.1.0.0.rpk
```

### 安卓端 apk

需要 JDK 17 + Android SDK（platform 36 / build-tools 36）：

```bash
cd phone-app
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/sdk
./gradlew assembleDebug      # 或 assembleRelease
# 产物：app/build/outputs/apk/debug/app-debug.apk
```

## 下载构建产物

GitHub Actions 每次推送都会自动构建双端，并把产物发布到 Release：

- Release 页面：https://github.com/wjx2951874/demu-schedule/releases/tag/v1.0.0
- `com.schedule.demu.debug.1.0.0.rpk` — 手环端安装包
- `app-debug.apk` — 安卓调试版（含完整日志，推荐先用它）
- `app-release.apk` — 安卓正式版（体积更小）

## 安装到手环（官方接入通道）

入口在手机端「小米运动健康」App 里（官方文档路径：Mi Fitness → 我的 → 关于 → 调试 → 第三方应用）：

1. 手机安装小米运动健康 App 并配对手环 9
2. 打开小米运动健康 → 底部「我的」→「关于」→「调试」
   （部分版本「调试」是隐藏入口：在「关于」页连点版本号 5-7 次即可解锁）
3. 点「第三方应用」→「点击输入包名」输入：`com.schedule.demu`
4. 点「安装第三方应用」，选择 Release 里的 `com.schedule.demu.debug.1.0.0.rpk`，安装成功会弹 Toast 提示
5. 手机安装 `app-debug.apk`，打开 Demu课程表
6. 点「刷新设备」→「申请权限」（首次需在手环确认 DEVICE_MANAGER / NOTIFY）
7. 编辑课程后点「同步到手环」，手环端即显示课程表

## 签名一致性（重要）

interconnect 自动建连的前提：**手环 rpk 与安卓 apk 的包名、签名完全一致**。

- 包名统一为 `com.schedule.demu`
- 共用 `phone-app/keystore/keystore.jks`（alias `handemu`，见 `keystore.properties`）
- 手环端 `band-app/sign/{debug,release}/*.pem` 由同一 keystore 导出
- 换电脑重新构建时，务必沿用本仓库内的 keystore，否则手环无法与手机互联

## 常见问题

- **提示未连接**：确认手环已配对、已安装 rpk、权限已授权；点「刷新设备」重试
- **同步失败：手环无响应**：确认手环端 Demu课程表处于前台，重试
- **导入失败**：JSON 需符合上述协议结构（`v/periods/courses`）
- **手环显示「暂无课程数据」**：先手机同步一次；手环端 storage 持久保存，断连也能看
