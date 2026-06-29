<template>
  <div class="page-container">
    <div class="coming-soon admin-page">
      <div class="icon-wrapper">
        <div class="grid-matrix"></div>
        <el-icon class="main-icon" :size="120"><Grid /></el-icon>
      </div>

      <h1 class="title">牌阵管理</h1>
      <h2 class="subtitle">Spread Configuration</h2>

      <p class="description">
        🎯 自定义塔罗牌阵布局、规则与解读模板
      </p>

      <div class="features">
        <div class="feature-item">
          <el-icon><SetUp /></el-icon>
          <span>可视化布局编辑器</span>
        </div>
        <div class="feature-item">
          <el-icon><Connection /></el-icon>
          <span>位置关联配置</span>
        </div>
        <div class="feature-item">
          <el-icon><MagicStick /></el-icon>
          <span>解读模板定制</span>
        </div>
      </div>

      <div class="status-badge">
        <el-tag type="warning" size="large" effect="dark">
          ⚡ 敬请期待 · Coming Soon
        </el-tag>
      </div>

      <div class="progress-info">
        <p>开发进度：<strong>48%</strong></p>
        <el-progress :percentage="48" :stroke-width="10" color="#e6a23c" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { Grid, SetUp, Connection, MagicStick } from '@element-plus/icons-vue'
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

  &.admin-page {
    .feature-item {
      background: rgba(230, 162, 60, 0.08);
      border-color: rgba(240, 186, 104, 0.25);

      .el-icon {
        color: #e6a23c;
      }

      &:hover {
        background: rgba(230, 162, 60, 0.15);
        border-color: rgba(240, 186, 104, 0.5);
        box-shadow: 0 5px 20px rgba(230, 162, 60, 0.3);
      }
    }
  }
}

.icon-wrapper {
  position: relative;
  display: inline-block;
  margin-bottom: 30px;
}

.grid-matrix {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 220px;
  height: 220px;
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  grid-template-rows: repeat(4, 1fr);
  gap: 8px;
  animation: matrix-pulse 4s ease-in-out infinite;

  &::before,
  &::after {
    content: '';
    grid-column: 1 / -1;
    height: 100%;
    background: repeating-linear-gradient(
      90deg,
      transparent,
      transparent 40px,
      rgba(230, 162, 60, 0.15) 40px,
      rgba(230, 162, 60, 0.15) 42px
    );
  }

  &::before {
    transform: skewX(-10deg);
  }

  &::after {
    transform: skewX(10deg);
  }
}

@keyframes matrix-pulse {
  0%, 100% { opacity: 0.3; transform: translate(-50%, -50%) scale(1); }
  50% { opacity: 0.7; transform: translate(-50%, -50%) scale(1.05); }
}

.main-icon {
  position: relative;
  z-index: 1;
  background: linear-gradient(135deg, #e6a23c, #f0ba68);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 25px rgba(230, 162, 60, 0.6));
  animation: grid-rotate 6s linear infinite;
}

@keyframes grid-rotate {
  from { filter: drop-shadow(0 0 20px rgba(230, 162, 60, 0.4)); }
  to { filter: drop-shadow(0 0 35px rgba(240, 186, 104, 0.8)) hue-rotate(360deg); }
}

.title {
  font-size: 42px;
  font-weight: bold;
  margin: 0 0 12px;
  background: linear-gradient(135deg, #e6a23c, #f0ba68);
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
  border-radius: 10px;
  color: #b19cd9;
  font-size: 14px;
  transition: all 0.3s ease;

  .el-icon {
    font-size: 18px;
  }

  &:hover {
    transform: translateY(-3px);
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
      color: #e6a23c;
      font-size: 18px;
    }
  }
}
</style>
