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
async function verifyUser(request, env) {
  const h = request.headers.get('Authorization') || '';
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : '';
  if (!token) return { unauth: true };
  try {
    // 认证服务偶发冷启动/抖动：重试一次；5xx 与网络错误一律报“不可用”，绝不当作未登录
    let r = null;
    for (let attempt = 0; attempt < 2; attempt++) {
      r = await fetch(AUTH_BASE + '/api/auth/me', {
        method: 'GET',
        headers: { 'Authorization': 'Bearer ' + token },
        signal: AbortSignal.timeout(10000),
      });
      if (r.status < 500) break;
    }
    if (r.status === 401 || r.status === 403) return { unauth: true };
    if (!r.ok) return { unavailable: true };
    const u = await r.json();
    if (!u || typeof u.id !== 'number') return { unauth: true };
    return { user: { id: u.id, email: u.email || '', username: u.username || '', nickname: u.nickname || '' } };
  } catch (e) {
    console.log('auth verify failed:', e && e.message);
    return { unavailable: true };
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


// ---------- 兑换码 / 管理后台 ----------
// 管理员校验：JWT → DemuAccount /api/auth/me，要求 is_admin=true
async function authAdmin(request, env) {
  const h = request.headers.get('Authorization') || '';
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : '';
  if (!token) return { error: fail('未登录', 401) };
  try {
    // 认证服务偶发冷启动超时，重试一次；只有真正 401 才算登录过期，5xx/网络错误不能踢人下线
    let r = null;
    for (let attempt = 0; attempt < 2; attempt++) {
      r = await fetch(AUTH_BASE + '/api/auth/me', {
        headers: { Authorization: 'Bearer ' + token },
        signal: AbortSignal.timeout(10000),
      });
      if (r.status < 500) break;
    }
    if (r.status === 401) return { error: fail('登录已过期，请重新登录', 401) };
    if (r.status === 403) return { error: fail('账户权限不足', 403) };
    if (!r.ok) return { error: fail('认证服务暂时不可用（HTTP ' + r.status + '），请稍后再试', 502) };
    const me = await r.json();
    if (!me || me.is_admin !== true) return { error: fail('需要管理员权限', 403) };
    return { user: { id: me.id, email: me.email || '', username: me.username || '', nickname: me.nickname || '' } };
  } catch (e) {
    return { error: fail('认证服务暂时不可用（' + (e && e.message ? e.message : '网络异常') + '），请稍后再试', 502) };
  }
}

const CODE_ALPHABET = 'ABCDEFGHJKLMNPQRSTUVWXYZ23456789'; // 去掉易混的 O/0/I/1
function genCode() {
  const pick = (n) => {
    const a = new Uint8Array(n);
    crypto.getRandomValues(a);
    let out = '';
    for (let i = 0; i < n; i++) out += CODE_ALPHABET[a[i] % CODE_ALPHABET.length];
    return out;
  };
  return 'DEMU-' + pick(4) + '-' + pick(4);
}

// 一次性兑换：校验码 → 叠加会员时长 → 标记已用（一个码只能成功一次）
async function redeemCode(env, user, rawCode, project) {
  const code = String(rawCode || '').trim().toUpperCase().replace(/\s+/g, '');
  if (!code) return { error: '请输入兑换码' };
  const rec = await env.demu_db.prepare('SELECT * FROM codes WHERE code = ?').bind(code).first();
  if (!rec) return { error: '兑换码无效' };
  if (rec.disabled) return { error: '兑换码已作废' };
  if (rec.used_by) return { error: '兑换码已被使用' };
  if (rec.project && rec.project !== project) return { error: '兑换码与项目不匹配' };
  const now = Math.floor(Date.now() / 1000);
  const cur = await env.demu_db.prepare(
    'SELECT plan_expire FROM vip_status WHERE user_id = ? AND project = ?'
  ).bind(user.id, project).first();
  const base = Math.max(now, cur && cur.plan_expire ? cur.plan_expire : 0);
  const expire = base + (rec.days || 365) * 86400;
  // 先落 used_by 再改会员：用条件更新保证并发下同一个码只有一次成功
  const upd = await env.demu_db.prepare(
    'UPDATE codes SET used_by = ?, used_at = ? WHERE code = ? AND used_by IS NULL AND disabled = 0'
  ).bind(user.id, now, code).run();
  if (!upd.meta || upd.meta.changes !== 1) return { error: '兑换码已被使用' };
  await env.demu_db.prepare(
    'INSERT INTO vip_status (user_id, project, plan, plan_expire) VALUES (?, ?, ?, ?) ON CONFLICT (user_id, project) DO UPDATE SET plan = excluded.plan, plan_expire = excluded.plan_expire'
  ).bind(user.id, project, 'vip', expire).run();
  return { expire, days: rec.days || 365, code };
}


// ---------- 管理后台单页（/admin） ----------
const ADMIN_HTML = `<!doctype html>
<html lang="zh-CN"><head>
<meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Demu 管理后台</title>
<style>
:root{--primary:#3482ff;--bg:#f5f5f7;--card:#fff;--text:#1a1a1a;--sub:#8a8a8f;--line:#ececef;--danger:#e5484d}
*{box-sizing:border-box;-webkit-tap-highlight-color:transparent}
body{margin:0;background:var(--bg);color:var(--text);font:15px/1.5 -apple-system,"PingFang SC","Microsoft YaHei",sans-serif}
.wrap{max-width:760px;margin:0 auto;padding:24px 16px 48px}
h1{font-size:26px;font-weight:700;margin:8px 0 4px}
.sub{color:var(--sub);font-size:13px;margin-bottom:20px}
.card{background:var(--card);border-radius:22px;padding:18px 18px;margin-bottom:14px;box-shadow:0 1px 3px rgba(0,0,0,.04)}
.row{display:flex;gap:10px;flex-wrap:wrap}
label{display:block;font-size:13px;color:var(--sub);margin:0 0 6px}
input,select{width:100%;height:44px;border:1px solid var(--line);border-radius:14px;background:#fafafa;padding:0 14px;font-size:15px;color:var(--text);outline:none}
input:focus,select:focus{border-color:var(--primary);background:#fff}
.btn{height:44px;padding:0 20px;border:0;border-radius:14px;background:var(--primary);color:#fff;font-size:15px;font-weight:600}
.btn.ghost{background:#f0f0f3;color:var(--text)}
.btn.small{height:34px;padding:0 12px;font-size:13px;border-radius:10px}
.btn.danger{background:#fdeaea;color:var(--danger)}
.stats{display:flex;gap:10px;flex-wrap:wrap}
.stat{flex:1 1 120px;background:#fff;border-radius:16px;padding:12px 14px}
.stat b{display:block;font-size:22px}
.stat span{font-size:12px;color:var(--sub)}
.tabs{display:flex;gap:8px;margin:4px 0 14px}
.tab{padding:6px 14px;border-radius:10px;background:#f0f0f3;font-size:13px;color:var(--sub)}
.tab.on{background:var(--primary);color:#fff}
.item{display:flex;align-items:center;gap:10px;padding:12px 0;border-bottom:1px solid var(--line)}
.item:last-child{border-bottom:0}
.code{font-family:ui-monospace,Menlo,monospace;font-size:15px;font-weight:600;letter-spacing:.5px}
.tag{font-size:11px;padding:2px 8px;border-radius:8px;background:#eef6ff;color:var(--primary)}
.tag.used{background:#f0f0f3;color:var(--sub)}
.tag.dis{background:#fdeaea;color:var(--danger)}
.meta{font-size:12px;color:var(--sub)}
.hint{font-size:13px;color:var(--sub);margin-top:8px}
.hide{display:none}
#toast{position:fixed;left:50%;bottom:32px;transform:translateX(-50%);background:rgba(0,0,0,.82);color:#fff;padding:10px 16px;border-radius:12px;font-size:13px;opacity:0;transition:.2s;pointer-events:none}
#toast.on{opacity:1}
</style></head><body>
<div class="wrap">
  <h1>Demu 管理后台</h1>
  <div class="sub">一次性兑换码 · 生成 / 作废 / 使用记录</div>

  <div id="login" class="card">
    <label>管理员邮箱</label>
    <input id="email" type="email" placeholder="you@example.com" autocomplete="username">
    <div style="height:10px"></div>
    <label>密码</label>
    <input id="pwd" type="password" placeholder="账户密码" autocomplete="current-password">
    <div style="height:14px"></div>
    <button class="btn" onclick="login()" style="width:100%">登录</button>
    <div class="hint">需 Demu 账户且 is_admin = 1；登录拿到的 JWT 只存在本机 localStorage。</div>
  </div>

  <div id="panel" class="hide">
    <div class="card">
      <div class="stats" id="stats"></div>
      <div style="height:12px"></div>
      <div class="row">
        <select id="status" onchange="loadCodes()" style="flex:1">
          <option value="all">全部</option><option value="unused">未使用</option>
          <option value="used">已使用</option><option value="disabled">已作废</option>
        </select>
        <button class="btn ghost" onclick="logout()">退出</button>
      </div>
    </div>

    <div class="card">
      <label>生成兑换码</label>
      <div class="row">
        <input id="count" type="number" min="1" max="200" value="5" style="flex:1" placeholder="数量">
        <input id="days" type="number" min="1" max="3650" value="365" style="flex:1" placeholder="天数">
      </div>
      <div style="height:10px"></div>
      <input id="note" placeholder="备注（可选，如：双十一 5 个）">
      <div style="height:12px"></div>
      <button class="btn" onclick="gen()" style="width:100%">生成</button>
      <div class="hint">格式 DEMU-XXXX-XXXX；一码一用，兑换后立即绑定使用者。</div>
    </div>

    <div class="card">
      <div class="tabs">
        <div class="tab on" id="t-all" onclick="setTab('all')">列表</div>
        <div class="tab" id="t-unused" onclick="setTab('unused')">未使用</div>
        <div class="tab" id="t-used" onclick="setTab('used')">已使用</div>
      </div>
      <div id="list"></div>
    </div>
  </div>
</div>
<div id="toast"></div>
<script>
var TOKEN_KEY='demu_admin_token';
function toast(t){var e=document.getElementById('toast');e.textContent=t;e.classList.add('on');setTimeout(function(){e.classList.remove('on')},1800);}
function tk(){return localStorage.getItem(TOKEN_KEY)||'';}
function api(path,opt){opt=opt||{};opt.headers=Object.assign({'Content-Type':'application/json','Authorization':'Bearer '+tk()},opt.headers||{});return fetch(path,opt).then(function(r){return r.json().then(function(j){if(!r.ok||j.ok===false){throw new Error((j&&(j.detail||j.error))||('HTTP '+r.status));}return j;});});}
function login(){
  var email=document.getElementById('email').value.trim();
  var pwd=document.getElementById('pwd').value;
  if(!email||!pwd){toast('请填写邮箱和密码');return;}
  fetch('/api/login',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({email:email,password:pwd})})
    .then(function(r){return r.json().then(function(j){if(!r.ok){throw new Error(j.detail||j.error||('HTTP '+r.status));}return j;});})
    .then(function(j){localStorage.setItem(TOKEN_KEY,j.token);toast('登录成功');enter();})
    .catch(function(e){toast('登录失败：'+e.message);});
}
function logout(){localStorage.removeItem(TOKEN_KEY);document.getElementById('panel').classList.add('hide');document.getElementById('login').classList.remove('hide');}
function enter(){document.getElementById('login').classList.add('hide');document.getElementById('panel').classList.remove('hide');refresh();}
function refresh(){loadStats();loadCodes();}
function loadStats(){
  api('/api/admin/overview').then(function(j){
    document.getElementById('stats').innerHTML=
      '<div class="stat"><b>'+j.total+'</b><span>总数</span></div>'+
      '<div class="stat"><b>'+j.unused+'</b><span>未使用</span></div>'+
      '<div class="stat"><b>'+j.used+'</b><span>已使用</span></div>'+
      '<div class="stat"><b>'+j.disabled+'</b><span>已作废</span></div>';
  }).catch(function(e){toast(e.message);});
}
function setTab(s){document.getElementById('status').value=s;['all','unused','used'].forEach(function(k){var el=document.getElementById('t-'+k);if(el)el.className='tab'+(k===s?' on':'');});loadCodes();}
function loadCodes(){
  var st=document.getElementById('status').value;
  api('/api/admin/codes?status='+st+'&limit=100').then(function(j){
    if(!j.codes.length){document.getElementById('list').innerHTML='<div class="meta">暂无兑换码</div>';return;}
    document.getElementById('list').innerHTML=j.codes.map(function(c){
      var tag=c.used_by?'<span class="tag used">已用</span>':(c.disabled?'<span class="tag dis">作废</span>':'<span class="tag">可用</span>');
      var meta=c.days+' 天'+(c.note?(' · '+c.note):'')+(c.used_by?(' · 用户 '+c.used_by):'');
      var act=c.used_by?'':'<button class="btn small '+(c.disabled?'ghost':'danger')+'" onclick="'+(c.disabled?'restore':'drop')+'(\''+c.code+'\')">'+(c.disabled?'恢复':'作废')+'</button>';
      return '<div class="item"><div style="flex:1"><div class="code">'+c.code+'</div><div class="meta">'+meta+'</div></div>'+tag+act+'</div>';
    }).join('');
  }).catch(function(e){toast(e.message);});
}
function gen(){
  var count=Number(document.getElementById('count').value||1);
  var days=Number(document.getElementById('days').value||365);
  var note=document.getElementById('note').value.trim();
  api('/api/admin/codes',{method:'POST',body:JSON.stringify({count:count,days:days,note:note})})
    .then(function(j){toast('已生成 '+j.created+' 个');refresh();})
    .catch(function(e){toast(e.message);});
}
function mark(code,disabled){
  api('/api/admin/codes/status',{method:'POST',body:JSON.stringify({codes:[code],disabled:disabled})})
    .then(function(){toast(disabled?'已作废':'已恢复');refresh();})
    .catch(function(e){toast(e.message);});
}
function drop(c){mark(c,true);} function restore(c){mark(c,false);}
if(tk()) enter();
</script>
</body></html>`;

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
        const a = await verifyUser(request, env);
        if (a.unavailable) return fail('服务暂时不可用，请稍后再试', 503);
        if (!a.user) return fail('未登录', 401);
        const user = a.user;
        const project = projectOf(url.searchParams.get('project'));
        const vip = await vipOf(env, user.id, project);
        return ok({ user: publicUser(user), project, vip });
      }

      // ---- 课表：取（Demu 业务，固定 project=demu） ----
      if (path === '/api/schedule' && method === 'GET') {
        const a = await verifyUser(request, env);
        if (a.unavailable) return fail('服务暂时不可用，请稍后再试', 503);
        if (!a.user) return fail('未登录', 401);
        const user = a.user;
        const row = await env.demu_db.prepare('SELECT data, updated_at FROM schedules WHERE user_id = ?').bind(user.id).first();
        if (!row) return ok({ data: null, updatedAt: 0 });
        let parsed = null;
        try { parsed = JSON.parse(row.data); } catch {}
        return ok({ data: parsed, updatedAt: row.updated_at });
      }

      // ---- 课表：存（VIP 专属，按项目校验） ----
      if (path === '/api/schedule' && method === 'PUT') {
        const a = await verifyUser(request, env);
        if (a.unavailable) return fail('服务暂时不可用，请稍后再试', 503);
        if (!a.user) return fail('未登录', 401);
        const user = a.user;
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

      // ---- 兑换码（一次性），/api/redeem 与 /api/activate 等价 ----
      if ((path === '/api/redeem' || path === '/api/activate') && method === 'POST') {
        const a = await verifyUser(request, env);
        if (a.unavailable) return fail('服务暂时不可用，请稍后再试', 503);
        if (!a.user) return fail('未登录', 401);
        const user = a.user;
        const b = await readBody(request);
        const project = projectOf(b.project);
        const r = await redeemCode(env, user, b.code, project);
        if (r.error) return fail(r.error);
        return ok({ project, code: r.code, days: r.days, vipExpire: r.expire, user: publicUser(user) });
      }

      // ---- 管理后台页面 ----
      if (path === '/admin' && method === 'GET') {
        return new Response(ADMIN_HTML, {
          headers: { 'Content-Type': 'text/html; charset=utf-8', 'Cache-Control': 'no-store' },
        });
      }

      // ---- 管理接口：概览 ----
      if (path === '/api/admin/overview' && method === 'GET') {
        const { error } = await authAdmin(request, env);
        if (error) return error;
        const project = projectOf(url.searchParams.get('project'));
        const total = await env.demu_db.prepare('SELECT COUNT(*) AS n FROM codes WHERE project = ?').bind(project).first();
        const unused = await env.demu_db.prepare('SELECT COUNT(*) AS n FROM codes WHERE project = ? AND used_by IS NULL AND disabled = 0').bind(project).first();
        const used = await env.demu_db.prepare('SELECT COUNT(*) AS n FROM codes WHERE project = ? AND used_by IS NOT NULL').bind(project).first();
        const disabled = await env.demu_db.prepare('SELECT COUNT(*) AS n FROM codes WHERE project = ? AND disabled = 1').bind(project).first();
        return ok({
          project,
          total: total ? total.n : 0,
          unused: unused ? unused.n : 0,
          used: used ? used.n : 0,
          disabled: disabled ? disabled.n : 0,
        });
      }

      // ---- 管理接口：码列表 ----
      if (path === '/api/admin/codes' && method === 'GET') {
        const { error } = await authAdmin(request, env);
        if (error) return error;
        const project = projectOf(url.searchParams.get('project'));
        const status = String(url.searchParams.get('status') || 'all');
        const limit = Math.min(Math.max(Number(url.searchParams.get('limit') || 50), 1), 200);
        let where = 'project = ?';
        if (status === 'unused') where += ' AND used_by IS NULL AND disabled = 0';
        if (status === 'used') where += ' AND used_by IS NOT NULL';
        if (status === 'disabled') where += ' AND disabled = 1';
        const rows = await env.demu_db.prepare(
          'SELECT code, project, days, used_by, used_at, created_at, note, disabled FROM codes WHERE ' + where + ' ORDER BY created_at DESC, code ASC LIMIT ?'
        ).bind(project, limit).all();
        return ok({ project, count: rows.results ? rows.results.length : 0, codes: rows.results || [] });
      }

      // ---- 管理接口：批量生成 ----
      if (path === '/api/admin/codes' && method === 'POST') {
        const { error } = await authAdmin(request, env);
        if (error) return error;
        const b = await readBody(request);
        const count = Math.min(Math.max(Number(b.count || 1), 1), 200);
        const days = Math.min(Math.max(Number(b.days || 365), 1), 3650);
        const project = projectOf(b.project);
        const note = String(b.note || '').slice(0, 60);
        const now = Math.floor(Date.now() / 1000);
        const made = [];
        for (let i = 0; i < count; i++) {
          for (let attempt = 0; attempt < 5; attempt++) {
            const code = genCode();
            const exist = await env.demu_db.prepare('SELECT 1 AS x FROM codes WHERE code = ?').bind(code).first();
            if (exist) continue;
            await env.demu_db.prepare(
              'INSERT INTO codes (code, project, days, used_by, used_at, created_at, note, disabled) VALUES (?, ?, ?, NULL, NULL, ?, ?, 0)'
            ).bind(code, project, days, now, note).run();
            made.push(code);
            break;
          }
        }
        return ok({ project, days, created: made.length, codes: made });
      }

      // ---- 管理接口：作废 / 恢复 ----
      if (path === '/api/admin/codes/status' && method === 'POST') {
        const { error } = await authAdmin(request, env);
        if (error) return error;
        const b = await readBody(request);
        const codes = Array.isArray(b.codes) ? b.codes.map((c) => String(c).trim().toUpperCase()).slice(0, 200) : [];
        if (!codes.length) return fail('请选择兑换码');
        const disabled = b.disabled === false ? 0 : 1;
        let changed = 0;
        for (const code of codes) {
          const r = await env.demu_db.prepare('UPDATE codes SET disabled = ? WHERE code = ? AND used_by IS NULL').bind(disabled, code).run();
          if (r.meta && r.meta.changes) changed += r.meta.changes;
        }
        return ok({ changed, disabled: disabled === 1 });
      }

      // ---- 根路径 ----
      if (path === '/' || path === '/api') {
        return ok({
          service: 'DemuCloud', version: '1.3.0',
          note: '认证走 DemuAccount（account.handemu.com，JWT）；激活/VIP 按项目隔离（project 参数，默认 demu）',
          auth: AUTH_BASE,
          endpoints: ['/api/register(透传)', '/api/login(透传)', '/api/me?project=', '/api/schedule', '/api/redeem(一次性兑换码)', '/api/admin/*(管理员)', '/admin(管理后台页面)'],
        });
      }

      return fail('接口不存在', 404);
    } catch (e) {
      return fail('服务器错误: ' + e.message, 500);
    }
  },
};
