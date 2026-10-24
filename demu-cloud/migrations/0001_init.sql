-- DemuCloud 初始表结构
-- 用户表：统一账号（所有项目共用）
CREATE TABLE IF NOT EXISTS users (
  id TEXT PRIMARY KEY,
  username TEXT UNIQUE NOT NULL,
  pass_hash TEXT NOT NULL,
  salt TEXT NOT NULL,
  token TEXT,
  token_expire INTEGER,
  plan TEXT NOT NULL DEFAULT 'free',      -- free / vip
  plan_expire INTEGER DEFAULT 0,
  created_at INTEGER NOT NULL
);

-- 课表数据（Demu课程表业务表）
CREATE TABLE IF NOT EXISTS schedules (
  user_id TEXT PRIMARY KEY,
  data TEXT NOT NULL,
  updated_at INTEGER NOT NULL
);

-- 激活码
CREATE TABLE IF NOT EXISTS codes (
  code TEXT PRIMARY KEY,
  used_by TEXT,
  used_at INTEGER,
  days INTEGER NOT NULL DEFAULT 365
);
