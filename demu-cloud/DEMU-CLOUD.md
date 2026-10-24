# DemuCloud —— 云端后端交接文档（DEMU-CLOUD）

> Demu课程表（及未来其他项目）的云端后端，基于 **Cloudflare Workers + D1** 部署，免费、免备案。
> 本文件是云端后端的唯一事实来源。接手先读本文件 + `AI_ONBOARDING.md`。

---

## 1. 现状（2026-10-24 交接点）

| 项 | 值 |
| --- | --- |
| 服务名 | `demu-cloud`（Cloudflare Worker） |
| API 地址 | **https://api.handemu.com**（自定义域名，国内可访问） |
| 备用地址 | https://demu-cloud.hdm2951874.workers.dev（workers.dev 域名大陆被墙，仅作备用） |
| 数据库 | Cloudflare D1 `demu-db`（id: `60a9902b-e489-4524-a233-3fd6837c2944`） |
| Cloudflare 账号 | Hdm2951874@gmail.com's Account（id: `f7ef343bb134c6856c799e81d43ca14d`） |
| 域名 | `handemu.com`（Spaceship 注册，NS 已切到 Cloudflare：dahlia/lloyd.ns.cloudflare.com，zone active） |
| 代码位置 | 仓库 `wjx2951874/DemuSchedule` → `demu-cloud/` |
| 部署方式 | `npx wrangler deploy`（需 CLOUDFLARE_API_TOKEN） |
| 激活码 | 10 个，**已写入线上 D1 `codes` 表**（本地 activation_codes.txt 不在工作区，以线上库为准）；查询：`npx wrangler d1 execute demu-db --remote --command "SELECT code FROM codes WHERE used_by IS NULL;"` |

### 账户与 VIP 设计（2026-10-24 用户拍板）

- **账号统一**：`users` 表是所有项目共用的登录体系（一个账号登 Demu / 刷步 / 未来任何 App）。
- **激活/VIP 按项目隔离**：Demu 的 VIP 不影响刷步，刷步的激活码只开通刷步——各项目独立定价（Demu 已定 2.5 元买断 VIP：免费全功能 + VIP=云端同步）。
- **实现方案（已实施代码，2026-10-24）**：
  1. ✅ 新增 `vip_status` 表：`(user_id, project, plan, plan_expire)` 复合主键（migration `0002_project_vip.sql`）；
  2. ✅ `codes` 表加 `project` 列（默认 `demu`，迁移已写好）；
  3. ✅ `/api/activate` 收 `project` 参数（默认 `demu`），校验激活码 project 匹配后写入 `vip_status`；
  4. ✅ `/api/me?project=xxx` 返回对应项目 VIP（不带 project 默认 `demu`）；
  5. ✅ `/api/schedule`（Demu 业务）检查 `vip_status` 中 `project='demu'` 的 VIP；
  6. ✅ `users.plan` 全局字段废弃（保留列兼容，实际状态以 vip_status 为准）。版本升至 1.1.0。
  ✅ **已部署（2026-10-24，Version 915ff65b）+ 端到端验证通过**：
     注册→登录→me?project=demu(vip:false)→me?project=steps(vip:false)→存课表 403→激活真实码→
     me?project=demu(vip:true)→存课表成功→取课表成功→项目隔离正确（steps 不受影响）。
     测试用户与激活码已清理释放（10 码全可用）。⚠️ 注意：api.handemu.com 有间歇性超时/503（CF 边缘波动，见第 5 节）。
- 项目标识约定：Demu课程表 = `demu`；刷步 = 待定（接入时用户给名字，建议英文小写）。

## 2. 凭据（⚠️ 敏感，勿写进仓库）

| 用途 | 位置/说明 |
| --- | --- |
| Cloudflare API Token | 用户提供（`cfat_` 开头，权限：Workers/D1/Pages/DNS 等）。部署用 `export CLOUDFLARE_API_TOKEN=...` |
| Spaceship API | Key=`jlXVlDzehdsIQlLvEbpk` + Secret=`VRRbcp0GrvnOZ8I0gw8WyAtpauX4Rok96yu4PgOYbwPFNm92DMUX6Ny4ebgTCrg4`（domains:write）。已用于把 handemu.com NS 切到 Cloudflare |
| 爱发电 API | token 用户已提供（未接入），**缺 user_id**：用户需在爱发电「开发者中心」提供 user_id 后接入 `/api/afdian` 自动验证 |
| GitHub PAT | 见 `AI_ONBOARDING.md` 第 2 节 |

## 3. API 文档（已部署，全部 JSON，CORS 全开）

| 接口 | 方法 | 说明 |
| --- | --- | --- |
| `/api` | GET | 服务信息（版本 1.1.0） |
| `/api/register` | POST | 注册 `{username, password}`（用户名 2-20 位字母/数字/下划线/中文；密码 ≥6 位） |
| `/api/login` | POST | 登录 `{username, password}` → `{token, user}`（token 30 天有效） |
| `/api/me?project=demu` | GET | `Authorization: Bearer <token>` → `{user, project, vip}`（vip=该项目是否会员；project 缺省 demu） |
| `/api/schedule` | GET | 取课表 `{data, updatedAt}`（Demu 业务表） |
| `/api/schedule` | PUT | 存课表 `{data}` —— **VIP 专属**（校验 project=demu），未激活返回 403「云端同步是会员功能」 |
| `/api/activate` | POST | 激活码激活 `{code, project?}` → 开通该项目 VIP（365 天/码；project 缺省 demu，激活码与项目必须匹配） |

- 认证：`Authorization: Bearer <token>`（登录返回）
- 密码：PBKDF2-SHA256（100k 迭代 + 16B salt），Workers 内置 Web Crypto 实现
- Token：随机 32B hex，存 `users.token`，30 天过期
- D1 表：`users`（统一账号，全项目共用）/ `schedules`（Demu 课表业务表）/ `codes`（激活码，带 project 列）/ **`vip_status`（按项目 VIP，复合主键 user_id+project）**

## 4. 部署与运维

```bash
cd demu-cloud
export CLOUDFLARE_API_TOKEN="<cfat token>"

# 建表/迁移（已应用过，幂等）
npx wrangler d1 migrations apply demu-db --remote

# 部署（含自定义域名 api.handemu.com，wrangler.toml routes 配置）
npx wrangler deploy

# 操作数据库
npx wrangler d1 execute demu-db --remote --command "SELECT * FROM users;"
```

⚠️ 注意：`wrangler d1 execute` 默认操作**本地**库，**必须加 `--remote`** 才操作线上。
⚠️ workers.dev 备用地址在**大陆直连不通**（被墙），一切以 `api.handemu.com` 为准。

## 4.5 认证体系切换（2026-10-24 v1.2.0，重要变更）

业务端 `api.handemu.com` 的**账号体系已切换到 DemuAccount**（`account.handemu.com`）：
- 注册/登录/找回密码/邮箱验证码 → 全部由 DemuAccount 承担；JWT 统一
- 业务端**不再持有密钥**，采用**远程验证**：请求带 `Authorization: Bearer <JWT>`，
  业务端转发 `account.handemu.com/api/auth/me` 验签，通过后取 `sub` 的 user_id 做业务
- `/api/register`、`/api/login` 保留为**透传代理**（转发 DemuAccount），老调用路径不变
- `users` 表（demu-db）不再读写；账号实体在 demu-auth-db；demu-db 只留 schedules/codes/vip_status
- 验收（2026-10-24）：me(Bearer JWT) 200 / 无 token 401 / 伪造 token 401 / activate 200(重复 400) /
  schedule PUT 200(GET 200)、vip 状态正确；测试账号已清理、激活码已还原
- 旧 hex-token 账号失效：切换前注册的测试账号无法再登录（安卓端尚未接云端，实际无存量用户，影响为零）

## 5. 待办（按优先级）

- [ ] **爱发电自动验证接入**：用户提供爱发电 `user_id` 后，在 `src/index.js` 加 `/api/afdian` 接口：
     调爱发电开放 API（query-sponsor/query-order，MD5 签名：`md5(user_id + params + ts + token)`，
     需 `nodejs_compat` flag 或自实现 MD5）验证用户赞助状态 → 自动开通 VIP。激活码保留为兜底。
- [ ] **激活码补充**：用完可在对话里让 AI 重新生成（SQL 插入 `codes` 表，365 天/码）。
- [ ] **域名稳定性观察**：刚才测试 `api.handemu.com` 有间歇性 503/超时（CF 边缘预热/国内链路波动），
     如持续不稳定：考虑给 Worker 套优选 IP / 增加重试；如用户换国内服务器则整体迁移（D1 导出 → Postgres）。
- [ ] **安卓端接入**：Demu课程表 App 加「登录 + 云端同步 + 激活」界面，调本 API。
- [ ] **网页端**：如需网页版后台/官网，用 Cloudflare Pages + 本 API（CORS 已全开）。

## 6. 已踩的坑

- workers.dev 域名大陆被墙 → 必须自定义域名（已解决：api.handemu.com）
- Spaceship API 需 **Key + Secret 两个值**（X-API-Key / X-API-Secret），单 key 401；正确配对
  Key=`jlXVlDzehdsIQlLvEbpk` + Secret=`VRRbcp0...`（用户最早给的 `zdGj7INmNep53WSWMycn` 是旧 key，无效）
- Spaceship 改 NS：`PUT /v1/domains/{domain}/nameservers`，body `{"provider":"custom","hosts":[...]}`，权限 domains:write，限流 5 次/域名/300s
- Cloudflare API 添加 zone 需带 `account.id`，否则报 1067
- wrangler d1 execute 默认 local，线上必须 `--remote`
- 用户嫌激活码麻烦、想要爱发电订单/赞助自动验证——接口设计时两种并存（第 5 节）
