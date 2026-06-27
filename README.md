# 多媒体教室管理系统 (MCMS)

基于 **Spring Boot 2.7 + Vue 2 + Element UI + MySQL** 的多媒体教室管理系统。

## 功能模块

- **教室管理** — 教室信息增删改查
- **设备管理** — 多媒体设备信息管理
- **课表管理** — 排课与课表查看
- **临时使用申请** — 教室临时借用审批流程
- **报修管理** — 设备故障报修与维修跟踪
- **多角色登录** — 管理员、教师、社团、班级四级用户

## 技术栈

| 层级 | 技术 |
|------|------|
| 前端 | Vue 2.7 + Element UI 2.15 + ECharts 5.4 |
| 后端 | Spring Boot 2.7.18 + MyBatis-Plus 3.5.5 |
| 数据库 | MySQL 8.0+ |
| 认证 | JWT (JJWT 0.12.3) |
| 构建 | Maven + npm |

## 快速开始

### 前置要求

- JDK 17+
- Maven 3.8+
- Node.js 16+
- MySQL 8.0+

### 1. 数据库初始化

```sql
source database/init.sql
```

### 2. 后端启动

```bash
cd backend

# 方式一：直接运行
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# 方式二：打包运行
mvn clean package -DskipTests
java -jar target/mcms-backend-1.0.0.jar
```

### 3. 环境变量配置

支持通过环境变量覆盖默认配置（推荐生产环境使用）：

| 变量名 | 说明 | 默认值 |
|--------|------|--------|
| `DB_URL` | 数据库连接地址 | `jdbc:mysql://localhost:3306/mcms_db?...` |
| `DB_USERNAME` | 数据库用户名 | `root` |
| `DB_PASSWORD` | 数据库密码 | **必填** |
| `JWT_SECRET` | JWT 签名密钥 | **必填** |
| `JWT_EXPIRATION` | Token 过期时间(ms) | `86400000` |

参考 `.env.example` 文件。

### 4. 前端启动

```bash
cd frontend
npm install
npm run serve
```

前端默认运行在 `http://localhost:3000`，自动代理 API 请求到后端 `http://localhost:8080`。

### 默认账号

初始化测试数据包含以下账号（**仅供开发测试使用，请及时修改密码**）：

- 超级管理员：`admin001` / `123456`
- 教师：`T2020001` / `123456`
- 社团：`CLUB001` / `123456`
- 班级：`CS2401` / `123456`

## 项目结构

```
mcms/
├── backend/                  # 后端 (Spring Boot + Maven)
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/jmu/hxq/mcms/
│   │   │   │   ├── config/       # 配置类
│   │   │   │   ├── common/       # 公共类 (Result, JwtUtil, 异常处理)
│   │   │   │   ├── interceptor/  # 拦截器
│   │   │   │   ├── controller/   # 控制层
│   │   │   │   ├── service/      # 业务层
│   │   │   │   ├── mapper/       # 数据访问层
│   │   │   │   ├── entity/       # 实体类
│   │   │   │   └── dto/          # 数据传输对象
│   │   │   └── resources/
│   │   │       ├── mapper/       # MyBatis XML 映射文件
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
├── frontend/                 # 前端 (Vue 2 + Element UI)
│   ├── src/
│   │   ├── views/           # 页面组件
│   │   ├── router/          # 路由
│   │   ├── store/           # Vuex 状态管理
│   │   └── utils/           # 工具函数
│   └── package.json
├── database/                 # 数据库脚本
│   └── init.sql
├── er-diagram/               # ER 图
├── .gitignore
├── .env.example
└── README.md
```

## License

本项目为个人课程设计作品，仅供学习参考。
