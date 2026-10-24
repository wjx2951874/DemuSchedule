/**
 * DemuCloud —— 统一账号云端后端（Cloudflare Workers + D1）
 * 账号统一：users 表全项目共用登录；激活/VIP 按项目隔离（vip_status 表）
 * 项目标识：Demu课程表 = 'demu'（默认）；其他项目接入时各建业务表 + 用 project 参数
 * 所有接口返回 JSON；CORS 全开（安卓 App 与网页都可调）
 */

const CORS = {
  'Access-Control-Allow-Origin': '*',
  'Access-Control-Allow-Methods': 'GET, POST, PUT, OPTIONS',
  'Access-Control-Allow-Headers': 'Content-Type, Authorization',
  'Cache-Control': 'no-store',
};

const TOKEN_TTL = 30 * 24 * 3600; // token 30 天有效
const PROJECTS = ['demu']; // 已注册的项目标识（接入新项目时在这里加，或直接传任意小写标识）

// ---------- 工具 ----------
const enc = new TextEncoder();

function hex(bytes) {
  return [...bytes].map((b) => b.toString(16).padStart(2, '0')).join('');
}
function fromHex(s) {
  const a = new Uint8Array(s.length / 2);
  for (let i = 0; i < a.length; i++) a[i] = parseInt(s.slice(i * 2, i * 2 + 2), 16);
  return a;
}
function randHex(n) {
  const a = new Uint8Array(n);
  crypto.getRandomValues(a);
  return hex(a);
}
async function hashPassword(password, salt) {
  const key = await crypto.subtle.importKey('raw', enc.encode(password), { name: 'PBKDF2' }, false, ['deriveBits']);
  const bits = await crypto.subtle.deriveBits(
    { name: 'PBKDF2', salt: fromHex(salt), iterations: 100000, hash: 'SHA-256' },
    key, 256
  );
  return hex(new Uint8Array(bits));
}
function json(data, status = 200) {
  return new Response(JSON.stringify(data), { status, headers: { ...CORS, 'Content-Type': 'application/json' } });
}
function ok(data) { return json({ ok: true, ...data }); }
function fail(message, status = 400) { return json({ ok: false, error: message }, status); }

async function readBody(request) {
  try { return await request.json(); } catch { return {}; }
}

// 从 Authorization: Bearer <token> 取用户
async function authUser(request, env) {
  const h = request.headers.get('Authorization') || '';
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : '';
  if (!token) return null;
  return await env.demu_db.prepare('SELECT * FROM users WHERE token = ?').bind(token).first();
}

// 校验项目标识：缺省 demu；只允许小写字母/数字/下划线
function projectOf(v) {
  const p = String(v || 'demu').trim().toLowerCase();
  return /^[a-z0-9_]{1,20}$/.test(p) ? p : 'demu';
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
  return { username: u.username, createdAt: u.created_at };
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
      // ---- 注册（users 表统一账号，全项目共用） ----
      if (path === '/api/register' && method === 'POST') {
        const b = await readBody(request);
        const username = String(b.username || '').trim();
        const password = String(b.password || '');
        if (!/^[a-zA-Z0-9_\u4e00-\u9fa5]{2,20}$/.test(username)) return fail('用户名需 2-20 位字母/数字/下划线/中文');
        if (password.length < 6) return fail('密码至少 6 位');
        const exist = await env.demu_db.prepare('SELECT id FROM users WHERE username = ?').bind(username).first();
        if (exist) return fail('用户名已存在', 409);
        const salt = randHex(16);
        const passHash = await hashPassword(password, salt);
        const id = randHex(16);
        // plan/plan_expire 为兼容遗留字段，实际 VIP 状态以 vip_status 表为准
        await env.demu_db.prepare(
          'INSERT INTO users (id, username, pass_hash, salt, plan, plan_expire, created_at) VALUES (?, ?, ?, ?, ?, 0, ?)'
        ).bind(id, username, passHash, salt, 'free', Math.floor(Date.now() / 1000)).run();
        return ok({ user: { username, createdAt: Math.floor(Date.now() / 1000) } });
      }

      // ---- 登录 ----
      if (path === '/api/login' && method === 'POST') {
        const b = await readBody(request);
        const user = await env.demu_db.prepare('SELECT * FROM users WHERE username = ?').bind(String(b.username || '').trim()).first();
        if (!user) return fail('用户名或密码错误', 401);
        const h = await hashPassword(String(b.password || ''), user.salt);
        if (h !== user.pass_hash) return fail('用户名或密码错误', 401);
        const token = randHex(32);
        const expire = Math.floor(Date.now() / 1000) + TOKEN_TTL;
        await env.demu_db.prepare('UPDATE users SET token = ?, token_expire = ? WHERE id = ?').bind(token, expire, user.id).run();
        return ok({ token, user: publicUser(user) });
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
        return ok({ project, user: { username: user.username }, vipExpire: expire });
      }

      // ---- 根路径 ----
      if (path === '/' || path === '/api') {
        return ok({
          service: 'DemuCloud', version: '1.1.0',
          note: '账号统一，激活/VIP 按项目隔离（project 参数，默认 demu）',
          endpoints: ['/api/register', '/api/login', '/api/me?project=', '/api/schedule', '/api/activate'],
        });
      }

      return fail('接口不存在', 404);
    } catch (e) {
      return fail('服务器错误: ' + e.message, 500);
    }
  },
};
