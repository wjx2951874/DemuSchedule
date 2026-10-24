# 任务提示：DemuAccount（Demu 账户）独立认证服务

> **用途**：这份文档是给「另一个 AI 工作区」的独立任务提示。接手方没有本项目的对话记录，所有关键信息都在这里，照做即可。
> **发出方**：Demu 课程表工作区（只负责课程表业务，不参与本任务实施）。
> **产品名**：中文「Demu 账户」，英文「DemuAccount」。对外展示（邮件落款、登录页、接口文档）一律用 DemuAccount。

---

## 0. 一句话任务

把 DemuSteps 项目里现成的统一账户模块 `demu-auth`（邮箱验证码 + 密码登录 + JWT），**拎出来部署成独立的 Cloudflare Workers + D1 认证服务**，产品名 **DemuAccount（Demu 账户）**，供所有 Demu 项目（刷步、课程表、未来新项目）共用。接口契约与现实现**逐字保持一致**，不允许改字段名/路径/响应结构。**验证码邮件必须做成好看的 HTML 模板**（第 4 节有设计规范与现成模板）。

## 1. 现有代码在哪

- 项目根：`/home/user/Doubao/chats/38449097427006722/demusteps/`
- 认证包：`demu-auth/demu_auth/`（FastAPI + SQLAlchemy + SQLite）
  - `config.py` —— 全部配置项（JWT_SECRET/SMTP/验证码策略），从 `demu-steps/.env` 读
  - `models.py` —— `User` 表结构（users 表）
  - `security.py` —— PBKDF2 密码哈希 + JWT 签发/验签 + 账号脱敏
  - `verify.py` —— 注册验证码（生成/存储/校验/限流，进程内存）
  - `mailer.py` —— 阿里云企业邮箱 SMTP 发信（smtp.aliyun.com:465 SSL）
  - `router.py` —— `/api/auth/*` 全部接口（send-code / register / login / me）
  - `deps.py` —— 登录态依赖（Bearer JWT → user）
  - `database.py` —— SQLite 会话（新服务不要用 SQLite，改用 D1）
- 业务后端挂载示例：`backend/app/main.py` 第 10-11、37 行（`include_router(auth_router)`）
- 真实密钥：`demusteps/.env`（⚠️ 只读不写、不外传、不打印、不入仓库）

## 2. 必须逐字复刻的接口契约

统一前缀 `/api/auth`。所有响应 JSON；错误统一 `{"detail": "..."}`（FastAPI 默认格式，**保持这个字段名**）。

| 接口 | 请求 | 成功响应 | 错误 |
| --- | --- | --- | --- |
| `POST /api/auth/send-code` | `{"email"}` | `{"ok":true,"message":"验证码已发送..."}` | 409 已注册 / 429 频率限制 / 422 邮箱格式 / 502 发信失败 |
| `POST /api/auth/register` | `{"email","password","code","nickname"?}` | `{"token","email","nickname"}` | 409 已注册 / 400 验证码错误 / 422 |
| `POST /api/auth/login` | `{"email","password"}` | `{"token","email","nickname"}` | 401 邮箱或密码错误 / 403 账户禁用 |
| `GET /api/auth/me` | Bearer JWT | `{"id","email","nickname","email_verified","is_admin","created_at"}` | 401 未登录/过期/用户不存在 |

细节硬约束：
- 邮箱规范化：`strip().lower()`；格式校验正则 `^[^@\s]+@[^@\s]+\.[^@\s]+$`
- 密码：6-64 位（注册）；哈希 PBKDF2-SHA256，120000 迭代，存储格式 **必须** 为 `pbkdf2$120000$<b64 salt>$<b64 digest>`（旧库数据可直接迁移，无需重设密码）
- JWT：HS256；payload `{"iss":"demu-auth","sub":"<str(user_id)>","name":nickname,"iat":...,"exp":now+7天}`；secret 用 `DEMU_JWT_SECRET`（**所有 Demu 服务必须同一个值，token 才互信**）
- 验证码：6 位数字；10 分钟有效；最多错 5 次作废；同邮箱 60 秒内不可重发；每日上限 10 封（新服务可继续用进程内存存储，单实例够用；说明文档里注明"多实例需换共享存储"即可）
- 昵称：默认取邮箱 @ 前缀，最长 32 字符
- 注册即 `email_verified=True`（验证码通过即视为已验证）

## 3. 发信配置（SMTP）

- 阿里云企业邮箱：`smtp.aliyun.com:465`（SSL）
- 凭据从 `.env` 读：`DEMU_SMTP_HOST/PORT/USER/PASSWORD/FROM`
- ⚠️ **已知坑**：阿里云企业邮箱登录**必须用「客户端授权码」**，用登录密码会报 526 被拒（现有代码已踩过）。**拿不到授权码前，真实发信无法验证**——这是用户侧待办，不是你的实现缺陷；实现完成后用无效/有效凭据各测一次，记录结果。
- 邮件主题：`【DemuAccount】验证码`；落款 `DemuAccount（handemu.com）`

### 3.1 验证码邮件模板（必须好看，HTML 渲染）

要求：**品牌感 + 一眼看清验证码 + 手机上好读**。用邮件客户端兼容写法（table 布局 + 内联样式，**禁止 flex/grid/div 流式布局**，QQ/163/Outlook 会丢样式）。设计规范：

- 品牌色：蓝色系（主色 `#1E6FFF`，背景浅灰 `#F5F7FB`，正文深灰 `#1F2329`）
- 顶部品牌区：左侧蓝色圆点 Logo + 「DemuAccount」白字；下面主标题「验证您的邮箱」
- 中部卡片：6 位验证码**大号加粗**、逐个间隔（letter-spacing 8px）、品牌蓝色，一眼可读
- 说明行：验证码 10 分钟内有效、如非本人操作请忽略
- 底部落款：`DemuAccount · handemu.com`，小字灰色
- 宽 600px 居中，圆角 16px，手机上自动缩放（`@media` 仅作增强，基础必须不依赖媒体查询）

现成模板（直接照用，变量替换 `{{CODE}}`）：

```html
<table width="100%" cellpadding="0" cellspacing="0" style="background:#F5F7FB;padding:32px 16px;">
  <tr>
    <td align="center">
      <table width="600" cellpadding="0" cellspacing="0" style="max-width:600px;width:100%;">
        <!-- 品牌头 -->
        <tr>
          <td style="background:#1E6FFF;border-radius:16px 16px 0 0;padding:28px 32px 22px;">
            <span style="display:inline-block;width:14px;height:14px;border-radius:50%;background:#FFFFFF;vertical-align:middle;margin-right:8px;"></span>
            <span style="color:#FFFFFF;font-size:18px;font-weight:bold;vertical-align:middle;">DemuAccount</span>
          </td>
        </tr>
        <!-- 内容卡 -->
        <tr>
          <td style="background:#FFFFFF;border-radius:0 0 16px 16px;padding:36px 32px 40px;">
            <p style="margin:0 0 6px;color:#1F2329;font-size:22px;font-weight:bold;">验证您的邮箱</p>
            <p style="margin:0 0 28px;color:#86909C;font-size:14px;line-height:1.6;">您正在使用邮箱验证码登录 Demu 账户，请输入以下验证码完成验证：</p>
            <p style="margin:0 0 28px;color:#1E6FFF;font-size:36px;font-weight:bold;letter-spacing:8px;text-align:center;">{{CODE}}</p>
            <p style="margin:0 0 8px;color:#86909C;font-size:13px;line-height:1.6;text-align:center;">验证码 10 分钟内有效，如非本人操作请忽略本邮件。</p>
          </td>
        </tr>
        <!-- 页脚 -->
        <tr>
          <td style="padding:20px 32px;">
            <p style="margin:0;color:#B0B7C3;font-size:12px;text-align:center;">DemuAccount · handemu.com</p>
          </td>
        </tr>
      </table>
    </td>
  </tr>
</table>
```

实现要求：MIME 邮件同时带 `text/plain`（纯文本兜底）与 `text/html`（上面模板）两个 part；主题、模板文本均 UTF-8。

## 4. 部署要求（Cloudflare）

- Worker 名：`demu-auth`；入口：`src/index.js`（或 `worker.js`），纯 JS/TS，无第三方运行时依赖（邮件 SMTP 用 Workers 的 `connect()` TCP 能力手写 SMTP 客户端，或选国内可达的邮件 API，**必须保证国内 QQ/163 邮箱能收到**）
- 数据库：**新建 D1 `demu-auth-db`**（不要动 `demu-db`，那是课程表业务库）；表结构 `users` 严格照 `models.py`
- 自定义域名：`auth.handemu.com`（handemu.com 的 NS 已在 Cloudflare，直接加 custom domain）
- 环境变量/Secret：`DEMU_JWT_SECRET`（从 demusteps/.env 原样取值，保证与刷步后端一致）、`DEMU_SMTP_*`
- CORS：`*` 全开（网页端与 App 都要调）
- 部署命令：`npx wrangler d1 migrations apply demu-auth-db --remote` + `npx wrangler deploy`
- 老用户迁移：把 `demusteps/data/demu.db` 的 `users` 表导出导入 D1（password_hash 格式通用，直接搬）

## 5. 对接约定（Demu 课程表侧会这样调）

```
安卓端登录/注册  → POST https://auth.handemu.com/api/auth/*（拿 JWT）
业务 API         → https://api.handemu.com/api/me?project=demu、/api/schedule、/api/activate
                   （Authorization: Bearer <JWT>，由课程表业务端用同一 DEMU_JWT_SECRET 验签）
```

所以：**JWT 格式、users 表字段、接口路径必须与第 2 节逐字一致**，业务端只认 `sub` 里的 user_id（整数）。

## 6. 验收标准（完成后逐条 curl 验证）

1. `POST /api/auth/send-code` 正常邮箱 → 200（真实发信若未通，需记录"代码正确、SMTP 待授权码"）
2. 已注册邮箱再 send-code → 409
3. 60 秒内重复 send-code → 429
4. 错误邮箱格式 → 422
5. `POST /api/auth/register` 用正确验证码 → 200 且返回 token；用错误码 → 400；同一邮箱重复注册 → 409
6. 用返回的 token 调 `GET /api/auth/me` → 200 返回正确 user；伪造 token → 401
7. `POST /api/auth/login` 正确密码 → 200 新 token；错误密码 → 401
8. 用**刷步后端同款 JWT**（如果刷步已签发过）能通过 me → 证明跨项目互信

## 7. 交付物

1. 部署好的 `https://auth.handemu.com/api/auth/*`（可用状态，含验收 curl 记录）
2. 源码放 `wjx2951874/DemuSteps` 仓库（或用户指定新仓库），含：新 Worker 代码、D1 migration SQL、部署说明文档
3. 一份简短 README：接口清单 + 如何给第三个项目接入（3 步以内）

## 8. 敏感信息红线

- `.env`、`DEMU_JWT_SECRET`、SMTP 凭据、任何 token：**不写入代码/文档/日志/聊天，不打印**
- Cloudflare 凭据：用户提供，用完即弃
