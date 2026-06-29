<template>
  <div class="error-page">
    <div class="error-container">
      <div class="error-icon-wrapper">
        <div class="forbidden-circle"></div>
        <el-icon class="error-icon" :size="150"><WarningFilled /></el-icon>
      </div>

      <h1 class="error-code">403</h1>
      <h2 class="error-title">无权限访问</h2>
      <p class="error-description">
        ⛔ 抱歉，您没有权限访问此页面
      </p>

      <div class="error-details">
        <p>可能的原因：</p>
        <ul>
          <li>该功能仅对管理员开放</li>
          <li>您的账号权限不足</li>
          <li>需要联系管理员提升权限</li>
        </ul>
      </div>

      <div class="action-buttons">
        <el-button type="primary" size="large" @click="$router.push('/dashboard/draw')">
          <el-icon><HomeFilled /></el-icon>
          返回首页
        </el-button>
        <el-button size="large" @click="$router.back()">
          <el-icon><Back /></el-icon>
          返回上页
        </el-button>
      </div>

      <p class="hint-text">
        如有疑问，请联系系统管理员
      </p>
    </div>
  </div>
</template>

<script setup>
import { WarningFilled, HomeFilled, Back } from '@element-plus/icons-vue'
</script>

<style lang="scss" scoped>
.error-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #0a0e27 0%, #1a1f3a 100%);
  padding: 20px;
}

.error-container {
  text-align: center;
  max-width: 600px;
}

.error-icon-wrapper {
  position: relative;
  display: inline-block;
  margin-bottom: 30px;
}

.forbidden-circle {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 220px;
  height: 220px;
  border: 4px solid rgba(245, 108, 108, 0.2);
  border-radius: 50%;
  animation: forbidden-pulse 2s ease-in-out infinite;

  &::before,
  &::after {
    content: '';
    position: absolute;
    border-radius: 50%;
    border: 3px solid rgba(245, 108, 108, 0.15);
  }

  &::before {
    width: 260px;
    height: 260px;
    top: -20px;
    left: -20px;
    animation: forbidden-pulse 2.5s ease-in-out infinite reverse;
  }

  &::after {
    width: 300px;
    height: 300px;
    top: -40px;
    left: -40px;
    animation: forbidden-pulse 3s ease-in-out infinite;
  }
}

@keyframes forbidden-pulse {
  0%, 100% { transform: translate(-50%, -50%) scale(1); opacity: 0.5; }
  50% { transform: translate(-50%, -50%) scale(1.05); opacity: 0.8; }
}

.error-icon {
  position: relative;
  z-index: 1;
  color: #f56c6c;
  filter: drop-shadow(0 0 30px rgba(245, 108, 108, 0.6));
  animation: error-shake 0.5s ease-in-out infinite alternate;
}

@keyframes error-shake {
  from { transform: rotate(-3deg); }
  to { transform: rotate(3deg); }
}

.error-code {
  font-size: 120px;
  font-weight: bold;
  margin: 0 0 16px;
  background: linear-gradient(135deg, #f56c6c, #e63946);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  letter-spacing: 8px;
  line-height: 1;
}

.error-title {
  font-size: 32px;
  color: #da70d6;
  font-weight: 600;
  margin: 0 0 20px;
  letter-spacing: 2px;
}

.error-description {
  font-size: 18px;
  color: #b19cd9;
  line-height: 1.8;
  margin-bottom: 32px;
}

.error-details {
  background: rgba(245, 108, 108, 0.08);
  border: 1px solid rgba(252, 163, 162, 0.2);
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 36px;

  p {
    color: #f56c6c;
    font-weight: 600;
    margin-bottom: 12px;
    font-size: 16px;
  }

  ul {
    list-style: none;
    padding: 0;
    margin: 0;
    text-align: left;

    li {
      color: #e6e6fa;
      padding: 8px 0;
      padding-left: 28px;
      position: relative;
      font-size: 14px;

      &::before {
        content: '⚠';
        position: absolute;
        left: 0;
        color: #f56c6c;
      }
    }
  }
}

.action-buttons {
  display: flex;
  gap: 16px;
  justify-content: center;
  margin-bottom: 32px;
  flex-wrap: wrap;

  .el-button {
    min-width: 160px;
    height: 48px;
    font-size: 16px;
    font-weight: 600;
    border-radius: 10px;
    transition: all 0.3s ease;

    &:hover {
      transform: translateY(-3px);
      box-shadow: 0 8px 25px rgba(138, 43, 226, 0.35);
    }
  }
}

.hint-text {
  color: #9370db;
  font-size: 14px;
  opacity: 0.7;
}
</style>
