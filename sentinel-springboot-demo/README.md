# Sentinel Spring Boot Demo

本项目是一个演示如何在Spring Boot应用中集成Sentinel和Nacos的示例。

## 功能特性

- Spring Boot 2.5.12 应用
- 集成 Sentinel 1.8.9 进行流量控制
- 集成 Nacos 2.5.2 作为动态数据源
- 提供 REST 接口演示流控功能

## 环境要求

- JDK 11 或更高版本
- Maven 3.6.3 或更高版本
- Nacos 2.5.2 或更高版本
- Sentinel Dashboard 1.8.9 或更高版本

## 快速开始

### 1. 启动 Nacos 服务

确保 Nacos 服务在 `localhost:8848` 运行。

### 2. 配置 Nacos 规则

在 Nacos 控制台中创建配置：

- **Data ID**: `sentinel-springboot-demo-flow-rules`
- **Group**: `SENTINEL_GROUP`
- **配置内容**:

```json
[
  {
    "resource": "demo",
    "limitApp": "default",
    "grade": 1,
    "count": 2,
    "strategy": 0,
    "controlBehavior": 0,
    "clusterMode": false
  }
]
```

### 3. 构建和运行项目

```bash
# 构建项目
mvn clean package

# 运行项目
java -jar target/sentinel-springboot-demo-1.0-SNAPSHOT.jar
```

### 4. 访问演示接口

访问 `http://localhost:8080/demo?name=Sentinel` 来测试接口。

### 5. 测试流控功能

快速多次访问接口，当超过流控阈值（每秒2次）时，会触发流控，返回 "Flow control triggered! Please try again later."。

## 项目结构

```
sentinel-springboot-demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── sentinel/
│   │   │               ├── SentinelSpringBootDemoApplication.java  # 应用主类
│   │   │               └── controller/
│   │   │                   └── DemoController.java                # 演示控制器
│   │   └── resources/
│   │       └── application.properties                             # 应用配置
│   └── test/
├── pom.xml                                                     # Maven 配置
└── README.md                                                   # 项目说明
```

## 核心配置

1. **Sentinel 流控规则**：通过 Nacos 动态配置，在 `SentinelSpringBootDemoApplication.java` 中注册数据源。

2. **REST 接口**：在 `DemoController.java` 中使用 `@SentinelResource` 注解标记需要流控的方法，并指定 blockHandler 方法处理流控逻辑。

3. **Nacos 配置**：在 `application.properties` 中配置 Nacos 服务地址。

## 注意事项

- 确保 Nacos 服务正常运行
- 确保 Sentinel Dashboard 已启动（可选，用于监控）
- 流控规则的配置需要符合 Sentinel 的规则格式
- 本示例使用的是简单的 QPS 流控，阈值为每秒 2 次
