-- 数据库迁移脚本：将自增ID改为雪花算法ID
-- 注意：执行前请备份数据库！

-- 1. 如果表已存在且有数据，需要先备份数据
-- CREATE TABLE user_interaction_events_backup AS SELECT * FROM user_interaction_events;
-- CREATE TABLE page_visit_events_backup AS SELECT * FROM page_visit_events;
-- CREATE TABLE resource_performance_backup AS SELECT * FROM resource_performance;

-- 2. 删除外键约束（如果存在）
ALTER TABLE resource_performance DROP FOREIGN KEY resource_performance_ibfk_1;

-- 3. 修改表结构，移除AUTO_INCREMENT
ALTER TABLE user_interaction_events MODIFY COLUMN id BIGINT NOT NULL COMMENT '主键ID(雪花算法生成)';
ALTER TABLE page_visit_events MODIFY COLUMN id BIGINT NOT NULL COMMENT '主键ID(雪花算法生成)';
ALTER TABLE resource_performance MODIFY COLUMN id BIGINT NOT NULL COMMENT '主键ID(雪花算法生成)';
ALTER TABLE project_config MODIFY COLUMN id BIGINT NOT NULL COMMENT '主键ID(雪花算法生成)';
ALTER TABLE tracking_statistics MODIFY COLUMN id BIGINT NOT NULL COMMENT '主键ID(雪花算法生成)';

-- 4. 重新添加外键约束
ALTER TABLE resource_performance 
ADD CONSTRAINT resource_performance_ibfk_1 
FOREIGN KEY (page_event_id) REFERENCES page_visit_events(id) ON DELETE CASCADE;

-- 5. 如果是全新部署，直接使用新的schema
-- 删除现有表（仅在全新部署时使用）
-- DROP TABLE IF EXISTS resource_performance;
-- DROP TABLE IF EXISTS page_visit_events;
-- DROP TABLE IF EXISTS user_interaction_events;
-- DROP TABLE IF EXISTS project_config;
-- DROP TABLE IF EXISTS tracking_statistics;
-- DROP TABLE IF EXISTS SPRING_SESSION_ATTRIBUTES;
-- DROP TABLE IF EXISTS SPRING_SESSION;

-- 然后执行 database_schema.sql 中的建表语句

-- 验证修改结果
SHOW CREATE TABLE user_interaction_events;
SHOW CREATE TABLE page_visit_events;
SHOW CREATE TABLE resource_performance;
SHOW CREATE TABLE project_config;
SHOW CREATE TABLE tracking_statistics;
