<template>
  <div class="error-page">
    <div class="error-container">
      <div class="error-icon-wrapper">
        <div class="not-found-ring"></div>
        <el-icon class="error-icon" :size="150"><QuestionFilled /></el-icon>
      </div>

      <h1 class="error-code">404</h1>
      <h2 class="error-title">页面未找到</h2>
      <p class="error-description">
        🔍 抱歉，您访问的页面不存在或已被移除
      </p>

      <div class="error-details">
        <p>可能的原因：</p>
        <ul>
          <li>输入的网址不正确</li>
          <li>链接已过期或失效</li>
          <li>页面已被删除或移动</li>
        </ul>
      </div>

      <div class="action-buttons">
        <el-button type="primary" size="large" @click="$router.push('/home')">
          <el-icon><HomeFilled /></el-icon>
          返回首页
        </el-button>
        <el-button size="large" @click="$router.push('/dashboard/draw')">
          <el-icon><MagicStick /></el-icon>
          进入控制台
        </el-button>
      </div>

      <p class="hint-text">
        如果问题持续存在，请联系技术支持
      </p>
    </div>
  </div>
</template>

<script setup>
import { QuestionFilled, HomeFilled, MagicStick } from '@element-plus/icons-vue'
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

.not-found-ring {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 240px;
  height: 240px;
  border: 3px dashed rgba(144, 147, 153, 0.3);
  border-radius: 50%;
  animation: ring-rotate 8s linear infinite;

  &::before,
  &::after {
    content: '';
    position: absolute;
    border-radius: 50%;
    border: 2px solid transparent;
  }

  &::before {
    width: 280px;
    height: 280px;
    top: -20px;
    left: -20px;
    border-top-color: rgba(138, 43, 226, 0.2);
    animation: ring-rotate 10s linear infinite reverse;
  }

  &::after {
    width: 320px;
    height: 320px;
    top: -40px;
    left: -40px;
    border-bottom-color: rgba(218, 112, 214, 0.2);
    animation: ring-rotate 12s linear infinite;
  }
}

@keyframes ring-rotate {
  from { transform: translate(-50%, -50%) rotate(0deg); }
  to { transform: translate(-50%, -50%) rotate(360deg); }
}

.error-icon {
  position: relative;
  z-index: 1;
  color: #909399;
  filter: drop-shadow(0 0 30px rgba(144, 147, 153, 0.6));
  animation: question-float 3s ease-in-out infinite;
}

@keyframes question-float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-12px); }
}

.error-code {
  font-size: 120px;
  font-weight: bold;
  margin: 0 0 16px;
  background: linear-gradient(135deg, #909399, #b1b3b8);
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
  background: rgba(144, 147, 153, 0.08);
  border: 1px solid rgba(177, 179, 184, 0.2);
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 36px;

  p {
    color: #909399;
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
        content: '❓';
        position: absolute;
        left: 0;
        color: #909399;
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
    min-width: 180px;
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
