// 课程表公共逻辑：数据校验、单双周/周次过滤、当前节次计算（手环端共用）

export const WEEK_ALL = 0; // 每周都有
export const WEEK_ODD = 1; // 单周
export const WEEK_EVEN = 2; // 双周

export const WEEK_NAMES = ['', '周一', '周二', '周三', '周四', '周五', '周六', '周日'];
export const WEEK_SHORT = ['', '一', '二', '三', '四', '五', '六', '日'];

export function pad2(n) {
  return n < 10 ? '0' + n : '' + n;
}

// 校验并规范化课程表数据；失败返回 { ok:false, error }
// 注意：storage 里存的是 JSON.stringify 后的字符串，这里统一兼容字符串/对象，
// 否则页面二次进入（从 storage 读）会解析失败变空白。
export function normalizeSchedule(input) {
  let raw = input;
  if (typeof raw === 'string') {
    if (raw === '') return { ok: false, error: '数据格式错误' };
    try {
      raw = JSON.parse(raw);
    } catch (e) {
      return { ok: false, error: '数据格式错误' };
    }
  }
  if (!raw || typeof raw !== 'object') {
    return { ok: false, error: '数据格式错误' };
  }
  const periods = Array.isArray(raw.periods) ? raw.periods : [];
  const courses = Array.isArray(raw.courses) ? raw.courses : [];
  const cleanedPeriods = periods
    .filter(function (p) { return p && p.id >= 1; })
    .map(function (p) {
      const out = {
        id: Number(p.id),
        start: String(p.start || ''),
        end: String(p.end || '')
      };
      if (p.name) out.name = String(p.name).slice(0, 8);
      return out;
    })
    .sort(function (a, b) { return a.id - b.id; });

  const cleanedCourses = courses
    .filter(function (c) {
      return c && c.dow >= 1 && c.dow <= 7 && c.period >= 1 && c.name;
    })
    .map(function (c) {
      const out = {
        dow: Number(c.dow),
        period: Number(c.period),
        name: String(c.name).slice(0, 20),
        location: c.location ? String(c.location).slice(0, 12) : '',
        week: c.week === WEEK_ODD || c.week === WEEK_EVEN ? Number(c.week) : WEEK_ALL
      };
      if (c.teacher) out.teacher = String(c.teacher).slice(0, 12);
      // 手机端可选自定义配色（#RRGGBB），没有则手环按课程名稳定取色
      if (typeof c.color === 'string' && /^#[0-9a-fA-F]{6}$/.test(c.color)) {
        out.color = c.color;
      }
      if (Array.isArray(c.weeks) && c.weeks.length) {
        const ws = c.weeks
          .map(Number)
          .filter(function (w) { return w >= 1; });
        if (ws.length) out.weeks = ws;
      }
      return out;
    });

  // 提醒配置：{ enabled, minutes }，分钟为上课前提前量
  const remind = raw.remind && typeof raw.remind === 'object'
    ? {
        enabled: !!raw.remind.enabled,
        minutes: Math.max(0, Math.min(60, Number(raw.remind.minutes) || 0))
      }
    : { enabled: false, minutes: 0 };

  return {
    ok: true,
    data: {
      v: raw.v || 1,
      updatedAt: raw.updatedAt || 0,
      curWeekType: raw.curWeekType === WEEK_ODD || raw.curWeekType === WEEK_EVEN ? Number(raw.curWeekType) : WEEK_ALL,
      curWeek: typeof raw.curWeek === 'number' && raw.curWeek >= 1 ? Number(raw.curWeek) : 0,
      semesterStart: raw.semesterStart || '',
      stage: typeof raw.stage === 'string' ? raw.stage.slice(0, 8) : '',
      remind: remind,
      periods: cleanedPeriods,
      courses: cleanedCourses
    }
  };
}

// 日期文案，如 "10月17日"
export function dateStr(date) {
  return (date.getMonth() + 1) + '月' + date.getDate() + '日';
}

// 星期几：周一=1 ... 周日=7
export function dow(date) {
  const d = date.getDay();
  return d === 0 ? 7 : d;
}

// 课程是否在当前周生效：
// 1) 有 weeks 列表且 schedule.curWeek>0 → 看 curWeek 是否命中
// 2) 否则按 week 三态 + curWeekType 过滤
export function courseActive(schedule, c) {
  if (c.weeks && c.weeks.length && schedule.curWeek > 0) {
    return c.weeks.indexOf(schedule.curWeek) >= 0;
  }
  const wt = schedule.curWeekType;
  if (wt === WEEK_ODD) return c.week === WEEK_ALL || c.week === WEEK_ODD;
  if (wt === WEEK_EVEN) return c.week === WEEK_ALL || c.week === WEEK_EVEN;
  return true;
}

// 取某天某节次的课程（应用单双周过滤），无则返回 null
export function courseOf(schedule, day, period) {
  if (!schedule) return null;
  let list = schedule.courses.filter(function (c) {
    return c.dow === day && c.period === period && courseActive(schedule, c);
  });
  return list.length ? list[0] : null;
}

// 时段显示名：优先自定义名称（如"早读""午自习"），否则回退"第N节"
export function periodName(p) {
  return (p && p.name) ? p.name : '第' + (p ? p.id : '') + '节';
}

// 某天的完整节次列表（含无课节次，便于排版）
export function dayCourses(schedule, day) {
  const out = [];
  if (!schedule || !schedule.periods || !schedule.periods.length) return out;
  schedule.periods.forEach(function (p) {
    const c = courseOf(schedule, day, p.id);
    out.push({
      period: p.id,
      name: p.name || '',
      periodName: periodName(p),
      start: p.start,
      end: p.end,
      course: c
    });
  });
  return out;
}

// 当前与下一节：返回 { current: 节次|null, next: 节次|null }
export function currentPeriod(schedule, now) {
  if (!schedule || !schedule.periods || !schedule.periods.length) {
    return { current: null, next: null };
  }
  const hm = pad2(now.getHours()) + ':' + pad2(now.getMinutes());
  let cur = null;
  let next = null;
  schedule.periods.forEach(function (p) {
    if (hm >= p.start && hm <= p.end) cur = p;
    if (!next && p.start > hm) next = p;
  });
  return { current: cur, next: next };
}

// 当前教学周文案：有 curWeek 时返回 "第N周·单/双"，否则空
export function weekLabel(schedule) {
  if (!schedule || !schedule.curWeek || schedule.curWeek <= 0) return '';
  const w = schedule.curWeek;
  return '第' + w + '周·' + (w % 2 === 1 ? '单' : '双');
}

// 没有教学周概念时的周型文案（中小学常用：每周/单周/双周）
export function weekTypeText(schedule) {
  const t = schedule ? schedule.curWeekType : WEEK_ALL;
  if (t === WEEK_ODD) return '单周';
  if (t === WEEK_EVEN) return '双周';
  return '每周';
}

// ---- UI v2（2026-10-24，参考 Var 简洁风 + 奶酪手环版绿进度条） ----

// 时间 "HH:MM" → 分钟数
export function hm2m(s) {
  if (!s) return 0;
  const a = String(s).split(':');
  return Number(a[0]) * 60 + Number(a[1]);
}

// 当前节次已进行进度 0~1（用于进度条）
export function courseProgress(p, now) {
  if (!p) return 0;
  const sm = hm2m(p.start), em = hm2m(p.end), nm = now.getHours() * 60 + now.getMinutes();
  if (em <= sm) return 0;
  const v = (nm - sm) / (em - sm);
  return v <= 0 ? 0 : v >= 1 ? 1 : v;
}

// 距课程结束剩余分钟（下课倒计时）
export function remainMinutes(p, now) {
  if (!p) return 0;
  const em = hm2m(p.end);
  const nm = now.getHours() * 60 + now.getMinutes();
  return Math.max(0, em - nm);
}

// 课程配色：与手机端 CourseColors 同一算法（10 色板），保证双端课程颜色一致
export function courseColor(name) {
  const palette = [
    '#5B8DEF', '#F2994A', '#27AE60', '#9B51E0', '#EB5757',
    '#2D9CDB', '#F2C94C', '#00B8D9', '#FF8FB1', '#6FCF97'
  ];
  if (!name) return '#5B8DEF';
  let h = 0;
  for (let i = 0; i < name.length; i++) h = h * 31 + name.charCodeAt(i);
  const idx = ((h % palette.length) + palette.length) % palette.length;
  return palette[idx];
}

// ---- 双向同步（2026-10-24） ----

// 手环 → 手机：把本地课表分片发送给手机端 Demu。
// 协议与手机 → 手环一致（{t:'c', i:总片数, s:序号, d:片段}，380B/片、60ms 节流），
// 方向相反；手机端常驻监听重组后应用。返回是否成功发起。
export function uploadScheduleToPhone(conn, scheduleData, onStatus) {
  // 空课表校验：手环端没有任何课程时不发起上传，避免把手机的课表覆盖成空
  if (scheduleData && (!Array.isArray(scheduleData.courses) || scheduleData.courses.length === 0)) {
    if (onStatus) onStatus('empty');
    return false;
  }
  if (!conn || !scheduleData) {
    if (onStatus) onStatus('fail');
    return false;
  }
  let payload = '';
  try {
    payload = JSON.stringify({ t: 'schedule', data: scheduleData });
  } catch (e) {
    if (onStatus) onStatus('fail');
    return false;
  }
  // 按 380B 字节切分，不切断多字节 UTF-8 字符
  const chunks = [];
  let sb = '';
  for (const ch of payload) {
    const b = ch.codePointAt(0) > 0x7f ? 2 : 1;
    if (sb.length + b > 380 && sb.length > 0) {
      chunks.push(sb);
      sb = '';
    }
    sb += ch;
  }
  if (sb.length > 0) chunks.push(sb);
  if (onStatus) onStatus('send:' + chunks.length);
  let seq = 0;
  const sendNext = () => {
    if (seq >= chunks.length) {
      if (onStatus) onStatus('done');
      return;
    }
    try {
      conn.send({
        data: { t: 'c', i: chunks.length, s: seq, d: chunks[seq] },
        success: () => {
          seq++;
          setTimeout(sendNext, 60);
        },
        fail: () => {
          if (onStatus) onStatus('fail');
        }
      });
    } catch (e) {
      if (onStatus) onStatus('fail');
    }
  };
  sendNext();
  return true;
}
