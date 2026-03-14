/*
 Navicat Premium Dump SQL

 Source Server         : 抗压能力检测（测试环境）
 Source Server Type    : MySQL
 Source Server Version : 80041 (8.0.41)
 Source Host           : 47.93.84.180:3306
 Source Schema         : vt_test

 Target Server Type    : MySQL
 Target Server Version : 80041 (8.0.41)
 File Encoding         : 65001

 Date: 12/01/2026 14:52:03
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for mpd_answer
-- ----------------------------
DROP TABLE IF EXISTS `mpd_answer`;
CREATE TABLE `mpd_answer` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '答卷ID',
  `check_stage` tinyint NOT NULL DEFAULT '0' COMMENT '检查阶段（1=检查前；2=检查后）',
  `report_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '检查编号',
  `third_biz_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '第三方唯一标识，检查号',
  `third_org_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '第三方机构ID',
  `third_patient_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '第三方患者ID',
  `snapshot_id` bigint unsigned NOT NULL COMMENT '使用的问卷版本快照',
  `snapshot_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '快照编号',
  `questionnaire_id` bigint unsigned NOT NULL COMMENT '问卷ID',
  `questionnaire_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '问卷编号',
  `answer_json` json NOT NULL COMMENT '用户答案',
  `create_user` bigint unsigned DEFAULT NULL COMMENT '创建ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_user` bigint unsigned DEFAULT NULL COMMENT '修改ID',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_snapshot_id` (`snapshot_id`),
  KEY `idx_snapshot_no` (`snapshot_no`),
  KEY `idx_questionnaire_id` (`questionnaire_id`),
  KEY `idx_questionnaire_no` (`questionnaire_no`)
) ENGINE=InnoDB AUTO_INCREMENT=2010605404178976770 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='答卷记录表（强关联快照）';

-- ----------------------------
-- Table structure for mpd_comprehensive_classification
-- ----------------------------
DROP TABLE IF EXISTS `mpd_comprehensive_classification`;
CREATE TABLE `mpd_comprehensive_classification` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `project` char(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '项目',
  `comprehensive_classification` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分型简称',
  `name` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '分型名称',
  `review_time` tinyint unsigned NOT NULL COMMENT '复查时间（单位：天）',
  `suggestion` varchar(1200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '综合建议',
  `guide` json DEFAULT NULL COMMENT '建议',
  `rule` json DEFAULT NULL COMMENT '规则',
  `language` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'zh-CN' COMMENT '国别语言',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='项目指标分级别描述';

-- ----------------------------
-- Table structure for mpd_library_material_relation
-- ----------------------------
DROP TABLE IF EXISTS `mpd_library_material_relation`;
CREATE TABLE `mpd_library_material_relation` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `library_id` bigint unsigned NOT NULL COMMENT '素材库ID',
  `material_id` bigint unsigned NOT NULL COMMENT '素材ID',
  `sort` int unsigned NOT NULL DEFAULT '999' COMMENT '库中的排序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uniq_library_material` (`library_id`,`material_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='素材库与素材关系映射表';

-- ----------------------------
-- Table structure for mpd_material
-- ----------------------------
DROP TABLE IF EXISTS `mpd_material`;
CREATE TABLE `mpd_material` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `material_type` char(5) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '素材类型',
  `source` varchar(10) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '素材来源',
  `category` varchar(10) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '分类',
  `valence` float NOT NULL COMMENT '效价',
  `arousal` float NOT NULL COMMENT '唤醒度',
  `path` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '资源路径',
  `library_id` bigint unsigned NOT NULL DEFAULT '0' COMMENT '素材库id',
  `status` tinyint unsigned NOT NULL DEFAULT '1' COMMENT '状态（1：启用；2：禁用）',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1988168418135683075 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='mpd素材库';

-- ----------------------------
-- Table structure for mpd_material_library
-- ----------------------------
DROP TABLE IF EXISTS `mpd_material_library`;
CREATE TABLE `mpd_material_library` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '素材库名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '描述',
  `version` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '版本号',
  `zip_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '压缩包下载地址（OSS URL）',
  `size` bigint unsigned DEFAULT NULL COMMENT '素材包文件大小（单位：字节）',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：1启用 2禁用',
  `checksum` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '效验码',
  `create_time` datetime NOT NULL,
  `update_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='素材库表';

-- ----------------------------
-- Table structure for mpd_org
-- ----------------------------
DROP TABLE IF EXISTS `mpd_org`;
CREATE TABLE `mpd_org` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机构名称',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机构编码',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '机构描述',
  `parent_id` bigint DEFAULT '0' COMMENT '父级机构ID（0：顶级）',
  `sort` int DEFAULT '0' COMMENT '排序',
  `status` int DEFAULT '1' COMMENT '状态',
  `is_system` tinyint(1) DEFAULT '0' COMMENT '是否为系统内置数据',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=2000838949169274883 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统机构表';

-- ----------------------------
-- Table structure for mpd_project
-- ----------------------------
DROP TABLE IF EXISTS `mpd_project`;
CREATE TABLE `mpd_project` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `project_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '项目名称',
  `project_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '项目代号',
  `report_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '报告标题',
  `cover` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '封面',
  `language` char(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'zh-CN' COMMENT '国别语言',
  `detection_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '检测地址',
  `report_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '报告地址',
  `enable` tinyint unsigned NOT NULL DEFAULT '0' COMMENT '开启状态 0未开启 1已开启',
  `sort` int unsigned NOT NULL DEFAULT '999' COMMENT '排序',
  `create_time` datetime DEFAULT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='多模态心理检测项目';

-- ----------------------------
-- Table structure for mpd_project_item
-- ----------------------------
DROP TABLE IF EXISTS `mpd_project_item`;
CREATE TABLE `mpd_project_item` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `project` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '项目',
  `item` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '指标',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '名称',
  `definition` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '定义',
  `language` char(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'zh-CN' COMMENT '国别语言',
  `category` char(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '分类',
  `score_min` int unsigned DEFAULT NULL COMMENT '分值区间小值',
  `score_max` int unsigned DEFAULT NULL COMMENT '分值区间大值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='多模态心理检测项目指标';

-- ----------------------------
-- Table structure for mpd_project_item_level
-- ----------------------------
DROP TABLE IF EXISTS `mpd_project_item_level`;
CREATE TABLE `mpd_project_item_level` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `project` char(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '项目',
  `item` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '指标',
  `tendency` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '趋势',
  `level` char(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '级别',
  `color` char(7) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '色值',
  `opacity` char(7) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '透明度',
  `icon` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT ' 图标',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '简介',
  `desc_detail` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '详情',
  `suggestion` json DEFAULT NULL COMMENT '建议',
  `language` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'zh-CN' COMMENT '国别语言',
  `score_min` int DEFAULT NULL COMMENT '区间小值',
  `score_max` int DEFAULT NULL COMMENT '区间大值',
  `ratio` float unsigned DEFAULT NULL COMMENT '预设比例',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=45 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='项目指标分级别描述';

-- ----------------------------
-- Table structure for mpd_questionnaire
-- ----------------------------
DROP TABLE IF EXISTS `mpd_questionnaire`;
CREATE TABLE `mpd_questionnaire` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '问卷ID',
  `questionnaire_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '问卷编号',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '问卷标题',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '问卷描述',
  `client_title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '客户端展示的标题',
  `client_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '客户端展示的描述',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态（1=启用；2=停用）',
  `questions_json` json NOT NULL COMMENT '问卷题目',
  `create_user` bigint unsigned DEFAULT NULL COMMENT '创建用户ID',
  `create_user_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建用户的名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user` bigint unsigned DEFAULT NULL COMMENT '修改用户ID',
  `update_user_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改用户的名称',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  KEY `idx_questionnaire_no` (`questionnaire_no`),
  KEY `idx_title` (`title`),
  KEY `idx_client_title` (`client_title`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=2001604946642964482 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='问卷编辑表（负责管理与配置）';

-- ----------------------------
-- Table structure for mpd_questionnaire_snapshot
-- ----------------------------
DROP TABLE IF EXISTS `mpd_questionnaire_snapshot`;
CREATE TABLE `mpd_questionnaire_snapshot` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '快照ID',
  `snapshot_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '快照编号',
  `questionnaire_id` bigint unsigned NOT NULL COMMENT '关联问卷ID',
  `questionnaire_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '问卷编号',
  `version` int NOT NULL COMMENT '版本号（递增）',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '快照时的问卷标题',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '问卷描述',
  `client_title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '客户端展示的标题',
  `client_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '客户端展示的标题',
  `content` json NOT NULL COMMENT '完整问卷结构快照（含题目）',
  `content_hash` char(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容结构哈希（SHA-256）',
  `create_user` bigint unsigned DEFAULT NULL COMMENT '发布用户ID',
  `create_user_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  `update_user` bigint unsigned DEFAULT NULL COMMENT '修改用户ID',
  `update_user_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人名称',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_questionnaire_id_version` (`questionnaire_id`,`version`),
  KEY `idx_snapshot_no` (`snapshot_no`),
  KEY `idx_questionnaire_id` (`questionnaire_id`),
  KEY `idx_questionnaire_no` (`questionnaire_no`)
) ENGINE=InnoDB AUTO_INCREMENT=2010604767609458690 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='问卷快照表（负责留痕、不可变引用）';

-- ----------------------------
-- Table structure for mpd_report
-- ----------------------------
DROP TABLE IF EXISTS `mpd_report`;
CREATE TABLE `mpd_report` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT,
  `report_no` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '报告编号',
  `report_type` char(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '报告类型',
  `third_biz_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '三方唯一标识',
  `third_org_id` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '三方机构ID',
  `third_patient_id` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '三方患者ID',
  `open_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '微信openid',
  `face_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '人脸ID',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '姓名',
  `age` tinyint unsigned DEFAULT NULL COMMENT '年龄',
  `gender` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '手机号',
  `language` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '报告语言',
  `device_sn` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '设备SN',
  `device_user_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '设备绑定的账号id',
  `client_ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '来源ip',
  `push_info` json DEFAULT NULL COMMENT '推送信息，包含状态、时间、requestId、推送次数等',
  `assessment_time` datetime DEFAULT NULL COMMENT '评估时间',
  `assessment_status` varchar(10) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '评估状态',
  `create_user` bigint unsigned DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_user` bigint unsigned DEFAULT NULL COMMENT '修改人',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `deleted_time` datetime DEFAULT NULL COMMENT '删除时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_report_no` (`report_no`)
) ENGINE=InnoDB AUTO_INCREMENT=2010605407110795267 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='多模态心理检测报告表';

-- ----------------------------
-- Table structure for mpd_report_ext
-- ----------------------------
DROP TABLE IF EXISTS `mpd_report_ext`;
CREATE TABLE `mpd_report_ext` (
  `report_id` bigint unsigned NOT NULL COMMENT '对应 mpd_report.id',
  `datasource` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '数据来源',
  `content` json DEFAULT NULL COMMENT '报告内容',
  `content_adjusted` json DEFAULT NULL COMMENT '调整后的报告内容',
  `raw` json DEFAULT NULL COMMENT '原始信息',
  `gaze_points` json DEFAULT NULL COMMENT '注视点',
  `rf_content` json DEFAULT NULL COMMENT 'RF数据',
  `rppg_content` json DEFAULT NULL COMMENT 'RPPG数据',
  `rf_score` json DEFAULT NULL COMMENT 'RF分数',
  `rppg_score` json DEFAULT NULL COMMENT 'RPPG分数',
  PRIMARY KEY (`report_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='多模态报告扩展表';

-- ----------------------------
-- Table structure for mpd_role
-- ----------------------------
DROP TABLE IF EXISTS `mpd_role`;
CREATE TABLE `mpd_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色名称',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色编码',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色描述',
  `sort` int DEFAULT '0' COMMENT '排序',
  `status` int DEFAULT '1' COMMENT '状态',
  `is_system` tinyint(1) DEFAULT '0' COMMENT '是否为系统内置数据',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统角色表';

-- ----------------------------
-- Table structure for mpd_standard_question_item
-- ----------------------------
DROP TABLE IF EXISTS `mpd_standard_question_item`;
CREATE TABLE `mpd_standard_question_item` (
  `id` bigint unsigned NOT NULL COMMENT '主键ID',
  `questionnaire_id` bigint NOT NULL COMMENT '关联的标准权重问卷ID',
  `language` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '语言代码（zh-CN=中文, en-US=英文）',
  `question_order` int NOT NULL COMMENT '题目序号（在同一维度内的序号，1-10）',
  `metric_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '指标类型（stressResistance, physicalPressure, mentalPressure）',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '题目描述',
  `question_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '题目ID（用于前端识别，格式：dimension_q1, dimension_q2等）',
  `sort_order` int NOT NULL COMMENT '排序字段（用于整体排序）',
  PRIMARY KEY (`id`),
  KEY `idx_questionnaire_id` (`questionnaire_id`),
  KEY `idx_language` (`language`),
  KEY `idx_metric_type` (`metric_type`),
  KEY `idx_sort_order` (`sort_order`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标准问卷题目配置表';

-- ----------------------------
-- Table structure for mpd_standard_questionnaire
-- ----------------------------
DROP TABLE IF EXISTS `mpd_standard_questionnaire`;
CREATE TABLE `mpd_standard_questionnaire` (
  `id` bigint unsigned NOT NULL COMMENT '主键ID',
  `age_type` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '年龄类型（adult=成人, teen=青少年）',
  `language` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '语言代码（zh-CN=中文, en-US=英文）',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '问卷标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '问卷描述',
  `version` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '1.0' COMMENT '版本号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_age_language` (`age_type`,`language`),
  KEY `idx_language` (`language`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标准权重问卷配置表';

-- ----------------------------
-- Table structure for mpd_standard_questionnaire_option_content
-- ----------------------------
DROP TABLE IF EXISTS `mpd_standard_questionnaire_option_content`;
CREATE TABLE `mpd_standard_questionnaire_option_content` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `option_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '选项类型（agreement=符合程度, frequency=频率）',
  `language` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '语言代码（zh-CN=中文, en-US=英文）',
  `option_order` tinyint unsigned NOT NULL COMMENT '选项序号（1-4）',
  `content` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '选项内容',
  `score` tinyint unsigned DEFAULT NULL COMMENT '选项对应的分数（0-3），NULL表示使用默认映射',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_type_language_order` (`option_type`,`language`,`option_order`),
  KEY `idx_type_language` (`option_type`,`language`),
  KEY `idx_type_language_order` (`option_type`,`language`,`option_order`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标准问卷选项内容配置表';

-- ----------------------------
-- Table structure for mpd_task
-- ----------------------------
DROP TABLE IF EXISTS `mpd_task`;
CREATE TABLE `mpd_task` (
  `id` bigint unsigned NOT NULL COMMENT '任务ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `type` tinyint NOT NULL COMMENT '任务类型',
  `status` tinyint NOT NULL COMMENT '执行状态',
  `file_size` bigint unsigned DEFAULT '0' COMMENT '生成文件大小(Byte)',
  `oss_link` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '资源的ObjectKey',
  `expire_time` datetime DEFAULT NULL COMMENT '文件下载过期时间',
  `conditions` json NOT NULL COMMENT '查询条件',
  `conditions_hash` char(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '查询条件哈希',
  `error_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '任务失败时的错误堆栈/原因',
  `finish_time` datetime DEFAULT NULL COMMENT '完成时间',
  `create_user` bigint unsigned DEFAULT NULL COMMENT '创建用户ID',
  `create_user_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建用户的名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_name` (`name`),
  KEY `idx_type` (`type`),
  KEY `idx_status` (`status`),
  KEY `idx_conditions_hash` (`conditions_hash`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='任务表';

-- ----------------------------
-- Table structure for mpd_user
-- ----------------------------
DROP TABLE IF EXISTS `mpd_user`;
CREATE TABLE `mpd_user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `username` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `nickname` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '昵称',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '密码',
  `gender` tinyint unsigned NOT NULL DEFAULT '0' COMMENT '性别（0：未知；1：男；2：女）',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `avatar` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `description` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '描述',
  `status` tinyint unsigned NOT NULL DEFAULT '1' COMMENT '状态',
  `is_system` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否为系统内置数据',
  `pwd_reset_time` datetime DEFAULT NULL COMMENT '最后一次修改密码时间',
  `org_id` bigint DEFAULT NULL COMMENT '机构ID',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_username` (`username`) USING BTREE,
  UNIQUE KEY `uk_email` (`email`) USING BTREE,
  UNIQUE KEY `uk_phone` (`phone`) USING BTREE,
  KEY `idx_org_id` (`org_id`) USING BTREE,
  KEY `idx_create_user` (`create_user`) USING BTREE,
  KEY `idx_update_user` (`update_user`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=547889293968801832 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ----------------------------
-- Table structure for mpd_user_role
-- ----------------------------
DROP TABLE IF EXISTS `mpd_user_role`;
CREATE TABLE `mpd_user_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_role` (`user_id`,`role_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2001583697744101378 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户-角色关联表';

SET FOREIGN_KEY_CHECKS = 1;
