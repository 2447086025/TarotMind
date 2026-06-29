# TarotMind

## 项目介绍

这是一个基于 AI 与塔罗牌分析的智能决策辅助系统。

用户输入问题后，系统随机抽取塔罗牌，结合塔罗牌含义与 AI 大模型，生成对应的决策分析结果。

> 本项目用于毕业设计。

---

## 技术栈

### 前端
- Vue3
- Element Plus
- Axios
- Pinia

### 后端
- Spring Boot 3
- MyBatis Plus
- MySQL 8
- JWT
- Redis

### AI 服务
- Python
- FastAPI
- Ollama
- Qwen2.5:7b

### 向量数据库（后期）
- Chroma

---

## 项目结构

```
tarotmind/
├── TarotMind-admin      Spring Boot 后端
├── TarotMind-web        Vue 前端
└── TarotMind-ai         Python AI 服务（开发中）
```

---

## 数据库

**数据库名**：`db_tarot`

### 主要数据表

| 表名 | 说明 |
|------|------|
| `user` | 用户表 |
| `tarot_card` | 塔罗牌表 |
| `tarot_spread` | 牌阵表 |
| `conversation` | 会话表 |
| `decision_record` | AI 分析记录表 |
| `draw_record` | 抽牌记录表 |

---

## 开发规范

1. 后端使用 RESTful 风格
2. 返回统一 Result 对象
3. 使用 Lombok
4. Controller 不写业务逻辑
5. ServiceImpl 编写核心业务
6. Mapper 使用 MyBatis Plus
7. 所有接口必须有中文注释
8. 所有实体类字段必须添加 Swagger 注释
9. 接口统一使用 JSON
10. 禁止生成无用代码

---

## AI 功能流程

```
用户输入问题
    ↓
系统抽牌
    ↓
生成正逆位
    ↓
查询塔罗牌信息
    ↓
拼接 Prompt
    ↓
调用 Python AI 服务
    ↓
返回 AI 分析结果
    ↓
保存历史记录
```

---

## 快速开始

### 后端启动

```bash
cd TarotMind-admin
# 配置 application.yml 中的数据库和 Redis 连接
mvn spring-boot:run
```

### 前端启动

```bash
cd TarotMind-web
npm install
npm run dev
```

---

## License

MIT
