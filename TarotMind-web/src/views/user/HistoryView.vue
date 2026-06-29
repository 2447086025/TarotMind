<template>
  <div class="page-container">
    <div class="coming-soon">
      <div class="icon-wrapper">
        <div class="time-ring"></div>
        <el-icon class="main-icon" :size="120"><Clock /></el-icon>
      </div>

      <h1 class="title">历史记录</h1>
      <h2 class="subtitle">Reading History</h2>

      <p class="description">
        📜 您的每一次塔罗解读都将被完整保存与追踪
      </p>

      <div class="features">
        <div class="feature-item">
          <el-icon><Document /></el-icon>
          <span>完整解读存档</span>
        </div>
        <div class="feature-item">
          <el-icon><Search /></el-icon>
          <span>智能检索过滤</span>
        </div>
        <div class="feature-item">
          <el-icon><TrendCharts /></el-icon>
          <span>数据分析可视化</span>
        </div>
      </div>

      <div class="status-badge">
        <el-tag type="success" size="large" effect="dark">
          📊 敬请期待 · Coming Soon
        </el-tag>
      </div>

      <div class="progress-info">
        <p>开发进度：<strong>68%</strong></p>
        <el-progress :percentage="68" :stroke-width="10" color="#52c41a" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { Clock, Document, Search, TrendCharts } from '@element-plus/icons-vue'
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

.time-ring {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 190px;
  height: 190px;
  border: 3px solid transparent;
  border-top-color: rgba(82, 196, 26, 0.4);
  border-right-color: rgba(82, 196, 26, 0.2);
  border-radius: 50%;
  animation: spin 3s linear infinite;

  &::before,
  &::after {
    content: '';
    position: absolute;
    border-radius: 50%;
  }

  &::before {
    width: 210px;
    height: 210px;
    top: -10px;
    left: -10px;
    border: 2px solid transparent;
    border-bottom-color: rgba(82, 196, 26, 0.3);
    animation: spin 4s linear infinite reverse;
  }

  &::after {
    width: 230px;
    height: 230px;
    top: -20px;
    left: -20px;
    border: 2px solid transparent;
    border-left-color: rgba(82, 196, 26, 0.2);
    animation: spin 5s linear infinite;
  }
}

@keyframes spin {
  from { transform: translate(-50%, -50%) rotate(0deg); }
  to { transform: translate(-50%, -50%) rotate(360deg); }
}

.main-icon {
  position: relative;
  z-index: 1;
  background: linear-gradient(135deg, #52c41a, #73d13d);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 20px rgba(82, 196, 26, 0.5));
  animation: pulse-glow 2s ease-in-out infinite;
}

@keyframes pulse-glow {
  0%, 100% { filter: drop-shadow(0 0 20px rgba(82, 196, 26, 0.4)); transform: scale(1); }
  50% { filter: drop-shadow(0 0 35px rgba(115, 209, 61, 0.7)); transform: scale(1.05); }
}

.title {
  font-size: 42px;
  font-weight: bold;
  margin: 0 0 12px;
  background: linear-gradient(135deg, #52c41a, #73d13d);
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
  background: rgba(82, 196, 26, 0.08);
  border: 1px solid rgba(115, 209, 61, 0.25);
  border-radius: 10px;
  color: #b19cd9;
  font-size: 14px;
  transition: all 0.3s ease;

  .el-icon {
    font-size: 18px;
    color: #73d13d;
  }

  &:hover {
    background: rgba(82, 196, 26, 0.15);
    border-color: rgba(115, 209, 61, 0.5);
    transform: translateY(-3px);
    box-shadow: 0 5px 20px rgba(82, 196, 26, 0.3);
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
      color: #73d13d;
      font-size: 18px;
    }
  }
}
</style>
