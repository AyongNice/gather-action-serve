# 埋点组件服务 (Gather Action Serve)

一个基于Spring Boot的埋点数据收集和存储服务，支持页面访问、用户交互等多种类型的埋点事件。

## 功能特性

- ✅ 支持多种埋点事件类型（页面加载、页面跳转、点击事件、图片点击）
- ✅ 批量和单个事件数据上报
- ✅ 自动数据分类存储
- ✅ 资源性能数据关联分析
- ✅ 丰富的查询和统计功能
- ✅ 跨域支持
- ✅ 参数校验
- ✅ 统一响应格式

## 技术栈

- **Spring Boot 3.5.4** - 主框架
- **MyBatis-Plus 3.5.5** - ORM框架
- **MySQL** - 数据库
- **Jackson** - JSON处理
- **Spring Validation** - 参数校验

## 快速开始

### 1. 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

### 2. 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE gaether CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行数据库脚本：
```bash
mysql -u root -p gaether < database_schema.sql
```

### 3. 配置文件

修改 `src/main/resources/application.yml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/gaether?useSSL=false&allowPublicKeyRetrieval=true
    username: your_username
    password: your_password
```

### 4. 启动服务

```bash
# 编译项目
mvn clean compile

# 启动服务
mvn spring-boot:run
```

服务将在 `http://localhost:8066` 启动。

### 5. 测试API

打开 `test_api_example.html` 文件在浏览器中测试API功能。

## API 接口

### 批量新增埋点数据
```
POST /api/tracking/events/batch
Content-Type: application/json
```

### 新增单个埋点数据
```
POST /api/tracking/event
Content-Type: application/json
```

### 健康检查
```
GET /api/tracking/health
```

详细的API文档请参考 [API_DOCUMENTATION.md](API_DOCUMENTATION.md)

## 支持的事件类型

### 1. 页面加载事件 (pageLoad)
记录页面加载性能数据，包括DNS解析、TCP连接、DOM渲染等时间指标。

### 2. 页面跳转事件 (pagejump)
记录页面间跳转行为和停留时间。

### 3. 点击事件 (click)
记录用户点击行为，包括元素文本和事件类型。

### 4. 图片点击事件 (click-img)
记录图片点击行为，包括图片地址和业务含义。

## 数据存储

数据根据事件类型自动分类存储到不同的表中：

- `user_interaction_events` - 用户交互事件
- `page_visit_events` - 页面访问事件  
- `resource_performance` - 资源加载性能数据

## 项目结构

```
src/main/java/com/example/gatheraction/
├── entity/          # 实体类
│   ├── UserInteractionEvent.java
│   ├── PageVisitEvent.java
│   └── ResourcePerformance.java
├── dto/             # 数据传输对象
│   └── TrackingEventDTO.java
├── mapper/          # MyBatis Mapper接口
│   ├── UserInteractionEventMapper.java
│   ├── PageVisitEventMapper.java
│   └── ResourcePerformanceMapper.java
├── service/         # 业务逻辑层
│   ├── TrackingEventService.java
│   └── impl/
│       └── TrackingEventServiceImpl.java
├── controller/      # 控制器层
│   └── TrackingController.java
└── common/          # 通用类
    └── Result.java

src/main/resources/
├── mapper/          # MyBatis XML映射文件
│   ├── UserInteractionEventMapper.xml
│   ├── PageVisitEventMapper.xml
│   └── ResourcePerformanceMapper.xml
└── application.yml  # 配置文件
```

## 使用示例

### JavaScript 客户端示例

```javascript
// 页面加载事件上报
const pageLoadEvent = {
  actionType: "pageLoad",
  pageUrl: "home",
  projectName: "我的项目",
  entetTim: Date.now(),
  DNS: 10,
  TCP: 5,
  DOM: 200,
  allResource: [
    {
      name: "http://example.com/app.js",
      duration: 150.5
    }
  ],
  userInfo: {
    userCode: "user123"
  }
};

fetch('http://localhost:8066/api/tracking/event', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify(pageLoadEvent)
});
```

## 开发说明

### 添加新的事件类型

1. 在 `TrackingEventDTO` 中添加新字段
2. 在 `TrackingEventServiceImpl` 中添加处理逻辑
3. 根据需要创建新的实体类和Mapper
4. 更新数据库表结构

### 自定义查询

在对应的Mapper接口中添加方法声明，然后在XML文件中实现SQL。

## 性能优化建议

1. 使用批量接口提高吞吐量
2. 定期清理历史数据
3. 根据查询需求添加索引
4. 考虑使用缓存减少数据库压力

## 许可证

MIT License

## 贡献

欢迎提交Issue和Pull Request！
