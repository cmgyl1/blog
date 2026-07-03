# 个人博客系统

基于 **Spring Boot + JPA + H2/MySQL + Thymeleaf** 构建的个人博客系统。

## 技术栈

- **后端**：Spring Boot 3.2、Spring Data JPA、Thymeleaf
- **数据库**：H2（开发）/ 可切换 MySQL（部署）
- **前端**：HTML + CSS 自定义样式
- **工具**：Maven、Git

## 功能

- 文章发布、编辑、删除
- 文章分类与筛选
- 响应式页面（桌面 + 移动端）

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+

### 运行

```bash
git clone https://github.com/cmgyl1/blog.git
cd blog
mvn spring-boot:run
```

然后访问 http://localhost:8080

### 切换 MySQL

编辑 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/blog?useSSL=false&serverTimezone=Asia/Shanghai
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root
    password: your_password
  jpa:
    database-platform: org.hibernate.dialect.MySQLDialect
```

需在 pom.xml 中添加 MySQL 依赖：

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```
