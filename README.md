---
AIGC:
    Label: "1"
    ContentProducer: 001191440300708461136T1XGW3
    ProduceID: 0fffc190bfda3aecac8433cbbd140ef4_abd26c6b6fb111f1897e5254002afed2
    ReservedCode1: a23XjPSFKz0Y+sehYqbe4we/+ENWK4lexj+oXq28m58kr8j9048gab7h1HNn0TpCvQryToCyPxbuqNA6F5AXJ80Lx87s1vU3UpgcnYg7qgnn6/Qy3MiWlgvz5NiIEYiRTd/whhat4Tkdc6H2wFY1+3wnzJhknXqQa0XrCdXda3YmNmcRXP6/QaqyuWg=
    ContentPropagator: 001191440300708461136T1XGW3
    PropagateID: 0fffc190bfda3aecac8433cbbd140ef4_abd26c6b6fb111f1897e5254002afed2
    ReservedCode2: a23XjPSFKz0Y+sehYqbe4we/+ENWK4lexj+oXq28m58kr8j9048gab7h1HNn0TpCvQryToCyPxbuqNA6F5AXJ80Lx87s1vU3UpgcnYg7qgnn6/Qy3MiWlgvz5NiIEYiRTd/whhat4Tkdc6H2wFY1+3wnzJhknXqQa0XrCdXda3YmNmcRXP6/QaqyuWg=
---

# 睡眠健康管理系统 (Sleep Health System)

> **大三用 AI 五分钟写一个 Java 期末作业**

一个基于 Spring Boot 的睡眠健康管理 Web 应用，帮助用户记录、分析睡眠数据，制定睡眠计划，并提供助眠音乐和睡眠科普文章。

## 功能模块

- **用户管理**：注册、登录、个人信息维护
- **睡眠记录**：记录每日入睡/起床时间、睡眠时长及质量评分
- **睡眠计划**：制定个性化睡眠计划，追踪达标情况
- **助眠音乐**：提供白噪音、自然声、轻音乐等助眠资源
- **睡眠文章**：睡眠常识、改善方法、误区辟谣等科普内容
- **留言反馈**：用户留言与管理端回复

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 1.8 | 开发语言 |
| Spring Boot | 2.7.18 | 后端框架 |
| MyBatis | 2.2.2 | ORM 框架 |
| Thymeleaf | — | 模板引擎 |
| Druid | 1.2.16 | 数据库连接池 |
| MySQL | 8.0+ | 数据库 |
| Maven | — | 构建工具 |

## 快速开始

### 环境要求

- JDK 1.8+
- MySQL 8.0+
- Maven 3.6+

### 数据库初始化

1. 在 MySQL 中执行 `db/init.sql` 创建数据库和表结构（包含示例数据）：

```bash
# 使用 MySQL 命令行
mysql -u root -p < db/init.sql

# 或在 Navicat Premium 中打开 init.sql 直接执行
```

2. 如需仅建表（不含示例数据），请使用 `db/init.example.sql`。

### 配置文件

1. 复制示例配置文件并修改为你的数据库连接信息：

```bash
cp src/main/resources/application.example.yml src/main/resources/application.yml
```

2. 编辑 `application.yml`，填入你的 MySQL 用户名和密码：

```yaml
spring:
  datasource:
    username: your_db_username    # 改为实际用户名
    password: your_db_password    # 改为实际密码
    druid:
      stat-view-servlet:
        login-username: your_druid_username   # 改为 Druid 监控用户名
        login-password: your_druid_password   # 改为 Druid 监控密码
```

### 启动项目

```bash
# 编译打包
mvn clean package -DskipTests

# 运行
java -jar target/sleep-helper-1.0.0.jar

# 或直接使用 Maven 插件运行
mvn spring-boot:run
```

启动后访问：`http://localhost:8080/sleep-helper`

### Druid 监控

访问：`http://localhost:8080/sleep-helper/druid/`，使用 `application.yml` 中配置的 Druid 用户名和密码登录。

## 项目结构

```
sleep-health-system
├── db/                          # 数据库脚本
│   ├── init.sql                 # 完整初始化脚本（含示例数据）
│   └── init.example.sql         # 公开版初始化脚本（仅建表）
├── src/main/java/com/sleep/helper/
│   ├── controller/              # 控制器层
│   ├── service/                 # 服务层
│   ├── mapper/                  # MyBatis Mapper 接口
│   └── entity/                  # 实体类
├── src/main/resources/
│   ├── application.example.yml  # 配置文件示例（可安全提交）
│   ├── application.yml          # 实际配置文件（不提交，已在 .gitignore）
│   ├── mapper/                  # MyBatis XML 映射文件
│   ├── static/                  # 静态资源
│   └── templates/               # Thymeleaf 模板
└── pom.xml                      # Maven 配置
```

## 许可证

本项目仅供学习交流使用。

