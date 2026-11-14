-- DemuCloud 迁移 0003：兑换码管理（一次性、可作废、记录生成时间/备注）
ALTER TABLE codes ADD COLUMN created_at INTEGER;
ALTER TABLE codes ADD COLUMN note TEXT;
ALTER TABLE codes ADD COLUMN disabled INTEGER NOT NULL DEFAULT 0;
CREATE INDEX IF NOT EXISTS idx_codes_used_by ON codes (used_by);
