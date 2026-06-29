<template>
  <div class="page-container">
    <div class="coming-soon">
      <div class="icon-wrapper">
        <div class="magic-circle"></div>
        <el-icon class="main-icon" :size="120"><MagicStick /></el-icon>
      </div>

      <h1 class="title">抽牌功能</h1>
      <h2 class="subtitle">Tarot Card Drawing</h2>

      <p class="description">
        🎴 AI驱动的塔罗牌抽取系统即将上线
      </p>

      <div class="features">
        <div class="feature-item">
          <el-icon><Cpu /></el-icon>
          <span>智能选牌算法</span>
        </div>
        <div class="feature-item">
          <el-icon><MagicStick /></el-icon>
          <span>78张完整塔罗牌组</span>
        </div>
        <div class="feature-item">
          <el-icon><Star /></el-icon>
          <span>个性化解读体验</span>
        </div>
      </div>

      <div class="status-badge">
        <el-tag type="warning" size="large" effect="dark">
          🔮 敬请期待 · Coming Soon
        </el-tag>
      </div>

      <div class="progress-info">
        <p>开发进度：<strong>85%</strong></p>
        <el-progress :percentage="85" :stroke-width="10" color="#8a2be2" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { MagicStick, Cpu, Star } from '@element-plus/icons-vue'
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

.magic-circle {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 180px;
  height: 180px;
  border: 2px solid rgba(138, 43, 226, 0.3);
  border-radius: 50%;
  animation: rotate 8s linear infinite;

  &::before,
  &::after {
    content: '';
    position: absolute;
    border: 2px solid rgba(218, 112, 214, 0.2);
    border-radius: 50%;
  }

  &::before {
    width: 220px;
    height: 220px;
    top: -20px;
    left: -20px;
    animation: rotate 12s linear infinite reverse;
  }

  &::after {
    width: 260px;
    height: 260px;
    top: -40px;
    left: -40px;
    animation: rotate 16s linear infinite;
  }
}

@keyframes rotate {
  from { transform: translate(-50%, -50%) rotate(0deg); }
  to { transform: translate(-50%, -50%) rotate(360deg); }
}

.main-icon {
  position: relative;
  z-index: 1;
  background: linear-gradient(135deg, #8a2be2, #ba55d3);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 20px rgba(138, 43, 226, 0.5));
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-15px); }
}

.title {
  font-size: 42px;
  font-weight: bold;
  margin: 0 0 12px;
  background: linear-gradient(135deg, #da70d6, #9370db, #ba55d3);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  letter-spacing: 2px;
}

.subtitle {
  font-size: 20px;
  color: #b19cd9;
  font-weight: 300;
  margin: 0 0 24px;
  letter-spacing: 4px;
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
  background: rgba(138, 43, 226, 0.08);
  border: 1px solid rgba(186, 85, 211, 0.25);
  border-radius: 10px;
  color: #b19cd9;
  font-size: 14px;
  transition: all 0.3s ease;

  .el-icon {
    font-size: 18px;
    color: #da70d6;
  }

  &:hover {
    background: rgba(138, 43, 226, 0.15);
    border-color: rgba(218, 112, 214, 0.5);
    transform: translateY(-3px);
    box-shadow: 0 5px 20px rgba(138, 43, 226, 0.3);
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
      color: #da70d6;
      font-size: 18px;
    }
  }
}
</style>
