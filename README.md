# 天空外卖 (Sky-Take-Out)

基于 Spring Boot 2.7.3 开发的外卖系统，采用前后端分离架构，提供完整的外卖业务解决方案。

## 📋 项目简介

这是一个功能完善的外卖平台，包含**管理端**和**用户端**两大模块，支持菜品管理、订单处理、在线支付、数据统计等核心功能。

## 🛠️ 技术栈

### 后端框架
- **Spring Boot** 2.7.3 - 核心框架
- **MyBatis** 2.2.0 - ORM 框架
- **MyBatis-Plus** - 增强工具

### 数据库
- **MySQL** - 关系型数据库
- **Redis** - 缓存数据库

### 安全认证
- **JWT** (jjwt 0.9.1) - 令牌认证
- **BCrypt** - 密码加密

### 工具库
- **Lombok** 1.18.30 - 简化代码
- **FastJSON** 1.2.83 - JSON 处理
- **Knife4j** 3.0.2 - API 文档
- **PageHelper** 1.3.0 - 分页插件
- **Druid** 1.2.1 - 数据库连接池
- **Aliyun OSS** 3.10.2 - 对象存储
- **Apache POI** 3.16 - Excel 处理
- **微信支付 SDK** 0.4.8 - 支付功能

### 其他
- **AOP** - 切面编程（自动填充）
- **WebSocket** - 实时通信
- **HttpClient** - HTTP 客户端

## 🏗️ 项目结构

```
sky-take-out/
├── sky-common/          # 公共模块
│   ├── constant/        # 常量定义
│   ├── context/         # 上下文
│   ├── enumeration/     # 枚举类
│   ├── exception/       # 自定义异常
│   ├── json/            # JSON 配置
│   ├── properties/      # 配置属性
│   ├── result/          # 统一返回结果
│   └── utils/           # 工具类
├── sky-pojo/            # 实体类模块
│   ├── dto/             # 数据传输对象
│   ├── entity/          # 实体类
│   └── vo/              # 视图对象
└── sky-server/          # 服务模块
    ├── annotation/      # 自定义注解
    ├── aspect/          # 切面
    ├── config/          # 配置类
    ├── controller/      # 控制器
    │   ├── admin/       # 管理端接口
    │   └── user/        # 用户端接口
    ├── handler/         # 全局异常处理
    ├── interceptor/     # 拦截器
    ├── mapper/          # DAO 层
    ├── service/         # 业务层
    ├── task/            # 定时任务
    └── websocket/       # WebSocket 服务
```

## 🚀 核心功能

### 管理端功能
- **员工管理** - 员工信息维护、登录、权限控制
- **菜品管理** - 菜品 CRUD、口味设置、启售控制
- **套餐管理** - 套餐配置、关联菜品
- **分类管理** - 菜品分类、套餐分类
- **订单管理** - 订单查询、接单、拒单、取消
- **数据统计** - 营业额、订单量、用户统计
- **工作台** - 待处理订单、已售菜品
- **店铺管理** - 营业状态控制

### 用户端功能
- **用户登录** - 微信一键登录
- **菜品浏览** - 分类查看、搜索过滤
- **购物车** - 添加删除、批量操作
- **地址管理** - 收货地址 CRUD
- **订单下单** - 提交订单、在线支付
- **微信支付** - 调用支付、回调处理
- **订单查询** - 历史订单、订单详情
- **再来一单** - 快速复购

## ⚙️ 配置说明

### 环境要求
- JDK 1.8+
- Maven 3.6+
- MySQL 5.7+
- Redis 3.0+

### 配置文件

编辑 `application.yml` 配置以下信息：

```yaml
# 数据库配置
sky:
  datasource:
    host: localhost
    port: 3306
    database: sky_take_out
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver

# Redis 配置
  redis:
    host: localhost
    port: 6379
    password: 
    database: 0

# 阿里云 OSS 配置
  alioss:
    endpoint: oss-cn-hangzhou.aliyuncs.com
    access-key-id: your_access_key_id
    access-key-secret: your_access_key_secret
    bucket-name: your_bucket_name

# 微信配置
  wechat:
    appid: your_appid
    secret: your_secret
```

## 🎯 快速开始

### 1. 克隆项目
```bash
git clone https://github.com/your-repo/sky-take-out.git
cd sky-take-out
```

### 2. 修改配置
根据实际环境修改 `application.yml` 中的配置

### 3. 导入数据库
创建数据库并导入 SQL 脚本

### 4. 编译打包
```bash
mvn clean package -DskipTests
```

### 5. 运行项目
```bash
java -jar sky-server/target/sky-server-1.0-SNAPSHOT.jar
```

或使用 Maven 运行：
```bash
mvn spring-boot:run -pl sky-server
```

### 6. 访问应用
- 后端服务：http://localhost:8080
- API 文档：http://localhost:8080/doc.html

## 📦 依赖管理

项目采用多模块 Maven 架构：

```xml
<modules>
    <module>sky-common</module>
    <module>sky-pojo</module>
    <module>sky-server</module>
</modules>
```

## 🔐 安全特性

- JWT 双令牌机制（管理端/用户端分离）
- BCrypt 密码加密
- 拦截器鉴权
- 全局异常处理

## 📊 数据报表

系统提供多种数据报表功能：
- 营业额统计
- 用户数量统计
- 订单数量统计
- 销量排行 TOP10
- Excel 导出

## 🔄 定时任务

- 订单状态处理（超时未支付自动取消）
- 来单提醒
- 催单处理

## 🤝 开发规范

- 遵循阿里巴巴 Java 开发手册
- 使用 Lombok 简化代码
- 统一返回结果格式
- 全局异常处理
- AOP 自动填充审计字段

## 📝 主要技术亮点

1. **AOP 切面编程** - 自动填充创建时间、更新时间、操作人等信息
2. **Redis 缓存** - 缓存菜品数据、用户信息等，提升性能
3. **WebSocket** - 实现来单提醒、催单等实时通信
4. **微信支付** - 完整的支付流程，包括下单、支付、回调、退款
5. **Aliyun OSS** - 图片上传与存储
6. **Knife4j** - 美观的 API 文档界面
7. **PageHelper** - 简洁的分页查询

## 🐛 常见问题

### 1. 启动失败
检查数据库连接配置、Redis 服务是否启动

### 2. 支付功能异常
确保微信支付相关配置正确，证书文件路径有效

### 3. 图片上传失败
验证阿里云 OSS 配置信息

## 📄 许可证

本项目仅供学习交流使用

## 👨‍💻 开发者

如有问题，请通过 Issue 反馈
