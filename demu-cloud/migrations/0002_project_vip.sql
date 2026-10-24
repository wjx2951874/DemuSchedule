-- DemuCloud 迁移 0002：激活/VIP 按项目隔离
-- 账号仍统一（users 表共用），但各项目独立 VIP 状态

-- 各项目 VIP 状态表（复合主键 user_id + project）
CREATE TABLE IF NOT EXISTS vip_status (
  user_id TEXT NOT NULL,
  project TEXT NOT NULL,
  plan TEXT NOT NULL DEFAULT 'free',
  plan_expire INTEGER DEFAULT 0,
  PRIMARY KEY (user_id, project)
);

-- 激活码归属项目（默认 demu，Demu课程表）
ALTER TABLE codes ADD COLUMN project TEXT NOT NULL DEFAULT 'demu';
