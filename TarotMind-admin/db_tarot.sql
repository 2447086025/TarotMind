/*
 Navicat Premium Data Transfer

 Project: TarotMind
 Database: db_tarot

 适用于：
 - MySQL 8.x
 - SpringBoot + Vue + Python AI
 - AI塔罗决策系统
*/

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `db_tarot`
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE `db_tarot`;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- =====================================================
-- 1. 用户表
-- =====================================================
DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (

                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',

                        `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',

                        `password` VARCHAR(255) NOT NULL COMMENT '密码（加密存储）',

                        `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',

                        `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像路径',

                        `role` VARCHAR(20) DEFAULT 'USER' COMMENT '用户权限（USER/ADMIN）',

                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';



-- =====================================================
-- 2. 塔罗牌表
-- 存储78张塔罗牌基础数据
-- =====================================================
DROP TABLE IF EXISTS `tarot_card`;

CREATE TABLE `tarot_card` (

                              `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '塔罗牌ID',

                              `name_cn` VARCHAR(50) NOT NULL COMMENT '中文名称',

                              `name_en` VARCHAR(50) NOT NULL COMMENT '英文名称',

                              `type` VARCHAR(20) NOT NULL COMMENT '牌类型（大阿尔卡纳/小阿尔卡纳）',

                              `suit` VARCHAR(20) DEFAULT NULL COMMENT '所属牌组（权杖/圣杯/宝剑/星币）',

                              `number_no` INT DEFAULT NULL COMMENT '牌序号',

                              `upright_meaning` TEXT COMMENT '正位含义',

                              `reversed_meaning` TEXT COMMENT '逆位含义',

                              `keywords` TEXT COMMENT '关键词（逗号分隔）',

                              `image_url` VARCHAR(255) DEFAULT NULL COMMENT '塔罗牌图片路径',

                              `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='塔罗牌信息表';



-- =====================================================
-- 3. 塔罗牌阵表
-- =====================================================
DROP TABLE IF EXISTS `tarot_spread`;

CREATE TABLE `tarot_spread` (

                                `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '牌阵ID',

                                `name` VARCHAR(50) NOT NULL COMMENT '牌阵名称',

                                `description` TEXT COMMENT '牌阵说明',

                                `card_count` INT NOT NULL COMMENT '牌阵所需牌数量',

                                `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='塔罗牌阵表';



-- =====================================================
-- 4. 用户会话表
-- 一个用户可以拥有多个会话
-- =====================================================
DROP TABLE IF EXISTS `conversation`;

CREATE TABLE `conversation` (

                                `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '会话ID',

                                `user_id` BIGINT NOT NULL COMMENT '所属用户ID',

                                `title` VARCHAR(255) DEFAULT NULL COMMENT '会话标题',

                                `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

                                CONSTRAINT `fk_conversation_user`
                                    FOREIGN KEY (`user_id`)
                                        REFERENCES `user`(`id`)
                                        ON DELETE CASCADE
                                        ON UPDATE CASCADE

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户会话表';



-- =====================================================
-- 5. AI决策记录表（核心业务表）
-- 一次提问对应一次AI分析
-- =====================================================
DROP TABLE IF EXISTS `decision_record`;

CREATE TABLE `decision_record` (

                                   `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '决策记录ID',

                                   `conversation_id` BIGINT DEFAULT NULL COMMENT '所属会话ID',

                                   `user_id` BIGINT NOT NULL COMMENT '用户ID',

                                   `spread_id` BIGINT DEFAULT NULL COMMENT '使用的牌阵ID',

                                   `question` TEXT NOT NULL COMMENT '用户提问内容',

                                   `ai_answer` LONGTEXT COMMENT 'AI分析结果',

                                   `decision_result` VARCHAR(50) DEFAULT NULL COMMENT '决策结果（建议进行/不建议/谨慎考虑）',

                                   `confidence_score` INT DEFAULT 0 COMMENT 'AI分析置信度（0-100）',

                                   `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

                                   CONSTRAINT `fk_decision_user`
                                       FOREIGN KEY (`user_id`)
                                           REFERENCES `user`(`id`)
                                           ON DELETE CASCADE
                                           ON UPDATE CASCADE,

                                   CONSTRAINT `fk_decision_conversation`
                                       FOREIGN KEY (`conversation_id`)
                                           REFERENCES `conversation`(`id`)
                                           ON DELETE SET NULL
                                           ON UPDATE CASCADE,

                                   CONSTRAINT `fk_decision_spread`
                                       FOREIGN KEY (`spread_id`)
                                           REFERENCES `tarot_spread`(`id`)
                                           ON DELETE SET NULL
                                           ON UPDATE CASCADE

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI决策分析记录表';



-- =====================================================
-- 6. 抽牌记录表
-- 一次AI决策对应多张抽牌结果
-- =====================================================
DROP TABLE IF EXISTS `draw_record`;

CREATE TABLE `draw_record` (

                               `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '抽牌记录ID',

                               `decision_id` BIGINT NOT NULL COMMENT '所属决策记录ID',

                               `card_id` BIGINT NOT NULL COMMENT '抽中的塔罗牌ID',

                               `position_name` VARCHAR(50) NOT NULL COMMENT '牌位置（过去/现在/未来）',

                               `orientation` VARCHAR(20) NOT NULL COMMENT '牌方向（正位/逆位）',

                               `sequence_no` INT NOT NULL COMMENT '显示顺序',

                               `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

                               CONSTRAINT `fk_draw_decision`
                                   FOREIGN KEY (`decision_id`)
                                       REFERENCES `decision_record`(`id`)
                                       ON DELETE CASCADE
                                       ON UPDATE CASCADE,

                               CONSTRAINT `fk_draw_card`
                                   FOREIGN KEY (`card_id`)
                                       REFERENCES `tarot_card`(`id`)
                                       ON DELETE CASCADE
                                       ON UPDATE CASCADE

) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='抽牌结果记录表';



-- =====================================================
-- 初始化牌阵数据
-- =====================================================

INSERT INTO `tarot_spread`
(`name`, `description`, `card_count`)
VALUES

    ('时间之流三牌阵', '分别代表过去、现在、未来的发展趋势', 3),

    ('单张指引牌阵', '用于简单问题快速分析', 1),

    ('二选一牌阵', '用于帮助用户在两个选择之间进行决策', 5);



-- =====================================================
-- 7. 如果 user 表已经存在，添加 role 字段
-- =====================================================
ALTER TABLE `user`
ADD COLUMN IF NOT EXISTS `role` VARCHAR(20) DEFAULT 'USER' COMMENT '用户权限（USER/ADMIN）' AFTER `avatar`;



SET FOREIGN_KEY_CHECKS = 1;