<template>
  <div class="page-container">
    <div class="coming-soon">
      <div class="icon-wrapper">
        <div class="settings-orbit"></div>
        <el-icon class="main-icon" :size="120"><UserFilled /></el-icon>
      </div>

      <h1 class="title">账号设置</h1>
      <h2 class="subtitle">Account Settings</h2>

      <p class="description">
        ⚙️ 管理您的个人信息、安全设置与应用偏好
      </p>

      <div class="features">
        <div class="feature-item">
          <el-icon><EditPen /></el-icon>
          <span>个人资料编辑</span>
        </div>
        <div class="feature-item">
          <el-icon><Lock /></el-icon>
          <span>安全密码管理</span>
        </div>
        <div class="feature-item">
          <el-icon><Bell /></el-icon>
          <span>通知偏好设置</span>
        </div>
      </div>

      <div class="status-badge">
        <el-tag size="large" effect="dark" color="#909399">
          🔧 敬请期待 · Coming Soon
        </el-tag>
      </div>

      <div class="progress-info">
        <p>开发进度：<strong>60%</strong></p>
        <el-progress :percentage="60" :stroke-width="10" color="#909399" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { UserFilled, EditPen, Lock, Bell } from '@element-plus/icons-vue'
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

.settings-orbit {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 200px;
  height: 200px;
  border: 2px dashed rgba(144, 147, 153, 0.3);
  border-radius: 50%;
  animation: orbit-rotate 10s linear infinite;

  &::before {
    content: '⚙';
    position: absolute;
    top: -12px;
    left: 50%;
    transform: translateX(-50%);
    font-size: 24px;
    animation: orbit-spin 5s linear infinite;
  }
}

@keyframes orbit-rotate {
  from { transform: translate(-50%, -50%) rotate(0deg); }
  to { transform: translate(-50%, -50%) rotate(360deg); }
}

@keyframes orbit-spin {
  from { transform: translateX(-50%) rotate(0deg); }
  to { transform: translateX(-50%) rotate(360deg); }
}

.main-icon {
  position: relative;
  z-index: 1;
  background: linear-gradient(135deg, #909399, #b1b3b8);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 20px rgba(144, 147, 153, 0.5));
  animation: settings-float 3s ease-in-out infinite;
}

@keyframes settings-float {
  0%, 100% { transform: translateY(0) scale(1); }
  33% { transform: translateY(-8px) scale(1.02); }
  66% { transform: translateY(4px) scale(0.98); }
}

.title {
  font-size: 42px;
  font-weight: bold;
  margin: 0 0 12px;
  background: linear-gradient(135deg, #909399, #b1b3b8);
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
  background: rgba(144, 147, 153, 0.08);
  border: 1px solid rgba(177, 179, 184, 0.25);
  border-radius: 10px;
  color: #b19cd9;
  font-size: 14px;
  transition: all 0.3s ease;

  .el-icon {
    font-size: 18px;
    color: #b1b3b8;
  }

  &:hover {
    background: rgba(144, 147, 153, 0.15);
    border-color: rgba(177, 179, 184, 0.5);
    transform: translateY(-3px);
    box-shadow: 0 5px 20px rgba(144, 147, 153, 0.3);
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
      color: #b1b3b8;
      font-size: 18px;
    }
  }
}
</style>
