# TarotMind Web 前端应用

## 项目简介

TarotMind 是一款基于 AI 与塔罗牌分析的智能决策辅助系统前端应用。采用 Vue3 + Element Plus 技术栈，打造神秘优雅的塔罗牌主题界面。

## 技术栈

- **框架**: Vue 3 (Composition API)
- **UI库**: Element Plus
- **路由**: Vue Router 4
- **状态管理**: Pinia
- **HTTP客户端**: Axios
- **构建工具**: Vite 5
- **样式**: SCSS

## 项目结构

```
tarotmind-web/
├── public/                 # 静态资源
├── src/
│   ├── api/               # API 接口层
│   │   └── user.js       # 用户相关接口
│   ├── assets/            # 资源文件
│   │   └── styles/       # 全局样式
│   │       ├── _variables.scss  # SCSS变量（主题色）
│   │       └── global.scss      # 全局样式
│   ├── components/        # 公共组件（待开发）
│   ├── layouts/           # 布局组件（待开发）
│   ├── router/            # 路由配置
│   │   └── index.js
│   ├── stores/            # Pinia 状态管理
│   │   └── user.js       # 用户状态
│   ├── utils/             # 工具函数
│   │   └── request.js    # Axios 封装
│   ├── views/             # 页面组件
│   │   ├── Login.vue     # 登录页
│   │   ├── Register.vue  # 注册页
│   │   └── Dashboard.vue # 首页（占位）
│   ├── App.vue           # 根组件
│   └── main.js           # 入口文件
├── index.html            # HTML 模板
├── package.json          # 项目依赖
├── vite.config.js        # Vite 配置
└── README.md             # 项目说明

## 开发规范

1. 使用 Composition API (`<script setup>`)
2. 统一使用 SCSS 编写样式
3. 遵循 RESTful API 设计风格
4. 组件命名使用 PascalCase
5. 文件命名使用 PascalCase 或 kebab-case
6. 所有接口必须有错误处理
7. 保持代码简洁，避免过度设计

## 页面规划

### 已完成 ✅
- [x] 用户注册页面 (神秘塔罗牌风格)
- [x] 用户登录页面 (神秘塔罗牌风格)
- [x] Axios 封装与跨域配置
- [x] 全局主题样式（紫色系）
- [x] 路由守卫与权限控制
- [x] 用户状态管理 (Pinia)

### 开发中 🚧
- [ ] 首页仪表盘 (Dashboard)
- [ ] 塔罗牌抽牌功能
- [ ] AI 智能解读展示
- [ ] 历史记录查看

### 待开发 📋
- [ ] 用户个人中心
- [ ] 设置页面
- [ ] 数据统计图表
- [ ] 响应式布局优化

## 快速开始

### 安装依赖

```bash
npm install
```

### 启动开发服务器

```bash
npm run dev
```

访问 http://localhost:3000

### 构建生产版本

```bash
npm run build
```

### 预览生产版本

```bash
npm run preview
```

## 接口对接

### 后端地址
- 开发环境：http://localhost:8866/api
- 通过 Vite Proxy 解决跨域问题

### 认证方式
- JWT Token (Bearer Token)
- 存储位置：localStorage
- Header 名称：Authorization

## 主题设计

### 主色调
- 主色：`#8a2be2` (紫罗兰)
- 辅助色：`#9370db`, `#da70d6`, `#ba55d3`

### 背景色
- 主背景：`#1a0533` (深紫黑)
- 渐变效果营造神秘氛围

### 特效
- 星空闪烁动画
- 发光边框效果
- 平滑过渡动画

## 浏览器支持

- Chrome >= 90
- Firefox >= 88
- Safari >= 14
- Edge >= 90

## 注意事项

1. 确保后端服务已启动 (端口 8866)
2. 确保 Redis 服务正常运行
3. 确保 MySQL 数据库已创建
4. 邮箱验证码需要配置 QQ 邮箱 SMTP 服务

## License

MIT
