# Sentinel: 微服务的哨兵

<img src="https://user-images.githubusercontent.com/9434884/43697219-3cb4ef3a-9975-11e8-9a9c-73f4f537442d.png" alt="Sentinel Logo" width="50%">

[![Sentinel CI](https://github.com/alibaba/Sentinel/actions/workflows/ci.yml/badge.svg)](https://github.com/alibaba/Sentinel/actions/workflows/ci.yml)
[![Codecov](https://codecov.io/gh/alibaba/Sentinel/branch/master/graph/badge.svg)](https://codecov.io/gh/alibaba/Sentinel)
[![Maven Central](https://img.shields.io/maven-central/v/com.alibaba.csp/sentinel-core.svg?label=Maven%20Central)](https://search.maven.org/search?q=g:com.alibaba.csp%20AND%20a:sentinel-core)
[![License](https://img.shields.io/badge/license-Apache%202-4EB1BA.svg)](https://www.apache.org/licenses/LICENSE-2.0.html)
[![Gitter](https://badges.gitter.im/alibaba/Sentinel.svg)](https://gitter.im/alibaba/Sentinel)
[![Leaderboard](https://img.shields.io/badge/Sentinel-Check%20Your%20Contribution-orange)](https://opensource.alibaba.com/contribution_leaderboard/details?projectValue=sentinel)

## 介绍

随着分布式系统的日益流行，服务之间的可靠性变得比以往任何时候都更加重要。
Sentinel 以"流量"为切入点，在**流量控制**、**流量整形**、**并发限制**、**熔断降级**和**系统自适应过载保护**等多个领域开展工作，
为微服务提供可靠性和弹性保障。

Sentinel 具有以下特性：

- **丰富的适用场景**：Sentinel 已在阿里巴巴内部广泛使用，在过去 10 年的双 11 购物节中覆盖了几乎所有核心场景，如需要限制突发流量以满足系统容量的"秒杀"、消息削峰填谷、对不可靠下游服务的熔断降级、集群流量控制等。
- **实时监控**：Sentinel 还提供实时监控能力。您可以实时查看单台机器的运行时信息，以及节点数少于 500 的集群的聚合运行时信息。
- **广泛的开源生态系统**：Sentinel 提供了与常用框架和库（如 Spring Cloud、gRPC、Apache Dubbo 和 Quarkus）的开箱即用集成。您只需在服务中添加适配器依赖，即可轻松使用 Sentinel。
- **多语言支持**：Sentinel 已为 Java、[Go](https://github.com/alibaba/sentinel-golang)、[C++](https://github.com/alibaba/sentinel-cpp) 和 [Rust](https://github.com/sentinel-group/sentinel-rust) 提供了原生支持。
- **多种 SPI 扩展**：Sentinel 提供了易于使用的 SPI 扩展接口，允许您快速定制逻辑，例如自定义规则管理、适配数据源等。

特性概览：

![features-of-sentinel](./doc/image/sentinel-features-overview-en.png)

社区也在致力于**流量治理和容错规范**的制定。
详情请参考 [OpenSergo](https://opensergo.io/)。

## 文档

请访问 [Sentinel 官网](https://sentinelguard.io/) 了解 Sentinel 的官方网站。

请查看 [中文文档](https://sentinelguard.io/zh-cn/docs/introduction.html) 获取中文文档。

请查看 [Wiki](https://github.com/alibaba/Sentinel/wiki) 获取完整的文档、示例、博客文章、操作细节和其他信息。

Sentinel 为各种开源框架提供了集成模块
（例如 Spring Cloud、Apache Dubbo、gRPC、Quarkus、Spring WebFlux、Reactor）和服务网格。
您可以参考 [文档](https://sentinelguard.io/en-us/docs/open-source-framework-integrations.html) 获取更多信息。

如果您正在使用 Sentinel，请[**在此处留下评论**](https://github.com/alibaba/Sentinel/issues/18) 告诉我们您的使用场景，让 Sentinel 变得更好。
我们也鼓励您将博客文章、教程、演示或自定义组件的链接添加到 [**Awesome Sentinel**](./doc/awesome-sentinel.md)。

## 生态系统全景

![ecosystem-landscape](./doc/image/sentinel-opensource-eco-landscape-en.png)

## 快速开始

下面是一个简单的演示，指导新用户通过 3 个步骤使用 Sentinel。它还展示了如何使用控制台监控此演示。

### 1. 添加依赖

**注意：** Sentinel 需要 JDK 1.8 或更高版本。

如果您使用 Maven，只需在 `pom.xml` 中添加以下依赖。

```xml
<!-- 在此处替换为最新版本 -->
<dependency>
    <groupId>com.alibaba.csp</groupId>
    <artifactId>sentinel-core</artifactId>
    <version>1.8.9</version>
</dependency>
```

如果不使用 Maven，您可以在 [Maven 中央仓库](https://mvnrepository.com/artifact/com.alibaba.csp/sentinel-core) 下载 JAR。

### 2. 定义资源

通过 Sentinel API 包装您的代码片段：`SphU.entry(resourceName)`。
在下面的示例中，它是 `System.out.println("hello world");`：

```java
try (Entry entry = SphU.entry("HelloWorld")) {
    // 这里是您的业务逻辑
    System.out.println("hello world");
} catch (BlockException e) {
    // 处理被拒绝的请求
    e.printStackTrace();
}
// try-with-resources 自动退出
```

至此，代码修改完成。我们还提供了 [注解支持模块](https://github.com/alibaba/Sentinel/blob/master/sentinel-extension/sentinel-annotation-aspectj/README.md) 来更轻松地定义资源。

### 3. 定义规则

如果我们想限制资源的访问次数，我们可以**为资源设置规则**。
以下代码定义了一个规则，将资源的访问限制为最多每秒 20 次。

```java
List<FlowRule> rules = new ArrayList<>();
FlowRule rule = new FlowRule();
rule.setResource("HelloWorld");
// 设置 QPS 限制为 20
rule.setCount(20);
rule.setGrade(RuleConstant.FLOW_GRADE_QPS);
rules.add(rule);
FlowRuleManager.loadRules(rules);
```

有关更多信息，请参考 [如何使用](https://sentinelguard.io/en-us/docs/basic-api-resource-rule.html)。

### 4. 检查结果

运行演示一段时间后，您可以在 `~/logs/csp/${appName}-metrics.log.{date}` 中看到以下记录（使用默认的 `DateFileLogHandler` 时）。

```plaintext
|--timestamp-|------date time----|-resource-|p |block|s |e|rt  |occupied
1529998904000|2018-06-26 15:41:44|HelloWorld|20|0    |20|0|0   |0
1529998905000|2018-06-26 15:41:45|HelloWorld|20|5579 |20|0|728 |0
1529998906000|2018-06-26 15:41:46|HelloWorld|20|15698|20|0|0   |0
1529998907000|2018-06-26 15:41:47|HelloWorld|20|19262|20|0|0   |0
1529998908000|2018-06-26 15:41:48|HelloWorld|20|19502|20|0|0   |0
1529998909000|2018-06-26 15:41:49|HelloWorld|20|18386|20|0|0   |0

p 表示进入的请求，block 表示被规则阻塞的请求，s 表示 Sentinel 成功处理的请求，e 表示异常计数，rt 表示平均响应时间（毫秒），occupied 表示自 1.5.0 以来的 occupiedPassQps，它使我们能够在进入时预订多个令牌。
```

这表明演示可以每秒打印 "hello world" 20 次。

更多示例和信息可以在 [如何使用](https://sentinelguard.io/en-us/docs/basic-api-resource-rule.html) 部分找到。

Sentinel 的工作原理可以在 [如何工作](https://sentinelguard.io/en-us/docs/basic-implementation.html) 部分找到。

示例可以在 [sentinel-demo](https://github.com/alibaba/Sentinel/tree/master/sentinel-demo) 模块中找到。

### 4. 部署 Nacos

在启动 Sentinel 控制台之前，您需要部署 Nacos 服务器。以下是使用 Docker 部署 Nacos 的命令：

```bash
docker run -d \
   --name nacos-server-v2.5.2 \
   -p 8848:8848 \
   -e MODE=standalone \
   -e JVM_XMS=512m \
   -e JVM_XMX=512m \
   -e NACOS_AUTH_ENABLE=true \
   -e NACOS_AUTH_TOKEN=SecretKey012345678901234567890123456789012345678901234567890123456789 \
   -e NACOS_AUTH_IDENTITY_KEY=serverIdentity \
   -e NACOS_AUTH_IDENTITY_VALUE=security \
   nacos/nacos-server:v2.5.2
```

#### 参数说明

| 参数 | 说明 |
| --- | --- |
| `--name nacos-server-v2.5.2` | 容器名称，指定为 nacos-server-v2.5.2 |
| `-p 8848:8848` | 端口映射，将容器的 8848 端口映射到主机的 8848 端口 |
| `-e MODE=standalone` | 运行模式，设置为 standalone（单机模式） |
| `-e JVM_XMS=512m` | JVM 初始内存，设置为 512MB |
| `-e JVM_XMX=512m` | JVM 最大内存，设置为 512MB |
| `-e NACOS_AUTH_ENABLE=true` | 启用 Nacos 认证 |
| `-e NACOS_AUTH_TOKEN=SecretKey012345678901234567890123456789012345678901234567890123456789` | 认证令牌，用于 Nacos 服务间通信 |
| `-e NACOS_AUTH_IDENTITY_KEY=serverIdentity` | 身份标识键，用于服务身份验证 |
| `-e NACOS_AUTH_IDENTITY_VALUE=security` | 身份标识值，与身份标识键配合使用 |
| `nacos/nacos-server:v2.5.2` | 使用的 Nacos 镜像版本 |

### 5. 启动控制台

> 注意：构建或运行控制台需要 Java 8。

Sentinel 还提供了一个简单的控制台应用程序，您可以在其上实时监控客户端并配置规则。

![dashboard](https://user-images.githubusercontent.com/9434884/55449295-84866d80-55fd-11e9-94e5-d3441f4a2b63.png)

#### 使用 Nacos 配置启动控制台

您可以通过运行以下命令启动带有 Nacos 配置的 Sentinel 控制台：

```bash
java -jar \
 -Dserver.port=8280 \
 -Dcsp.sentinel.dashboard.server=localhost:8280 \
 -Dproject.name=sentinel-dashboard-1.8.9 \
 -Dsentinel.dashboard.auth.username=sentinel \
 -Dsentinel.dashboard.auth.password=sentinel \
 -Dnacos.serverAddr=192.168.0.2:8848 \
 -Dnacos.namespace=public \
 -Dnacos.groupId=SENTINEL_GROUP \
 -Dnacos.username=nacos \
 -Dnacos.password=nacos \
 sentinel-dashboard.jar
```

#### 配置说明

- `server.port`：控制台服务器的端口
- `csp.sentinel.dashboard.server`：控制台服务器的地址
- `project.name`：控制台项目的名称
- `sentinel.dashboard.auth.username`：控制台登录的用户名
- `sentinel.dashboard.auth.password`：控制台登录的密码
- `nacos.serverAddr`：Nacos 服务器的地址
- `nacos.namespace`：Nacos 的命名空间
- `nacos.groupId`：Nacos 的分组 ID
- `nacos.username`：Nacos 登录的用户名
- `nacos.password`：Nacos 登录的密码

详情请参考 [控制台](https://github.com/alibaba/Sentinel/wiki/Dashboard)。

## 故障排除和日志

Sentinel 将生成用于故障排除和实时监控的日志。
所有信息都可以在 [日志](https://sentinelguard.io/en-us/docs/logs.html) 中找到。

## 错误和反馈

对于错误报告、问题和讨论，请提交 [GitHub Issues](https://github.com/alibaba/sentinel/issues)。

通过 [Gitter](https://gitter.im/alibaba/Sentinel) 或 [电子邮件](mailto:sentinel@linux.alibaba.com) 联系我们。

## 贡献

我们始终欢迎贡献！请参考 [CONTRIBUTING](./CONTRIBUTING.md) 获取详细指南。

您可以从标有 [`good first issue`](https://github.com/alibaba/Sentinel/issues?q=is%3Aissue+is%3Aopen+label%3A%22good+first+issue%22) 的问题开始。

## 企业服务

如果您需要 Sentinel 企业服务支持（Sentinel 企业版），或购买云产品服务，
您可以通过钉钉群（34754806）加入讨论。您也可以通过 [阿里云提供的微服务引擎（MSE 微服务引擎）](https://cn.aliyun.com/product/aliware/mse?spm=sentinel-github.index.0.0.0) 直接激活和使用。

## 致谢

感谢 [Guava](https://github.com/google/guava)，它为速率限制提供了一些灵感。

并感谢所有 [Sentinel 贡献者](https://github.com/alibaba/Sentinel/graphs/contributors)！

## Spring Boot 示例

本项目还提供了一个 Spring Boot 集成示例 `sentinel-springboot-demo`，演示如何在 Spring Boot 应用中集成 Sentinel 和 Nacos：

- **功能特性**：
  - Spring Boot 2.5.12 应用
  - 集成 Sentinel 1.8.9 进行流量控制
  - 集成 Nacos 2.5.2 作为动态数据源
  - 提供 REST 接口演示流控功能

- **快速开始**：
  1. 启动 Nacos 服务（参考前面的部署文档）
  2. 在 Nacos 控制台创建配置（Data ID: `sentinel-springboot-demo-flow-rules`, Group: `SENTINEL_GROUP`）
  3. 构建和运行项目：`mvn clean package && java -jar target/sentinel-springboot-demo-1.0-SNAPSHOT.jar`
  4. 访问 `http://localhost:8080/demo?name=Sentinel` 测试接口
  5. 快速多次访问接口测试流控功能

详细说明请参考 [sentinel-springboot-demo/README.md](./sentinel-springboot-demo/README.md)。

## 谁在使用

这些只是使用 Sentinel 的部分公司，仅供参考。
如果您正在使用 Sentinel，请 [在此处添加您的公司](https://github.com/alibaba/Sentinel/issues/18) 告诉我们您的使用场景，让 Sentinel 变得更好 :)

![Alibaba Group](https://docs.alibabagroup.com/assets2/images/en/global/logo_header.png)
![AntFin](https://user-images.githubusercontent.com/9434884/90598732-30961c00-e226-11ea-8c86-0b1d7f7875c7.png)
![Taiping Renshou](http://www.cntaiping.com/tplresource/cms/www/taiping/img/home_new/tp_logo_img.png)
![拼多多](http://cdn.pinduoduo.com/assets/img/pdd_logo_v3.png)
![爱奇艺](https://user-images.githubusercontent.com/9434884/90598445-a51c8b00-e225-11ea-9327-3543525f3f2a.png)
![Shunfeng Technology](https://user-images.githubusercontent.com/9434884/48463502-2f48eb80-e817-11e8-984f-2f9b1b789e2d.png)
![二维火](https://user-images.githubusercontent.com/9434884/49358468-bc43de00-f70d-11e8-97fe-0bf05865f29f.png)
![Mandao](https://user-images.githubusercontent.com/9434884/48463559-6cad7900-e817-11e8-87e4-42952b074837.png)
![文轩在线](http://static.winxuancdn.com/css/v2/images/logo.png)
![客如云](https://www.keruyun.com/static/krynew/images/logo.png)
![亲宝宝](https://stlib.qbb6.com/wclt/img/home_hd/version1/title_logo.png)
![金汇金融](https://res.jinhui365.com/r/images/logo2.png?v=1.527)
![闪电购](http://cdn.52shangou.com/shandianbang/official-source/3.1.1/build/images/logo.png)