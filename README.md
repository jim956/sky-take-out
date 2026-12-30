# sky-take-out

基于 Spring Boot 的外卖点餐系统后端，Maven 多模块工程，包含管理端与用户端两套接口。

## 功能概览

按 `sky-server` 现有 Controller 归纳，具体接口以代码为准：

**管理端（`/admin/**`）**

- 员工管理（`EmployeeController`）
- 分类管理（`CategoryController`）
- 菜品管理（`DishController`）
- 套餐管理（`SetmealController`）
- 店铺营业状态（`ShopController`）
- 文件上传（`FileUploadController`，经 `R2Upload` 上传到 Cloudflare R2）

**用户端（`/user/**`）**

- 用户登录（`UserController`，微信小程序登录 + JWT）
- 店铺状态、分类、菜品、套餐浏览（`ShopController` / `CategoryController` / `DishController` / `SetmealController`）
- 地址簿（`AddressBookController`）
- 购物车（`ShoppingCartController`）
- 下单（`OrderController`）

管理端与用户端分别用 JWT 拦截器校验（`JwtTokenAdminInterceptor` / `JwtTokenUserInterceptor`）。

## 模块说明

| 模块 | 说明 |
|---|---|
| `sky-common` | 通用模块：常量、异常、统一结果、工具类与配置属性；依赖含 JJWT、Fastjson、微信支付 APIv3 客户端、AWS S3 SDK |
| `sky-pojo` | 数据对象模块：实体、DTO、VO |
| `sky-server` | 服务主体：Controller、Service、Mapper、拦截器与配置，端口 `8080` |

## 技术栈

版本取自根 `pom.xml` 与各模块 `pom.xml`：

| 组件 | 版本 / 说明 |
|---|---|
| Spring Boot | 2.7.3（父 POM） |
| MyBatis | mybatis-spring-boot-starter 2.2.0 |
| 数据库 | MySQL（`mysql-connector-java`，运行时依赖） |
| 连接池 | Druid 1.2.1 |
| 分页 | PageHelper 1.3.0 |
| 缓存 / Redis | `spring-boot-starter-data-redis`、`spring-boot-starter-cache`（sky-server 引入） |
| WebSocket | `spring-boot-starter-websocket`（sky-server 引入） |
| JWT | JJWT 0.9.1 |
| JSON | Fastjson 1.2.76 |
| 对象存储 | AWS SDK for Java v2（S3，BOM 2.21.20） |
| 其他 | Lombok 1.18.20、AspectJ 1.9.4、Apache POI 3.16、微信支付 APIv3 客户端 0.4.8 |

## 运行方式

环境准备：

- JDK 与 Maven（与 Spring Boot 2.7.3 兼容的版本）
- MySQL、Redis
- S3 兼容对象存储与微信小程序配置（用户登录、图片上传用到）

配置：`sky-server/src/main/resources/application.yml` 是主配置，敏感项（数据源、Redis、JWT 密钥、S3 密钥、微信 secret）都是 `${sky.*}` 形式的占位引用，真实值放在本地的 `application-dev.yml` 里。该文件已被 `.gitignore` 排除，不随仓库分发，需要按 `application.yml` 里引用的键名自行创建。

启动：

```bash
mvn clean package
mvn -pl sky-server spring-boot:run
```

服务默认监听 `8080` 端口。

## 备注

- 本 README 根据仓库现有代码与配置整理；仓库根目录未见数据库建表 SQL，表结构来源请以实际部署环境为准。
- 不要把真实密钥、数据库密码写进提交到仓库的配置文件；本地 profile 文件保持在 git 之外。
