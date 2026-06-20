-- 创建数据库
CREATE DATABASE IF NOT EXISTS boke DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE boke;

-- 用户表
DROP TABLE IF EXISTS boke_user;
CREATE TABLE boke_user (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    username     VARCHAR(50)  NOT NULL UNIQUE COMMENT '登录账号',
    password     VARCHAR(255) NOT NULL COMMENT 'BCrypt 加密密码',
    nickname     VARCHAR(50)  COMMENT '昵称',
    avatar       VARCHAR(500) COMMENT '头像 URL',
    bio          VARCHAR(500) COMMENT '个人简介',
    site_name    VARCHAR(100) COMMENT '站点名称',
    site_intro   VARCHAR(200) COMMENT '站点简介',
    site_create_time DATE     COMMENT '建站时间',
    deleted      TINYINT      DEFAULT 0  COMMENT '逻辑删除',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '用户表';

-- 分类表
DROP TABLE IF EXISTS boke_category;
CREATE TABLE boke_category (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(50)  NOT NULL COMMENT '分类名称',
    description  VARCHAR(200) COMMENT '分类描述',
    sort_order   INT          DEFAULT 0 COMMENT '排序值',
    deleted      TINYINT      DEFAULT 0,
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '分类表';

-- 标签表
DROP TABLE IF EXISTS boke_tag;
CREATE TABLE boke_tag (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(50)  NOT NULL COMMENT '标签名称',
    deleted      TINYINT      DEFAULT 0,
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '标签表';

-- 文章表
DROP TABLE IF EXISTS boke_article;
CREATE TABLE boke_article (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    title        VARCHAR(200) NOT NULL COMMENT '文章标题',
    content      LONGTEXT     NOT NULL COMMENT 'Markdown 原文',
    summary      VARCHAR(500) COMMENT '文章简介',
    category_id  BIGINT       COMMENT '所属分类 ID',
    cover_image  VARCHAR(500) COMMENT '封面图 URL',
    status       TINYINT      DEFAULT 0 COMMENT '0=草稿, 1=已发布',
    view_count   INT          DEFAULT 0 COMMENT '阅读量',
    is_top       TINYINT      DEFAULT 0 COMMENT '0=否, 1=置顶',
    deleted      TINYINT      DEFAULT 0,
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '文章表';

-- 文章-标签关联表
DROP TABLE IF EXISTS boke_article_tag;
CREATE TABLE boke_article_tag (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    article_id   BIGINT       NOT NULL COMMENT '文章 ID',
    tag_id       BIGINT       NOT NULL COMMENT '标签 ID',
    UNIQUE KEY uk_article_tag (article_id, tag_id),
    KEY idx_tag_id (tag_id)
) COMMENT '文章标签关联表';

-- ========== 初始数据 ==========

-- 管理员账号: admin / admin123 (BCrypt 加密)
INSERT INTO boke_user (username, password, nickname, site_name, site_intro, bio)
VALUES ('admin', '$2a$10$C1UghHkbQ.tp8kbC0Qp.ku6feyh2g3V4vr742OdMxusAs/.4.M0Pa', '博主', '简约博客', '记录技术与生活', '一个热爱技术的程序员');

-- 示例分类
INSERT INTO boke_category (name, description, sort_order) VALUES
('技术笔记', '技术相关文章与笔记', 1),
('生活随笔', '日常生活记录与感悟', 2),
('学习心得', '学习过程中的收获与总结', 3);

-- 示例标签
INSERT INTO boke_tag (name) VALUES
('Java'), ('Vue'), ('SpringBoot'), ('前端'), ('后端'), ('日常');

-- 示例文章1
INSERT INTO boke_article (title, content, summary, category_id, status, view_count, is_top)
VALUES (
'SpringBoot 入门指南',
'## 什么是 SpringBoot？\n\nSpringBoot 是 Spring 框架的一个子项目，旨在简化 Spring 应用的初始搭建和开发过程。\n\n## 核心特性\n\n- **自动配置**：根据依赖自动配置 Spring 应用\n- **起步依赖**：整合常用依赖，简化 Maven 配置\n- **嵌入式服务器**：内嵌 Tomcat、Jetty 等\n\n## 快速开始\n\n```java\n@SpringBootApplication\npublic class DemoApplication {\n    public static void main(String[] args) {\n        SpringApplication.run(DemoApplication.class, args);\n    }\n}\n```\n\n> SpringBoot 让开发变得简单高效。',
'SpringBoot 核心特性与快速入门教程',
1, 1, 128, 1);

-- 示例文章2
INSERT INTO boke_article (title, content, summary, category_id, status, view_count, is_top)
VALUES (
'Vue3 组合式 API 笔记',
'## 组合式 API\n\nVue3 引入了组合式 API（Composition API），让我们可以更灵活地组织组件逻辑。\n\n### setup 函数\n\n```vue\n<script setup>\nimport { ref, onMounted } from ''vue''\n\nconst count = ref(0)\n\nonMounted(() => {\n  console.log(''组件已挂载'')\n})\n</script>\n```\n\n### 响应式数据\n\n- `ref`：用于基本类型\n- `reactive`：用于对象类型\n\n组合式 API 让代码复用更加方便。',
'Vue3 Composition API 学习笔记与示例',
1, 1, 85, 0);

-- 示例文章3
INSERT INTO boke_article (title, content, summary, category_id, status, view_count, is_top)
VALUES (
'周末爬山记',
'## 又是一个晴朗的周末\n\n今天和朋友一起去爬了城市附近的山，空气清新，心情舒畅。\n\n### 沿途风景\n\n山路两旁开满了野花，偶尔能听到鸟叫声。爬到半山腰的时候，回头望去，整个城市尽收眼底。\n\n### 登顶感悟\n\n> 登高望远，心旷神怡。\n\n生活不只有代码，还有诗和远方。偶尔放下键盘，出去走走，会发现世界比想象中更美好。',
'周末登山记录与随想',
2, 1, 56, 0);

-- 示例文章4
INSERT INTO boke_article (title, content, summary, category_id, status, view_count, is_top)
VALUES (
'MyBatis-Plus 使用总结',
'## MyBatis-Plus 简介\n\nMyBatis-Plus 是 MyBatis 的增强工具，提供了丰富的 CRUD 操作。\n\n### 常用注解\n\n| 注解 | 用途 |\n|------|------|\n| `@TableName` | 表名映射 |\n| `@TableId` | 主键 |\n| `@TableField` | 字段映射 |\n| `@TableLogic` | 逻辑删除 |\n\n### 条件构造器\n\n```java\nQueryWrapper<User> wrapper = new QueryWrapper<>();\nwrapper.eq(\"username\", \"admin\");\nUser user = userMapper.selectOne(wrapper);\n```\n\nMyBatis-Plus 大大减少了 SQL 编写量。',
'MyBatis-Plus 常用功能与注解总结',
1, 1, 92, 0);

-- 示例文章5
INSERT INTO boke_article (title, content, summary, category_id, status, view_count, is_top)
VALUES (
'2024 年终总结',
'## 回顾这一年\n\n转眼间 2024 年就要结束了，是时候做个总结了。\n\n### 技术成长\n\n- 深入学习了 SpringBoot 和 Vue3\n- 完成了个人博客系统的开发\n- 阅读了《深入理解 Java 虚拟机》\n\n### 生活点滴\n\n这一年去了三个城市旅行，拍了无数照片，认识了很多有趣的朋友。\n\n### 新年计划\n\n1. 学习 Go 语言\n2. 完成一个开源项目\n3. 坚持每周运动\n\n> 未来可期，继续前行。',
'2024 年度回顾与新年展望',
3, 1, 45, 0);

-- 关联文章和标签
INSERT INTO boke_article_tag (article_id, tag_id) VALUES
(1, 1), (1, 3), (1, 5),
(2, 2), (2, 4),
(3, 6),
(4, 1), (4, 3),
(5, 6);
