<template>
  <div class="page-container">
    <div class="coming-soon">
      <div class="icon-wrapper">
        <div class="tech-grid"></div>
        <el-icon class="main-icon" :size="120"><Cpu /></el-icon>
      </div>

      <h1 class="title">AI 分析</h1>
      <h2 class="subtitle">AI-Powered Analysis</h2>

      <p class="description">
        🤖 基于深度学习的塔罗牌智能解读引擎正在训练中
      </p>

      <div class="features">
        <div class="feature-item">
          <el-icon><Monitor /></el-icon>
          <span>多模态 AI 模型</span>
        </div>
        <div class="feature-item">
          <el-icon><DataAnalysis /></el-icon>
          <span>精准语义理解</span>
        </div>
        <div class="feature-item">
          <el-icon><ChatDotRound /></el-icon>
          <span>个性化建议生成</span>
        </div>
      </div>

      <div class="status-badge">
        <el-tag type="primary" size="large" effect="dark">
          ⚡ 敬请期待 · Coming Soon
        </el-tag>
      </div>

      <div class="progress-info">
        <p>开发进度：<strong>72%</strong></p>
        <el-progress :percentage="72" :stroke-width="10" color="#9370db" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { Cpu, Monitor, DataAnalysis, ChatDotRound } from '@element-plus/icons-vue'
</script>

<style lang="scss" scoped>
.page-container {
  min-height: calc(100vh - 140px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
}

.coming-soon {
  text-align: center;
  max-width: 600px;
}

.icon-wrapper {
  position: relative;
  display: inline-block;
  margin-bottom: 30px;
}

.tech-grid {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 200px;
  height: 200px;
  background-image:
    linear-gradient(rgba(138, 43, 226, 0.1) 1px, transparent 1px),
    linear-gradient(90deg, rgba(138, 43, 226, 0.1) 1px, transparent 1px);
  background-size: 20px 20px;
  animation: grid-pulse 3s ease-in-out infinite;
}

@keyframes grid-pulse {
  0%, 100% { opacity: 0.3; transform: translate(-50%, -50%) scale(1); }
  50% { opacity: 0.7; transform: translate(-50%, -50%) scale(1.05); }
}

.main-icon {
  position: relative;
  z-index: 1;
  background: linear-gradient(135deg, #667eea, #764ba2);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 25px rgba(102, 126, 234, 0.6));
  animation: glow 2s ease-in-out infinite alternate;
}

@keyframes glow {
  from { filter: drop-shadow(0 0 20px rgba(102, 126, 234, 0.5)); }
  to { filter: drop-shadow(0 0 35px rgba(118, 75, 162, 0.8)); }
}

.title {
  font-size: 42px;
  font-weight: bold;
  margin: 0 0 12px;
  background: linear-gradient(135deg, #667eea, #764ba2);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  letter-spacing: 2px;
}

.subtitle {
  font-size: 20px;
  color: #b19cd9;
  font-weight: 300;
  margin: 0 0 24px;
  letter-spacing: 3px;
  opacity: 0.8;
}

.description {
  font-size: 16px;
  color: #e6e6fa;
  line-height: 1.8;
  margin-bottom: 32px;
}

.features {
  display: flex;
  justify-content: center;
  gap: 28px;
  margin-bottom: 36px;
  flex-wrap: wrap;
}

.feature-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 18px;
  background: rgba(102, 126, 234, 0.08);
  border: 1px solid rgba(118, 75, 162, 0.25);
  border-radius: 10px;
  color: #b19cd9;
  font-size: 14px;
  transition: all 0.3s ease;

  .el-icon {
    font-size: 18px;
    color: #764ba2;
  }

  &:hover {
    background: rgba(102, 126, 234, 0.15);
    border-color: rgba(118, 75, 162, 0.5);
    transform: translateY(-3px);
    box-shadow: 0 5px 20px rgba(102, 126, 234, 0.3);
  }
}

.status-badge {
  margin-bottom: 28px;
}

.progress-info {
  max-width: 400px;
  margin: 0 auto;
  text-align: left;

  p {
    color: #b19cd9;
    margin-bottom: 10px;
    font-size: 14px;

    strong {
      color: #764ba2;
      font-size: 18px;
    }
  }
}
</style>
