-- =============================================================
-- 多媒体教室管理系统 (MCMS) 数据库初始化脚本
-- 数据库: mcms_db
-- 字符集: utf8mb4
-- =============================================================

-- 创建数据库
DROP DATABASE IF EXISTS mcms_db;
CREATE DATABASE mcms_db DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE mcms_db;

-- =============================================================
-- 1. 管理员表
-- =============================================================
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `id`            INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `admin_no`      VARCHAR(32)   NOT NULL                 COMMENT '职工号',
  `name`          VARCHAR(50)   NOT NULL                 COMMENT '姓名',
  `password`      VARCHAR(128)  NOT NULL DEFAULT '123456' COMMENT '登录密码，默认123456',
  `phone`         VARCHAR(20)   DEFAULT NULL             COMMENT '联系方式',
  `super_admin`   TINYINT(1)    NOT NULL DEFAULT 0       COMMENT '是否超级管理员(1=是,0=否)',
  `status`        TINYINT(1)    NOT NULL DEFAULT 1       COMMENT '状态(1=启用,0=禁用)',
  `create_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_admin_no` (`admin_no`),
  INDEX `idx_name` (`name`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- =============================================================
-- 2. 任课教师表
-- =============================================================
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher` (
  `id`            INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `teacher_no`    VARCHAR(32)   NOT NULL                 COMMENT '职工号',
  `name`          VARCHAR(50)   NOT NULL                 COMMENT '姓名',
  `password`      VARCHAR(128)  NOT NULL DEFAULT '123456' COMMENT '登录密码，默认123456',
  `department`    VARCHAR(100)  DEFAULT NULL             COMMENT '所属院系',
  `major`         VARCHAR(100)  DEFAULT NULL             COMMENT '专业',
  `course`        VARCHAR(200)  DEFAULT NULL             COMMENT '讲授课程',
  `phone`         VARCHAR(20)   DEFAULT NULL             COMMENT '手机号',
  `email`         VARCHAR(100)  DEFAULT NULL             COMMENT '邮箱',
  `status`        TINYINT(1)    NOT NULL DEFAULT 1       COMMENT '状态(1=启用,0=禁用)',
  `create_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_teacher_no` (`teacher_no`),
  INDEX `idx_department` (`department`),
  INDEX `idx_name` (`name`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任课教师表';

-- =============================================================
-- 3. 学生社团表
-- =============================================================
DROP TABLE IF EXISTS `club`;
CREATE TABLE `club` (
  `id`            INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `club_no`       VARCHAR(32)   NOT NULL                 COMMENT '社团编号',
  `club_name`     VARCHAR(100)  NOT NULL                 COMMENT '社团名称',
  `password`      VARCHAR(128)  NOT NULL DEFAULT '123456' COMMENT '登录密码，默认123456',
  `leader`        VARCHAR(50)   DEFAULT NULL             COMMENT '负责人',
  `leader_phone`  VARCHAR(20)   DEFAULT NULL             COMMENT '负责人手机号',
  `description`   TEXT          DEFAULT NULL             COMMENT '社团简介',
  `status`        TINYINT(1)    NOT NULL DEFAULT 1       COMMENT '状态(1=启用,0=禁用)',
  `create_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_club_no` (`club_no`),
  INDEX `idx_club_name` (`club_name`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生社团表';

-- =============================================================
-- 4. 学生班级表
-- =============================================================
DROP TABLE IF EXISTS `student_class`;
CREATE TABLE `student_class` (
  `id`            INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `class_no`      VARCHAR(32)   NOT NULL                 COMMENT '班级编号',
  `department`    VARCHAR(100)  DEFAULT NULL             COMMENT '所属院系',
  `password`      VARCHAR(128)  NOT NULL DEFAULT '123456' COMMENT '登录密码，默认123456',
  `major`         VARCHAR(100)  DEFAULT NULL             COMMENT '专业',
  `grade`         VARCHAR(20)   DEFAULT NULL             COMMENT '年级',
  `monitor`       VARCHAR(50)   DEFAULT NULL             COMMENT '班长姓名',
  `monitor_phone` VARCHAR(20)   DEFAULT NULL             COMMENT '班长手机号',
  `status`        TINYINT(1)    NOT NULL DEFAULT 1       COMMENT '状态(1=启用,0=禁用)',
  `create_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_class_no` (`class_no`),
  INDEX `idx_department` (`department`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生班级表';

-- =============================================================
-- 5. 教室表
-- =============================================================
DROP TABLE IF EXISTS `classroom`;
CREATE TABLE `classroom` (
  `id`            INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `room_no`       VARCHAR(32)   NOT NULL                 COMMENT '教室编号',
  `campus`        VARCHAR(50)   DEFAULT NULL             COMMENT '所在校区',
  `building`      VARCHAR(50)   DEFAULT NULL             COMMENT '所属建筑',
  `capacity`      INT           NOT NULL DEFAULT 0       COMMENT '座位数',
  `status`        VARCHAR(20)   NOT NULL DEFAULT '可用'   COMMENT '状态(可用/维护中/已占用)',
  `description`   VARCHAR(500)  DEFAULT NULL             COMMENT '教室描述',
  `create_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_room_no` (`room_no`),
  INDEX `idx_campus` (`campus`),
  INDEX `idx_building` (`building`),
  INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教室表';

-- =============================================================
-- 6. 多媒体设备表
-- =============================================================
DROP TABLE IF EXISTS `equipment`;
CREATE TABLE `equipment` (
  `id`             INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `equipment_no`   VARCHAR(32)   NOT NULL                 COMMENT '设备编号',
  `equipment_name` VARCHAR(100)  NOT NULL                 COMMENT '设备名称',
  `classroom_id`   INT           DEFAULT NULL             COMMENT '所属教室ID',
  `status`         VARCHAR(20)   NOT NULL DEFAULT '正常'   COMMENT '状态(正常/故障报修中/已报废)',
  `purchase_date`  DATE          DEFAULT NULL             COMMENT '购买日期',
  `description`    VARCHAR(500)  DEFAULT NULL             COMMENT '设备描述',
  `create_time`    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_equipment_no` (`equipment_no`),
  INDEX `idx_classroom_id` (`classroom_id`),
  INDEX `idx_status` (`status`),
  CONSTRAINT `fk_equipment_classroom` FOREIGN KEY (`classroom_id`) REFERENCES `classroom`(`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='多媒体设备表';

-- =============================================================
-- 7. 课表（排课）表
-- =============================================================
DROP TABLE IF EXISTS `schedule`;
CREATE TABLE `schedule` (
  `id`              INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `course_no`       VARCHAR(32)   DEFAULT NULL             COMMENT '课程编号',
  `course_name`     VARCHAR(100)  NOT NULL                 COMMENT '课程名称',
  `department`      VARCHAR(100)  DEFAULT NULL             COMMENT '所属院系',
  `major`           VARCHAR(100)  DEFAULT NULL             COMMENT '开设专业',
  `class_name`      VARCHAR(200)  DEFAULT NULL             COMMENT '上课班级(多个用逗号分隔)',
  `student_count`   INT           NOT NULL DEFAULT 0       COMMENT '学生人数',
  `total_weeks`     INT           NOT NULL DEFAULT 16      COMMENT '课程总周数',
  `week_type`       VARCHAR(20)   NOT NULL DEFAULT '全周'   COMMENT '单双周类型(全周/单周/双周)',
  `day_of_week`     INT           NOT NULL                 COMMENT '星期几(1-7, 1=周一)',
  `time_slot`       VARCHAR(20)   NOT NULL                 COMMENT '上课节次(如"1-2","3-4","5-6","7-8","9-10")',
  `teacher_id`      INT           DEFAULT NULL             COMMENT '任课教师ID',
  `classroom_id`    INT           DEFAULT NULL             COMMENT '教室ID',
  `semester`        VARCHAR(20)   NOT NULL DEFAULT '第一学期' COMMENT '学期(第一学期/第二学期)',
  `academic_year`   VARCHAR(20)   NOT NULL                 COMMENT '学年(如2025-2026)',
  `create_time`     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  INDEX `idx_course_name` (`course_name`),
  INDEX `idx_teacher_id` (`teacher_id`),
  INDEX `idx_classroom_id` (`classroom_id`),
  INDEX `idx_semester` (`semester`),
  INDEX `idx_day_of_week` (`day_of_week`),
  INDEX `idx_time_slot` (`time_slot`),
  CONSTRAINT `fk_schedule_teacher` FOREIGN KEY (`teacher_id`) REFERENCES `teacher`(`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_schedule_classroom` FOREIGN KEY (`classroom_id`) REFERENCES `classroom`(`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课表（排课）表';

-- =============================================================
-- 8. 临时使用申请表
-- =============================================================
DROP TABLE IF EXISTS `application`;
CREATE TABLE `application` (
  `id`              INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `app_no`          VARCHAR(32)   NOT NULL                 COMMENT '申请编号',
  `applicant_type`  VARCHAR(20)   NOT NULL                 COMMENT '申请主体类型(teacher/club/class)',
  `applicant_id`    INT           NOT NULL                 COMMENT '申请主体ID',
  `applicant_name`  VARCHAR(100)  NOT NULL                 COMMENT '申请人/社团/班级名称',
  `purpose`         VARCHAR(200)  DEFAULT NULL             COMMENT '使用用途',
  `usage_desc`      TEXT          DEFAULT NULL             COMMENT '用途备注',
  `classroom_id`    INT           DEFAULT NULL             COMMENT '申请教室ID',
  `apply_type`      VARCHAR(20)   NOT NULL DEFAULT '临时使用' COMMENT '申请类型(临时使用/调换课)',
  `week`            INT           NOT NULL DEFAULT 1       COMMENT '使用周次',
  `day_of_week`     INT           NOT NULL                 COMMENT '使用星期(1-7)',
  `time_slot`       VARCHAR(20)   NOT NULL                 COMMENT '使用节次(如"1-2")',
  `status`          VARCHAR(20)   NOT NULL DEFAULT '待审核' COMMENT '状态(待审核/已批准/已拒绝)',
  `audit_comment`   VARCHAR(500)  DEFAULT NULL             COMMENT '审核意见',
  `create_time`     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_app_no` (`app_no`),
  INDEX `idx_applicant_type_id` (`applicant_type`, `applicant_id`),
  INDEX `idx_classroom_id` (`classroom_id`),
  INDEX `idx_status` (`status`),
  INDEX `idx_week` (`week`, `day_of_week`),
  CONSTRAINT `fk_application_classroom` FOREIGN KEY (`classroom_id`) REFERENCES `classroom`(`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='临时使用申请表';

-- =============================================================
-- 9. 报修单表
-- =============================================================
DROP TABLE IF EXISTS `repair`;
CREATE TABLE `repair` (
  `id`                INT           NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
  `repair_no`         VARCHAR(32)   NOT NULL                 COMMENT '报修单编号',
  `classroom_id`      INT           DEFAULT NULL             COMMENT '教室ID',
  `equipment_id`      INT           DEFAULT NULL             COMMENT '设备ID',
  `fault_description` TEXT          NOT NULL                 COMMENT '故障描述',
  `reporter_type`     VARCHAR(20)   NOT NULL                 COMMENT '报修人类型(teacher/club/class)',
  `reporter_id`       INT           NOT NULL                 COMMENT '报修人ID',
  `reporter_name`     VARCHAR(50)   NOT NULL                 COMMENT '报修人姓名',
  `reporter_phone`    VARCHAR(20)   DEFAULT NULL             COMMENT '报修人联系电话',
  `report_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报修时间',
  `status`            VARCHAR(20)   NOT NULL DEFAULT '待处理' COMMENT '状态(待处理/处理中/已处理)',
  `audit_time`        DATETIME      DEFAULT NULL             COMMENT '审核时间',
  `repair_time`       DATETIME      DEFAULT NULL             COMMENT '维修时间',
  `repair_desc`       TEXT          DEFAULT NULL             COMMENT '维修描述',
  `handler_id`        INT           DEFAULT NULL             COMMENT '处理人管理员ID',
  `image_url`         VARCHAR(500)  DEFAULT NULL             COMMENT '报修图片URL',
  `create_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time`       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_repair_no` (`repair_no`),
  INDEX `idx_classroom_id` (`classroom_id`),
  INDEX `idx_equipment_id` (`equipment_id`),
  INDEX `idx_status` (`status`),
  INDEX `idx_reporter` (`reporter_type`, `reporter_id`),
  CONSTRAINT `fk_repair_classroom` FOREIGN KEY (`classroom_id`) REFERENCES `classroom`(`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_repair_equipment` FOREIGN KEY (`equipment_id`) REFERENCES `equipment`(`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_repair_handler` FOREIGN KEY (`handler_id`) REFERENCES `admin`(`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报修单表';

-- =============================================================
-- 初始化数据
-- =============================================================

-- 1. 初始化管理员（默认超级管理员：admin/123456）
INSERT INTO `admin` (`admin_no`, `name`, `password`, `phone`, `super_admin`, `status`) VALUES
('admin001', '系统管理员', '123456', '13800138000', 1, 1),
('admin002', '教室管理员张三', '123456', '13800138001', 0, 1);

-- 2. 初始化任课教师
INSERT INTO `teacher` (`teacher_no`, `name`, `password`, `department`, `major`, `course`, `phone`, `email`, `status`) VALUES
('T2020001', '李明', '123456', '计算机工程学院', '计算机科学与技术', 'Java程序设计,数据结构', '13900139001', 'liming@jmu.edu.cn', 1),
('T2020002', '王芳', '123456', '理学院', '数学与应用数学', '高等数学,线性代数', '13900139002', 'wangfang@jmu.edu.cn', 1),
('T2020003', '张伟', '123456', '外国语学院', '英语', '大学英语,英语写作', '13900139003', 'zhangwei@jmu.edu.cn', 1);

-- 3. 初始化学生社团
INSERT INTO `club` (`club_no`, `club_name`, `password`, `leader`, `leader_phone`, `description`, `status`) VALUES
('CLUB001', '计算机协会', '123456', '赵强', '13700137001', '计算机技术交流社团，定期举办编程讲座', 1),
('CLUB002', '机器人社团', '123456', '陈悦', '13700137002', '机器人设计与制作社团', 1),
('CLUB003', '英语角', '123456', '刘洋', '13700137003', '英语口语交流与学习社团', 1);

-- 4. 初始化学生班级
INSERT INTO `student_class` (`class_no`, `department`, `password`, `major`, `grade`, `monitor`, `monitor_phone`, `status`) VALUES
('CS2401', '计算机工程学院', '123456', '计算机科学与技术', '2024级', '孙浩然', '13600136001', 1),
('CS2402', '计算机工程学院', '123456', '软件工程', '2024级', '周思雨', '13600136002', 1),
('MATH2401', '理学院', '123456', '数学与应用数学', '2024级', '吴昊天', '13600136003', 1);

-- 5. 初始化教室
INSERT INTO `classroom` (`room_no`, `campus`, `building`, `capacity`, `status`, `description`) VALUES
('A101', '主校区', '教学楼A', 60, '可用', '标准多媒体教室，配备投影仪和电脑'),
('A102', '主校区', '教学楼A', 60, '可用', '标准多媒体教室'),
('A201', '主校区', '教学楼A', 80, '可用', '大型多媒体教室'),
('B101', '主校区', '教学楼B', 45, '可用', '小型多媒体教室'),
('B102', '主校区', '教学楼B', 45, '可用', '小型多媒体教室'),
('C101', '东校区', '教学楼C', 100, '可用', '阶梯多媒体教室'),
('C201', '东校区', '教学楼C', 120, '维护中', '大型阶梯教室，设备维护中');

-- 6. 初始化多媒体设备
INSERT INTO `equipment` (`equipment_no`, `equipment_name`, `classroom_id`, `status`, `purchase_date`, `description`) VALUES
('PROJ-A101-001', '投影仪(爱普生CB-2055)', 1, '正常', '2023-09-01', '爱普生高清投影仪'),
('PC-A101-001', '教师电脑(联想ThinkCentre)', 1, '正常', '2023-09-01', '联想教师用台式电脑'),
('MIC-A101-001', '无线话筒', 1, '正常', '2023-09-01', '无线麦克风系统'),
('SCREEN-A101-001', '电动幕布', 1, '正常', '2023-09-01', '100寸电动投影幕布'),
('PROJ-A102-001', '投影仪(松下PT-X426C)', 2, '正常', '2023-09-01', '松下高清投影仪'),
('PC-A102-001', '教师电脑(联想ThinkCentre)', 2, '故障报修中', '2023-09-01', '联想教师用台式电脑，键盘故障'),
('PROJ-B101-001', '投影仪(爱普生CB-U42)', 4, '正常', '2024-03-01', '爱普生4K高清投影仪'),
('PC-C101-001', '教师电脑(戴尔OptiPlex)', 6, '正常', '2024-03-01', '戴尔教师用台式电脑');

-- 7. 初始化课表数据（2025-2026学年第一学期）
INSERT INTO `schedule` (`course_no`, `course_name`, `department`, `major`, `class_name`, `student_count`, `total_weeks`, `week_type`, `day_of_week`, `time_slot`, `teacher_id`, `classroom_id`, `semester`, `academic_year`) VALUES
('CS101', 'Java程序设计', '计算机工程学院', '计算机科学与技术', 'CS2401', 45, 16, '全周', 1, '1-2', 1, 1, '第一学期', '2025-2026'),
('CS102', '数据结构', '计算机工程学院', '软件工程', 'CS2402', 42, 16, '全周', 3, '3-4', 1, 2, '第一学期', '2025-2026'),
('MATH101', '高等数学', '理学院', '数学与应用数学', 'MATH2401', 38, 16, '全周', 2, '1-2', 2, 1, '第一学期', '2025-2026'),
('MATH102', '线性代数', '理学院', '数学与应用数学', 'MATH2401', 38, 16, '全周', 4, '5-6', 2, 4, '第一学期', '2025-2026'),
('ENG101', '大学英语', '外国语学院', '英语', 'CS2401,CS2402', 87, 16, '单周', 5, '3-4', 3, 6, '第一学期', '2025-2026'),
('CS103', '操作系统', '计算机工程学院', '计算机科学与技术', 'CS2401', 45, 16, '全周', 2, '7-8', 1, 2, '第一学期', '2025-2026');

-- 8. 初始化临时使用申请
INSERT INTO `application` (`app_no`, `applicant_type`, `applicant_id`, `applicant_name`, `purpose`, `usage_desc`, `classroom_id`, `apply_type`, `week`, `day_of_week`, `time_slot`, `status`, `audit_comment`) VALUES
('APP20250601001', 'club', 1, '计算机协会', '社团活动', '计算机编程竞赛培训', 1, '临时使用', 10, 3, '7-8', '已批准', '同意使用，请注意保持教室卫生'),
('APP20250601002', 'teacher', 2, '王芳', '补课', '因中秋节调课需要补课', 2, '调换课', 8, 5, '1-2', '待审核', NULL),
('APP20250601003', 'class', 1, 'CS2401', '班会', '班级期中总结会议', 5, '临时使用', 12, 4, '9-10', '已拒绝', '该时间教室已有安排');

-- 9. 初始化报修单
INSERT INTO `repair` (`repair_no`, `classroom_id`, `equipment_id`, `fault_description`, `reporter_type`, `reporter_id`, `reporter_name`, `reporter_phone`, `status`, `audit_time`, `repair_time`, `repair_desc`, `handler_id`) VALUES
('REP20250601001', 2, 6, 'A102教室电脑键盘按键失灵，影响教学使用', 'teacher', 1, '李明', '13900139001', '已处理', '2025-06-01 10:30:00', '2025-06-02 14:00:00', '已更换键盘', 1),
('REP20250601002', 1, 3, 'A101教室无线话筒声音杂音较大', 'teacher', 1, '李明', '13900139001', '处理中', '2025-06-03 09:00:00', NULL, '已检测，等待更换麦克风头', 1),
('REP20250601003', 4, NULL, 'B101教室灯光闪烁', 'club', 1, '赵强', '13700137001', '待处理', '2025-06-05 16:30:00', NULL, NULL, NULL);
