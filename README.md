# 新年祝福生成 + 分享网页

春节祝福生成与分享的全栈项目，包含后端 API、前端页面与烟花动画。

## 功能
- 输入姓名与祝福对象，随机生成新年祝福语
- 生成可分享链接 `/b/{id}`
- 首页与分享页均有 Canvas 烟花动画

## 技术栈
- 后端：Java 8、Spring Boot、MySQL、JPA
- 前端：Vue 3 + Vite、原生 Canvas

## 目录结构
```
backend/    后端服务
frontend/   前端项目
```

## 后端启动
1. 确保 MySQL 已创建数据库与表
2. 修改 `backend/src/main/resources/application.yml` 中数据库配置
3. 进入后端目录并启动：
```
cd backend
mvn clean package -DskipTests
java -jar target/newyear-flame-1.0.0.jar
```

## 前端启动
```
cd frontend
npm install
npm run dev
```
浏览器访问 `http://localhost:5173`。

## 前端构建（生产部署）
```
cd frontend
npm run build
```
构建产物在 `frontend/dist`，可由 Nginx 作为静态站点托管。

## API
### 创建祝福
`POST /api/blessing`
```
{
  "name": "张三",
  "target": "朋友",
  "custom": "新年快乐，愿你平安喜乐！"
}
```
返回：
```
{
  "id": "abc123",
  "content": "张三 为 朋友 送上最真挚的新年祝福：身体健康，万事如意，事业有成！"
}
```
说明：`custom` 可选，提供则使用自定义祝福；为空则使用模板随机生成。

### 查询祝福
`GET /api/blessing/{id}`

### 分享页
`GET /b/{id}`
