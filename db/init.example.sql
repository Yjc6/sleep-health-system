-- ============================================
-- 睡眠健康管理系统 数据库初始化脚本（公开版）
-- MySQL 8.0+
-- 执行方式：在 Navicat Premium 中打开此 SQL 文件执行
--
-- 注意：本文件仅包含建表语句，不包含示例数据。
--       如需测试数据，请自行添加 INSERT 语句。
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS sleep_helper 
    DEFAULT CHARACTER SET utf8mb4 
    COLLATE utf8mb4_general_ci;

USE sleep_helper;

-- ============================================
-- 1. 用户表
-- ============================================
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    user_id     BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username    VARCHAR(30) NOT NULL COMMENT '用户名',
    password    VARCHAR(100) NOT NULL COMMENT '密码',
    nickname    VARCHAR(30) DEFAULT NULL COMMENT '昵称',
    sex         VARCHAR(10) DEFAULT NULL COMMENT '性别',
    age         INT DEFAULT NULL COMMENT '年龄',
    height      DECIMAL(5,2) DEFAULT NULL COMMENT '身高(cm)',
    weight      DECIMAL(5,2) DEFAULT NULL COMMENT '体重(kg)',
    tel         VARCHAR(20) DEFAULT NULL COMMENT '电话',
    email       VARCHAR(50) DEFAULT NULL COMMENT '邮箱',
    avatar      VARCHAR(200) DEFAULT NULL COMMENT '头像地址',
    target_sleep DECIMAL(3,1) DEFAULT 8.0 COMMENT '目标睡眠时长(小时)',
    status      TINYINT DEFAULT 1 COMMENT '状态(0禁用 1正常)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    update_time DATETIME DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 2. 睡眠记录表
-- ============================================
DROP TABLE IF EXISTS sleep_record;
CREATE TABLE sleep_record (
    record_id   BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    user_id     BIGINT NOT NULL COMMENT '用户ID',
    sleep_date  DATE NOT NULL COMMENT '睡眠日期',
    sleep_time  DATETIME NOT NULL COMMENT '入睡时间',
    wake_time   DATETIME NOT NULL COMMENT '起床时间',
    duration    DECIMAL(4,2) NOT NULL COMMENT '睡眠时长(小时)',
    quality     INT NOT NULL COMMENT '睡眠质量(1-5分)',
    factors     VARCHAR(200) DEFAULT NULL COMMENT '影响因素(逗号分隔)',
    remark      VARCHAR(500) DEFAULT NULL COMMENT '备注',
    is_standard TINYINT DEFAULT 0 COMMENT '是否达标(0否 1是)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (record_id),
    KEY idx_user_date (user_id, sleep_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='睡眠记录表';

-- ============================================
-- 3. 睡眠计划表
-- ============================================
DROP TABLE IF EXISTS sleep_plan;
CREATE TABLE sleep_plan (
    plan_id         BIGINT NOT NULL AUTO_INCREMENT COMMENT '计划ID',
    user_id         BIGINT NOT NULL COMMENT '用户ID',
    plan_sleep_time TIME NOT NULL COMMENT '计划入睡时间',
    plan_wake_time  TIME NOT NULL COMMENT '计划起床时间',
    target_duration DECIMAL(3,1) NOT NULL COMMENT '目标睡眠时长(小时)',
    start_date      DATE DEFAULT NULL COMMENT '计划开始日期',
    end_date        DATE DEFAULT NULL COMMENT '计划结束日期',
    status          TINYINT DEFAULT 1 COMMENT '状态(0停用 1启用)',
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (plan_id),
    KEY idx_user_plan (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='睡眠计划表';

-- ============================================
-- 4. 助眠音乐表
-- ============================================
DROP TABLE IF EXISTS sleep_music;
CREATE TABLE sleep_music (
    music_id    BIGINT NOT NULL AUTO_INCREMENT COMMENT '音乐ID',
    music_name  VARCHAR(100) NOT NULL COMMENT '音乐名称',
    category    VARCHAR(20) NOT NULL COMMENT '分类(白噪音/自然声/轻音乐)',
    artist      VARCHAR(50) DEFAULT NULL COMMENT '艺术家',
    duration    INT DEFAULT NULL COMMENT '时长(秒)',
    music_url   VARCHAR(255) NOT NULL COMMENT '音乐文件地址',
    cover_image VARCHAR(255) DEFAULT NULL COMMENT '封面图片',
    description VARCHAR(500) DEFAULT NULL COMMENT '描述',
    play_count  INT DEFAULT 0 COMMENT '播放次数',
    status      TINYINT DEFAULT 1 COMMENT '状态(0下架 1上架)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (music_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='助眠音乐表';

-- ============================================
-- 5. 睡眠文章表
-- ============================================
DROP TABLE IF EXISTS sleep_article;
CREATE TABLE sleep_article (
    article_id   BIGINT NOT NULL AUTO_INCREMENT COMMENT '文章ID',
    title        VARCHAR(200) NOT NULL COMMENT '文章标题',
    category     VARCHAR(20) NOT NULL COMMENT '分类(睡眠常识/改善方法/误区辟谣)',
    author       VARCHAR(30) DEFAULT NULL COMMENT '作者',
    summary      VARCHAR(500) DEFAULT NULL COMMENT '摘要',
    content      TEXT NOT NULL COMMENT '文章内容',
    cover_image  VARCHAR(255) DEFAULT NULL COMMENT '封面图片',
    read_count   INT DEFAULT 0 COMMENT '阅读次数',
    status       TINYINT DEFAULT 0 COMMENT '状态(0草稿 1发布)',
    publish_time DATETIME DEFAULT NULL COMMENT '发布时间',
    create_time  DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  DATETIME DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (article_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='睡眠文章表';

-- ============================================
-- 6. 管理员表
-- ============================================
DROP TABLE IF EXISTS sys_admin;
CREATE TABLE sys_admin (
    admin_id    BIGINT NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
    username    VARCHAR(30) NOT NULL COMMENT '管理员账号',
    password    VARCHAR(100) NOT NULL COMMENT '密码(加密存储)',
    name        VARCHAR(30) DEFAULT NULL COMMENT '姓名',
    tel         VARCHAR(20) DEFAULT NULL COMMENT '电话',
    status      TINYINT DEFAULT 1 COMMENT '状态(0禁用 1正常)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (admin_id),
    UNIQUE KEY uk_admin_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- ============================================
-- 7. 留言表
-- ============================================
DROP TABLE IF EXISTS user_message;
CREATE TABLE user_message (
    msg_id     BIGINT NOT NULL AUTO_INCREMENT COMMENT '留言ID',
    user_id    BIGINT NOT NULL COMMENT '留言用户ID',
    content    VARCHAR(500) NOT NULL COMMENT '留言内容',
    msg_time   DATETIME NOT NULL COMMENT '留言时间',
    reply      VARCHAR(500) DEFAULT NULL COMMENT '管理员回复',
    reply_time DATETIME DEFAULT NULL COMMENT '回复时间',
    status     TINYINT DEFAULT 0 COMMENT '状态(0待回复 1已回复)',
    PRIMARY KEY (msg_id),
    KEY idx_user_msg (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='留言表';

-- ============================================
-- 初始化示例数据（请自行修改密码）
-- 密码使用 MD5 加密，以下为 "123456" 的 MD5 值，仅作示例
-- ============================================
-- INSERT INTO sys_admin (username, password, name, status) 
-- VALUES ('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', 1);

-- INSERT INTO sys_user (username, password, nickname, sex, age, target_sleep, status) 
-- VALUES ('test', 'e10adc3949ba59abbe56e057f20f883e', '测试用户', '男', 25, 8.0, 1);
