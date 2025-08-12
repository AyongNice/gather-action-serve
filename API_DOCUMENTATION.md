# 埋点组件服务 API 文档

## 概述
本服务提供埋点数据收集和存储功能，支持页面访问、用户交互等多种类型的埋点事件。

## 基础信息
- **服务端口**: 8066
- **基础路径**: `/api/tracking`
- **数据格式**: JSON

## API 接口

### 1. 批量新增埋点数据

**接口地址**: `POST /api/tracking/events/batch`

**请求头**:
```
Content-Type: application/json
```

**请求体**: 埋点事件数组，支持以下事件类型：

#### 页面加载事件 (pageLoad)
```json
{
  "actionType": "pageLoad",
  "pageUrl": "index2",
  "projectName": "全埋点组件",
  "entetTim": 1754734860172,
  "DNS": 0,
  "TCP": 0,
  "WhitecrSeend": 24,
  "DOM": 317,
  "Load": 0,
  "allResource": [
    {
      "name": "http://192.168.1.2:5173/#/pages/index/index2",
      "duration": 321.09999990463257
    }
  ],
  "leaveTime": 1754734932284,
  "oldURL": "index2",
  "remainTime": 72112,
  "availWidth": "414",
  "availHeight": "896",
  "resolution": "414*896",
  "systemType": "iPhone",
  "phoneVision": "16_6",
  "phoneBrand": " CPU iPhone OS 16_6 like Mac OS X)",
  "position": {},
  "userInfo": {
    "userCode": "1540018883"
  }
}
```

#### 页面跳转事件 (pagejump)
```json
{
  "actionType": "pagejump",
  "pageUrl": "index",
  "projectName": "全埋点组件",
  "entetTim": 1754735026106,
  "allResource": [],
  "leaveTime": 1754735094284,
  "oldURL": "index",
  "remainTime": 68178,
  "availWidth": "414",
  "availHeight": "896",
  "resolution": "414*896",
  "systemType": "iPhone",
  "phoneVision": "16_6",
  "phoneBrand": " CPU iPhone OS 16_6 like Mac OS X)",
  "position": {},
  "userInfo": {
    "userCode": "1540018883"
  }
}
```

#### 点击事件 (click)
```json
{
  "id": "1754734875698",
  "pageUrl": "http://192.168.1.2:5173/#/pages/index/index2",
  "actionType": "click",
  "elementText": "详情按钮",
  "elementEevent": "",
  "availWidth": "414",
  "availHeight": "896",
  "resolution": "414*896",
  "systemType": "iPhone",
  "phoneVision": "16_6",
  "phoneBrand": " CPU iPhone OS 16_6 like Mac OS X)",
  "position": {},
  "userInfo": {
    "userCode": "1540018883"
  },
  "projectName": "全埋点组件"
}
```

#### 图片点击事件 (click-img)
```json
{
  "id": "1754734963738",
  "pageUrl": "http://192.168.1.2:5173/#/pages/index/index2",
  "actionType": "click-img",
  "imgSrc": "logo.png",
  "businessData": "首页图标",
  "availWidth": "414",
  "availHeight": "896",
  "resolution": "414*896",
  "systemType": "iPhone",
  "phoneVision": "16_6",
  "phoneBrand": " CPU iPhone OS 16_6 like Mac OS X)",
  "position": {},
  "userInfo": {
    "userCode": "1540018883"
  },
  "projectName": "全埋点组件"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "批量保存成功，共保存 10 条数据",
  "data": null
}
```

### 2. 新增单个埋点数据

**接口地址**: `POST /api/tracking/event`

**请求体**: 单个埋点事件对象（格式同上）

**响应示例**:
```json
{
  "code": 200,
  "message": "保存成功",
  "data": null
}
```

### 3. 健康检查

**接口地址**: `GET /api/tracking/health`

**响应示例**:
```json
{
  "code": 200,
  "message": "埋点服务运行正常",
  "data": null
}
```

## 字段说明

### 通用字段
- `actionType`: 事件类型 (pageLoad/pagejump/click/click-img)
- `pageUrl`: 页面URL
- `projectName`: 项目名称
- `userInfo`: 用户信息对象
- `availWidth/availHeight`: 屏幕尺寸
- `resolution`: 屏幕分辨率
- `systemType`: 系统类型
- `phoneVision`: 系统版本
- `phoneBrand`: 设备品牌
- `position`: 位置信息

### 页面事件特有字段
- `entetTim`: 页面进入时间戳
- `leaveTime`: 页面离开时间戳
- `remainTime`: 页面停留时间
- `oldURL`: 跳转前页面URL
- `DNS/TCP/WhitecrSeend/DOM/Load`: 性能指标
- `allResource`: 资源加载详情数组

### 交互事件特有字段
- `id`: 事件唯一标识
- `elementText`: 元素文本
- `elementEevent`: 元素事件类型
- `imgSrc`: 图片地址（图片点击事件）
- `businessData`: 业务数据

## 错误码说明
- `200`: 成功
- `500`: 服务器内部错误

## 使用示例

### JavaScript 调用示例
```javascript
// 批量上报埋点数据
const events = [
  // ... 埋点事件数组
];

fetch('http://localhost:8066/api/tracking/events/batch', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify(events)
})
.then(response => response.json())
.then(data => {
  console.log('上报成功:', data);
})
.catch(error => {
  console.error('上报失败:', error);
});
```

## 数据库表结构
服务会根据事件类型自动将数据存储到对应的表中：
- `user_interaction_events`: 用户交互事件（click, click-img）
- `page_visit_events`: 页面访问事件（pageLoad, pagejump）
- `resource_performance`: 资源加载性能数据

## 技术架构
### 后端技术栈
- **Spring Boot 3.5.4**: 主框架
- **MyBatis-Plus 3.5.5**: ORM框架
- **MySQL**: 数据库
- **Jackson**: JSON处理
- **Spring Validation**: 参数校验

### 项目结构
```
src/main/java/com/example/gatheraction/
├── entity/          # 实体类
├── dto/             # 数据传输对象
├── mapper/          # MyBatis Mapper接口
├── service/         # 业务逻辑层
├── controller/      # 控制器层
└── common/          # 通用类

src/main/resources/
├── mapper/          # MyBatis XML映射文件
│   ├── UserInteractionEventMapper.xml
│   ├── PageVisitEventMapper.xml
│   └── ResourcePerformanceMapper.xml
└── application.yml  # 配置文件
```

### Mapper XML功能
每个Mapper XML文件提供了丰富的查询功能：

#### UserInteractionEventMapper.xml
- 基本CRUD操作
- 按项目和用户查询
- 按事件类型查询
- 按时间范围查询
- 批量插入
- 统计查询

#### PageVisitEventMapper.xml
- 基本CRUD操作
- 按页面URL查询
- 性能统计（平均停留时间、加载时间）
- 热门页面统计
- 访问趋势分析

#### ResourcePerformanceMapper.xml
- 资源性能分析
- 慢资源识别
- 资源类型统计
- 加载趋势分析
- 数据清理功能

## 注意事项
1. 所有时间戳字段使用毫秒级时间戳
2. JSON字段会自动序列化存储
3. 资源性能数据会关联到对应的页面访问事件
4. 服务支持跨域请求
5. 建议使用批量接口提高性能
6. MyBatis XML文件提供了丰富的查询和统计功能
7. 支持数据清理和性能分析
