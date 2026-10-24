/**
 * DemuCloud —— 统一账号云端后端 v1.2.0（JWT 认证版）
 *
 * 2026-10-24 改造：认证体系切换到 DemuAccount（account.handemu.com）
 *  - 账号/注册/登录/找回全部由 DemuAccount 认证服务承担（邮箱验证码 + 用户名 + JWT）
 *  - 本业务端不再管账号密码，只认 Authorization: Bearer <JWT>
 *  - JWT 验证方式：远程调用 account.handemu.com/api/auth/me（不持有密钥，安全红线）
 *  - 用户身份 = JWT sub 里的 user_id（整数），VIP/激活码/课表按 user_id 走 demu-db
 *  - 兼容：/api/register、/api/login 保留为透传代理（转发到 DemuAccount），老调用路径不变
 *
 * 表结构（demu-db）：
 *  - schedules(user_id INTEGER PRIMARY KEY, data TEXT, updated_at INTEGER)
 *  - codes(code TEXT PRIMARY KEY, project TEXT, days INTEGER, used_by INTEGER, used_at INTEGER)
 *  - vip_status(user_id INTEGER, project TEXT, plan TEXT, plan_expire INTEGER, PRIMARY KEY(user_id, project))
 *  - users 表不再读写（账号已在 demu-auth-db）
 */

const CORS = {
  'Access-Control-Allow-Origin': '*',
  'Access-Control-Allow-Methods': 'GET, POST, PUT, OPTIONS',
  'Access-Control-Allow-Headers': 'Content-Type, Authorization',
  'Cache-Control': 'no-store',
};

const AUTH_BASE = 'https://account.handemu.com'; // DemuAccount 认证服务
const PROJECTS = ['demu']; // 已注册的项目标识

const enc = new TextEncoder();

function json(data, status = 200) {
  return new Response(JSON.stringify(data), { status, headers: { ...CORS, 'Content-Type': 'application/json' } });
}
function ok(data) { return json({ ok: true, ...data }); }
function fail(message, status = 400) { return json({ ok: false, error: message }, status); }

async function readBody(request) {
  try { return await request.json(); } catch { return {}; }
}

// 校验项目标识：缺省 demu；只允许小写字母/数字/下划线
function projectOf(v) {
  const p = String(v || 'demu').trim().toLowerCase();
  return /^[a-z0-9_]{1,20}$/.test(p) ? p : 'demu';
}

// ---------- JWT 认证（远程验证，不持密钥） ----------
// 从 Authorization: Bearer <JWT> 解析 token，转发 DemuAccount /api/auth/me 验证
// 通过返回 { id, email, username, nickname }；失败返回 null
async function authUser(request, env) {
  const h = request.headers.get('Authorization') || '';
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : '';
  if (!token) return null;
  try {
    const r = await fetch(AUTH_BASE + '/api/auth/me', {
      method: 'GET',
      headers: { 'Authorization': 'Bearer ' + token },
    });
    if (!r.ok) return null;
    const u = await r.json();
    if (!u || typeof u.id !== 'number') return null;
    return { id: u.id, email: u.email || '', username: u.username || '', nickname: u.nickname || '' };
  } catch (e) {
    console.log('authUser remote verify failed:', e.message);
    return null;
  }
}

// 某项目是否 VIP（按项目隔离，查 vip_status 表）
async function vipOf(env, userId, project) {
  const row = await env.demu_db.prepare(
    'SELECT plan, plan_expire FROM vip_status WHERE user_id = ? AND project = ?'
  ).bind(userId, project).first();
  if (!row || row.plan !== 'vip' || !row.plan_expire) return false;
  return row.plan_expire > Math.floor(Date.now() / 1000);
}

function publicUser(u) {
  return { id: u.id, username: u.username, nickname: u.nickname, email: u.email };
}

// ---------- 路由 ----------
export default {
  async fetch(request, env) {
    if (request.method === 'OPTIONS') {
      return new Response(null, { status: 204, headers: CORS });
    }
    const url = new URL(request.url);
    const path = url.pathname;
    const method = request.method;

    try {
      // ---- 注册（透传 DemuAccount，兼容老路径） ----
      if (path === '/api/register' && method === 'POST') {
        const body = await request.text();
        const r = await fetch(AUTH_BASE + '/api/auth/register', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body,
        });
        const data = await r.json().catch(() => ({}));
        return json(data, r.status);
      }

      // ---- 登录（透传 DemuAccount） ----
      if (path === '/api/login' && method === 'POST') {
        const body = await request.text();
        const r = await fetch(AUTH_BASE + '/api/auth/login', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body,
        });
        const data = await r.json().catch(() => ({}));
        return json(data, r.status);
      }

      // ---- 当前用户/会员状态（按项目） ----
      if (path === '/api/me' && method === 'GET') {
        const user = await authUser(request, env);
        if (!user) return fail('未登录', 401);
        const project = projectOf(url.searchParams.get('project'));
        const vip = await vipOf(env, user.id, project);
        return ok({ user: publicUser(user), project, vip });
      }

      // ---- 课表：取（Demu 业务，固定 project=demu） ----
      if (path === '/api/schedule' && method === 'GET') {
        const user = await authUser(request, env);
        if (!user) return fail('未登录', 401);
        const row = await env.demu_db.prepare('SELECT data, updated_at FROM schedules WHERE user_id = ?').bind(user.id).first();
        if (!row) return ok({ data: null, updatedAt: 0 });
        let parsed = null;
        try { parsed = JSON.parse(row.data); } catch {}
        return ok({ data: parsed, updatedAt: row.updated_at });
      }

      // ---- 课表：存（VIP 专属，按项目校验） ----
      if (path === '/api/schedule' && method === 'PUT') {
        const user = await authUser(request, env);
        if (!user) return fail('未登录', 401);
        if (!(await vipOf(env, user.id, 'demu'))) return fail('云端同步是会员功能，请先激活会员', 403);
        const b = await readBody(request);
        if (b.data === undefined || b.data === null) return fail('缺少 data');
        const now = Math.floor(Date.now() / 1000);
        const text = typeof b.data === 'string' ? b.data : JSON.stringify(b.data);
        await env.demu_db.prepare(
          'INSERT INTO schedules (user_id, data, updated_at) VALUES (?, ?, ?) ON CONFLICT (user_id) DO UPDATE SET data = excluded.data, updated_at = excluded.updated_at'
        ).bind(user.id, text, now).run();
        return ok({ updatedAt: now });
      }

      // ---- 激活码激活（按项目） ----
      if (path === '/api/activate' && method === 'POST') {
        const user = await authUser(request, env);
        if (!user) return fail('未登录', 401);
        const b = await readBody(request);
        const project = projectOf(b.project);
        const code = String(b.code || '').trim().toUpperCase();
        const rec = await env.demu_db.prepare('SELECT * FROM codes WHERE code = ?').bind(code).first();
        if (!rec) return fail('激活码无效');
        if (rec.used_by) return fail('激活码已被使用');
        if (rec.project !== project) return fail('激活码与项目不匹配');
        const now = Math.floor(Date.now() / 1000);
        const cur = await env.demu_db.prepare(
          'SELECT plan_expire FROM vip_status WHERE user_id = ? AND project = ?'
        ).bind(user.id, project).first();
        const base = Math.max(now, cur?.plan_expire || 0);
        const expire = base + rec.days * 86400;
        await env.demu_db.prepare('UPDATE codes SET used_by = ?, used_at = ? WHERE code = ?').bind(user.id, now, code).run();
        await env.demu_db.prepare(
          'INSERT INTO vip_status (user_id, project, plan, plan_expire) VALUES (?, ?, ?, ?) ON CONFLICT (user_id, project) DO UPDATE SET plan = excluded.plan, plan_expire = excluded.plan_expire'
        ).bind(user.id, project, 'vip', expire).run();
        return ok({ project, user: publicUser(user), vipExpire: expire });
      }

      // ---- 根路径 ----
      if (path === '/' || path === '/api') {
        return ok({
          service: 'DemuCloud', version: '1.2.0',
          note: '认证走 DemuAccount（account.handemu.com，JWT）；激活/VIP 按项目隔离（project 参数，默认 demu）',
          auth: AUTH_BASE,
          endpoints: ['/api/register(透传)', '/api/login(透传)', '/api/me?project=', '/api/schedule', '/api/activate'],
        });
      }

      return fail('接口不存在', 404);
    } catch (e) {
      return fail('服务器错误: ' + e.message, 500);
    }
  },
};
