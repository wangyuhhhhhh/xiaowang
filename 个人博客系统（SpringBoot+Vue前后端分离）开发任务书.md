# 简约风个人博客系统 — 开发任务书（优化版）

> 本文档面向 AI 开发，结构清晰、层级明确，可直接作为开发依据。

---

## 一、项目基本信息

| 项目 | 内容 |
|------|------|
| 项目名称 | 简约风个人博客系统 |
| 开发模式 | 前后端分离 |
| 项目用途 | 个人日常记录、博文发布、生活随笔、内容沉淀 |
| 风格定位 | 极简文艺风、大量留白、低饱和度浅色系、无冗余特效 |
| 适配要求 | PC 优先，兼容移动端自适应 |

---

## 二、技术栈详表

### 2.1 后端

| 技术 | 版本/说明 |
|------|----------|
| JDK | 17 |
| SpringBoot | 3.2.12 |
| Maven | 3.8+ |
| MyBatis-Plus | 3.5.x |
| MySQL | 8.0+ |
| Knife4j | 4.5.0（适配 SpringBoot 3.2.x） |
| Lombok | 最新 |
| 工具库 | Hutool（可选），Jackson（JSON处理） |

### 2.2 前端

| 技术 | 版本/说明 |
|------|----------|
| Vue | 3.4+ |
| Vite | 5.x |
| Element Plus | 最新版 |
| Vue Router | 4.x |
| Pinia | 2.x |
| Axios | 1.x |
| Markdown 编辑器 | v-md-editor 或 md-editor-v3 |
| 代码高亮 | highlight.js（随 Markdown 渲染） |

---

## 三、项目目录结构

### 3.1 后端目录 `boke-api/`

```
boke-api/
├── pom.xml
├── src/main/java/com/boke/
│   ├── BokeApplication.java              # 启动类
│   ├── common/
│   │   ├── Result.java                    # 统一返回封装
│   │   ├── PageResult.java                # 分页返回封装
│   │   ├── BusinessException.java         # 业务异常类
│   │   └── GlobalExceptionHandler.java    # 全局异常处理
│   ├── config/
│   │   ├── WebMvcConfig.java              # 跨域+静态资源配置
│   │   ├── MyBatisPlusConfig.java         # MP 分页+乐观锁配置
│   │   └── Knife4jConfig.java             # Swagger 文档配置
│   ├── entity/
│   │   ├── User.java
│   │   ├── Article.java
│   │   ├── Category.java
│   │   ├── Tag.java
│   │   └── ArticleTag.java
│   ├── mapper/                            # Mapper 接口
│   │   ├── UserMapper.java
│   │   ├── ArticleMapper.java
│   │   ├── CategoryMapper.java
│   │   ├── TagMapper.java
│   │   └── ArticleTagMapper.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── ArticleService.java
│   │   ├── CategoryService.java
│   │   └── TagService.java
│   ├── service/impl/                      # 服务实现
│   ├── controller/
│   │   ├── admin/                         # 后台管理接口
│   │   │   ├── AdminUserController.java
│   │   │   ├── AdminArticleController.java
│   │   │   ├── AdminCategoryController.java
│   │   │   ├── AdminTagController.java
│   │   │   └── AdminDashboardController.java  # 数据统计
│   │   └── front/                         # 前台展示接口
│   │       ├── FrontArticleController.java
│   │       ├── FrontCategoryController.java
│   │       └── FrontTagController.java
│   ├── interceptor/
│   │   └── LoginInterceptor.java          # 后台登录拦截
│   └── util/
│       ├── JwtUtil.java                   # JWT 工具
│       ├── PasswordUtil.java              # 密码加密工具
│       └── StringUtil.java                # 字符串工具
├── src/main/resources/
│   ├── application.yml
│   ├── application-dev.yml
│   └── application-prod.yml
└── sql/
    └── init.sql                           # 建表+初始数据
```

### 3.2 前端目录 `boke-web/`

```
boke-web/
├── index.html
├── vite.config.js
├── package.json
├── src/
│   ├── main.js
│   ├── App.vue
│   ├── router/
│   │   └── index.js                        # 路由配置（懒加载）
│   ├── stores/
│   │   ├── user.js                         # 用户登录态
│   │   └── app.js                          # 站点全局信息
│   ├── api/
│   │   ├── request.js                      # Axios 封装
│   │   ├── article.js                      # 文章 API
│   │   ├── category.js                     # 分类 API
│   │   ├── tag.js                          # 标签 API
│   │   └── user.js                         # 用户 API
│   ├── views/
│   │   ├── front/                          # 前台页面
│   │   │   ├── Home.vue                    # 首页
│   │   │   ├── ArticleDetail.vue           # 文章详情
│   │   │   ├── CategoryArchive.vue         # 分类归档
│   │   │   ├── TagArchive.vue              # 标签归档
│   │   │   ├── SearchResult.vue            # 搜索结果
│   │   │   └── About.vue                   # 关于我
│   │   └── admin/                          # 后台页面
│   │       ├── Login.vue                   # 登录
│   │       ├── Dashboard.vue               # 数据看板
│   │       ├── ArticleList.vue             # 文章列表
│   │       ├── ArticleEdit.vue             # 新增/编辑文章（Markdown）
│   │       ├── CategoryList.vue            # 分类管理
│   │       ├── TagList.vue                 # 标签管理
│   │       └── Profile.vue                 # 个人信息设置
│   ├── components/
│   │   ├── FrontNavBar.vue                 # 前台导航栏
│   │   ├── Sidebar.vue                     # 侧边栏（热门/分类/标签云）
│   │   ├── ArticleCard.vue                 # 文章卡片
│   │   ├── Pagination.vue                  # 分页组件
│   │   └── EmptyState.vue                  # 空数据/404 占位
│   ├── styles/
│   │   ├── global.css                      # 全局样式
│   │   └── variables.css                   # 主题变量（色板）
│   └── utils/
│       └── helpers.js                      # 工具函数
```

---

## 四、数据库设计（完整字段表）

### 4.1 用户表 `boke_user`

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | bigint | 主键自增 | |
| username | varchar(50) | UNIQUE, NOT NULL | 登录账号 |
| password | varchar(255) | NOT NULL | BCrypt 加密 |
| nickname | varchar(50) | | 昵称 |
| avatar | varchar(500) | | 头像 URL |
| bio | varchar(500) | | 个人简介 |
| site_name | varchar(100) | | 站点名称 |
| site_intro | varchar(200) | | 站点简介 |
| site_create_time | date | | 建站时间 |
| deleted | tinyint | DEFAULT 0 | 逻辑删除 |
| create_time | datetime | | 创建时间 |
| update_time | datetime | | 更新时间 |

### 4.2 分类表 `boke_category`

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | bigint | 主键自增 | |
| name | varchar(50) | NOT NULL | 分类名称 |
| description | varchar(200) | | 分类描述 |
| sort_order | int | DEFAULT 0 | 排序值（升序） |
| deleted | tinyint | DEFAULT 0 | |
| create_time | datetime | | |
| update_time | datetime | | |

### 4.3 标签表 `boke_tag`

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | bigint | 主键自增 | |
| name | varchar(50) | NOT NULL | 标签名称 |
| deleted | tinyint | DEFAULT 0 | |
| create_time | datetime | | |
| update_time | datetime | | |

### 4.4 文章表 `boke_article`

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | bigint | 主键自增 | |
| title | varchar(200) | NOT NULL | 文章标题 |
| content | longtext | NOT NULL | Markdown 原文 |
| summary | varchar(500) | | 文章简介 |
| category_id | bigint | | 所属分类 ID |
| cover_image | varchar(500) | | 封面图 |
| status | tinyint | DEFAULT 0 | 0=草稿, 1=已发布 |
| view_count | int | DEFAULT 0 | 阅读量 |
| is_top | tinyint | DEFAULT 0 | 0=否, 1=置顶 |
| deleted | tinyint | DEFAULT 0 | |
| create_time | datetime | | |
| update_time | datetime | | |

### 4.5 文章-标签关联表 `boke_article_tag`

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| id | bigint | 主键自增 | |
| article_id | bigint | NOT NULL | 文章 ID |
| tag_id | bigint | NOT NULL | 标签 ID |

> 索引：`uk_article_tag` UNIQUE(article_id, tag_id)，`idx_tag_id`(tag_id)

### 4.6 ER 关系

```
User(1) → 博主单人，无多用户
Category(1) → Article(N)
Tag(M) ←→ Article(N)  通过 article_tag 多对多
```

---

## 五、API 接口设计（完整路径和出入参）

### 5.1 后台接口（需登录）— 统一前缀 `/api/admin`

| 模块 | 方法 | 路径 | 说明 | 请求体/参数 | 返回 |
|------|------|------|------|------------|------|
| 登录 | POST | `/api/admin/login` | 登录 | `{username, password}` | `{token, userInfo}` |
| 退出 | POST | `/api/admin/logout` | 退出 | - | `{success}` |
| 用户 | GET | `/api/admin/user/info` | 获取个人信息 | - | `{nickname,avatar,bio,...}` |
| 用户 | PUT | `/api/admin/user/info` | 更新个人信息 | `{nickname,avatar,bio,...}` | `{success}` |
| 用户 | PUT | `/api/admin/user/password` | 修改密码 | `{oldPwd, newPwd}` | `{success}` |
| 文章 | GET | `/api/admin/article/list` | 文章列表(分页) | `page,size,keyword,status` | `PageResult<Article>` |
| 文章 | GET | `/api/admin/article/{id}` | 文章详情 | - | `Article` |
| 文章 | POST | `/api/admin/article` | 新增文章 | `{title,content,summary,categoryId,tags,status}` | `{id}` |
| 文章 | PUT | `/api/admin/article/{id}` | 编辑文章 | `{title,content,summary,categoryId,tags,status}` | `{success}` |
| 文章 | DELETE | `/api/admin/article/{id}` | 删除(逻辑) | - | `{success}` |
| 文章 | PUT | `/api/admin/article/{id}/status` | 切换发布/草稿 | `{status}` | `{success}` |
| 分类 | GET | `/api/admin/category/list` | 分类列表 | - | `List<Category>` |
| 分类 | POST | `/api/admin/category` | 新增分类 | `{name,description,sortOrder}` | `{id}` |
| 分类 | PUT | `/api/admin/category/{id}` | 编辑分类 | `{name,description,sortOrder}` | `{success}` |
| 分类 | DELETE | `/api/admin/category/{id}` | 删除 | - | `{success}` |
| 标签 | GET | `/api/admin/tag/list` | 标签列表 | - | `List<Tag>` |
| 标签 | POST | `/api/admin/tag` | 新增标签 | `{name}` | `{id}` |
| 标签 | DELETE | `/api/admin/tag/{id}` | 删除 | - | `{success}` |
| 统计 | GET | `/api/admin/dashboard` | 数据统计 | - | `{articleCount, categoryCount, tagCount, totalViews}` |

### 5.2 前台接口（无需登录）— 统一前缀 `/api/front`

| 模块 | 方法 | 路径 | 说明 | 参数 | 返回 |
|------|------|------|------|------|------|
| 文章 | GET | `/api/front/article/list` | 已发布文章列表(分页) | `page,size,categoryId,tagId,keyword` | `PageResult<ArticleVO>` |
| 文章 | GET | `/api/front/article/{id}` | 文章详情 | - | `ArticleVO（含上下篇）` |
| 分类 | GET | `/api/front/category/list` | 分类列表(含文章数) | - | `List<CategoryVO>` |
| 标签 | GET | `/api/front/tag/list` | 标签列表(含文章数) | - | `List<TagVO>` |
| 标签 | GET | `/api/front/tag/cloud` | 标签云(权重数据) | - | `List<TagCloudVO>` |
| 站点 | GET | `/api/front/site/info` | 站点信息 | - | `{siteName,siteIntro,bio,...}` |
| 文章 | GET | `/api/front/article/hot` | 热门文章(top5) | - | `List<SimpleArticle>` |

### 5.3 统一返回格式 `Result<T>`

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

状态码定义：

| code | 说明 |
|------|------|
| 200 | 成功 |
| 400 | 参数错误 |
| 401 | 未登录/Token 过期 |
| 403 | 无权限 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

### 5.4 分页返回格式 `PageResult<T>`

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "records": [],
    "total": 100,
    "page": 1,
    "size": 10,
    "pages": 10
  }
}
```

---

## 六、前端路由设计

### 6.1 前台路由（前缀 `/`）

| 路径 | 组件 | 说明 |
|------|------|------|
| `/` | Home.vue | 博客首页 |
| `/article/:id` | ArticleDetail.vue | 文章详情 |
| `/category` | CategoryArchive.vue | 分类归档 |
| `/tag` | TagArchive.vue | 标签归档 |
| `/search` | SearchResult.vue | 搜索结果 |
| `/about` | About.vue | 关于我 |

### 6.2 后台路由（前缀 `/admin`）

| 路径 | 组件 | 说明 | 权限 |
|------|------|------|------|
| `/admin/login` | Login.vue | 登录页 | 无 |
| `/admin/dashboard` | Dashboard.vue | 数据看板 | 需登录 |
| `/admin/articles` | ArticleList.vue | 文章管理 | 需登录 |
| `/admin/article/edit/:id?` | ArticleEdit.vue | 新增/编辑文章 | 需登录 |
| `/admin/categories` | CategoryList.vue | 分类管理 | 需登录 |
| `/admin/tags` | TagList.vue | 标签管理 | 需登录 |
| `/admin/profile` | Profile.vue | 个人信息 | 需登录 |
| `/admin` | 重定向到 `/admin/dashboard` | - | - |

> 后台路由统一通过导航守卫检查 Token，未登录重定向到 `/admin/login`。

---

## 七、前端组件树

```
App.vue
├── 前台布局（/ 路径下）
│   ├── FrontNavBar.vue             # 顶部导航 + 搜索框
│   ├── <router-view>
│   │   ├── Home.vue
│   │   │   ├── ArticleCard.vue × N
│   │   │   └── Pagination.vue
│   │   ├── ArticleDetail.vue       # Markdown 渲染 + 上下篇
│   │   ├── CategoryArchive.vue
│   │   ├── TagArchive.vue
│   │   └── About.vue
│   └── Sidebar.vue
│       ├── 个人简介
│       ├── 热门文章（ArticleCard 简版）
│       ├── 分类统计
│       └── 标签云
│
├── 后台布局（/admin 路径下，排除 login）
│   ├── AdminLayout.vue（侧栏菜单 + 顶部 + 内容区）
│   │   ├── Dashboard.vue            # 统计卡片
│   │   ├── ArticleList.vue
│   │   │   └── EmptyState.vue
│   │   ├── ArticleEdit.vue          # Markdown 编辑器
│   │   ├── CategoryList.vue
│   │   ├── TagList.vue
│   │   └── Profile.vue
│   └── Login.vue                    # 独立无布局
```

---

## 八、Pinia Store 设计

### 8.1 user store

```js
// stores/user.js
state: () => ({
  token: null,
  userInfo: null,   // {nickname, avatar, bio, siteName, ...}
  isLoggedIn: false
})
actions: {
  login(credentials)       // POST /api/admin/login → 存 token + userInfo
  logout()                 // 清除 token + userInfo
  fetchUserInfo()          // GET /api/admin/user/info → 更新 userInfo
  updateUserInfo(data)     // PUT /api/admin/user/info
}
```

### 8.2 app store（站点全局信息）

```js
// stores/app.js
state: () => ({
  siteInfo: null,          // {siteName, siteIntro, bio, avatar, ...}
  hotArticles: [],         // 热门文章列表
  categoryStats: [],       // 分类统计 [{name, count}]
  tags: []                 // 标签云 [{name, count}]
})
actions: {
  fetchSiteInfo()          // GET /api/front/site/info
  fetchSidebarData()       // 批量获取侧边栏数据
}
```

---

## 九、UI 设计规范细化

### 9.1 色板

| 用途 | 色值 | 说明 |
|------|------|------|
| 背景色 | `#f5f5f5` | 页面底色 |
| 卡片/内容区 | `#ffffff` | 卡片白 |
| 主文字 | `#2c3e50` | 正文 |
| 次级文字 | `#7f8c8d` | 辅助/时间/标签 |
| 主题色 | `#409eff` | Element Plus 默认蓝 |
| 分割线 | `#ebeef5` | 分隔 |
| 标签底色 | `#ecf5ff` | 标签浅蓝背景 |

### 9.2 间距规范

- 页面左右留白：`120px`（PC），移动端 `16px`
- 卡片内边距：`24px`
- 卡片间距：`20px`
- 行高：`1.75`
- 文章内容最大宽度：`800px`

### 9.3 圆角规范

- 卡片圆角：`8px`
- 按钮圆角：`4px`
- 标签圆角：`4px`

---

## 十、开发顺序（按阶段执行，每阶段完成后进入下一阶段）

### 阶段一：项目骨架搭建
1. 后端：创建 SpringBoot 项目，pom.xml 依赖，application.yml 配置，启动类
2. 后端：统一返回 Result、全局异常、跨域配置、MP 配置、Knife4j 配置
3. 后端：各 entity 实体类、mapper 接口（BaseMapper）、SQL 初始化脚本
4. 前端：Vite 创建项目，安装依赖，axios 封装，路由配置，全局样式

### 阶段二：核心功能（文章+分类+标签 CRUD）
1. 后端：CategoryController CRUD + Service
2. 后端：TagController CRUD + Service
3. 后端：ArticleController CRUD + 文章-标签关联处理
4. 前端：后台文章列表、文章编辑（Markdown 编辑器）
5. 前端：后台分类管理、标签管理页面

### 阶段三：前台展示
1. 后端：前台接口（文章列表、详情、分类、标签、搜索）
2. 前端：首页、文章详情（Markdown 渲染 + 代码高亮）
3. 前端：分类归档、标签云、关于我、搜索
4. 前端：侧边栏组件（热门、分类统计、标签云）

### 阶段四：登录 + 权限 + 数据统计
1. 后端：JWT 登录接口、LoginInterceptor 拦截器
2. 前端：登录页面、Token 持久化、导航守卫
3. 后端：Dashboard 统计接口
4. 前端：数据看板页面
5. 前端：个人信息设置页面

### 阶段五：打磨收尾
1. PC 响应式适配和细节调整
2. 数据库初始数据（管理员账号 admin/admin123 + 3-5 篇示例文章）
3. 部署文档（本地运行步骤 + 打包说明）

---

## 十一、初始数据要求（SQL 自带）

- 管理员账号：`admin` / `admin123`（BCrypt 加密）
- 博客昵称：`博主`，站点名称：`简约博客`
- 示例分类：`技术笔记`、`生活随笔`、`学习心得`
- 示例标签：`Java`、`Vue`、`SpringBoot`、`前端`、`后端`、`日常`
- 示例文章：3-5 篇（覆盖不同分类和标签，包含 Markdown 格式标题/代码块/列表/引用）

---

## 十二、关键配置备忘

### 12.1 application.yml

```yaml
server:
  port: 8080
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/boke?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
    username: root
    password: root
  jackson:
    date-format: yyyy-MM-dd HH:mm:ss
    time-zone: Asia/Shanghai
mybatis-plus:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # dev 环境
  global-config:
    db-config:
      logic-delete-field: deleted
      logic-delete-value: 1
      logic-not-delete-value: 0
knife4j:
  enable: true
```

### 12.2 JWT 配置

```yaml
boke:
  jwt:
    secret: boke-jwt-secret-key-2024
    expire: 86400  # 24小时，单位秒
```

### 12.3 vite.config.js 代理

```js
server: {
  port: 3000,
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true
    }
  }
}
```

---

## 十三、禁止/约束项（重申）

- ❌ 无用户注册、评论、点赞、关注、消息通知
- ❌ 无权限多级管理、日志审计、文件云存储
- ❌ 无复杂动画、动态背景、弹窗广告
- ❌ 无过度封装，保持轻量
- ✅ 只做「博主发文 + 访客阅读」核心闭环

---

## 十四、交付产物清单

| 序号 | 产物 | 说明 |
|------|------|------|
| 1 | `boke-api/` 完整源码 | 后端 SpringBoot 项目 |
| 2 | `boke-web/` 完整源码 | 前端 Vue3 项目 |
| 3 | `boke-api/sql/init.sql` | 建表+初始数据 |
| 4 | `部署文档.md` | 环境要求+运行步骤 |
| 5 | `README.md` | 项目简介+功能清单 |
