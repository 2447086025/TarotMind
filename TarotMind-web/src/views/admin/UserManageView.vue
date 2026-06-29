<template>
  <div class="page-container">
    <div class="coming-soon admin-page">
      <div class="icon-wrapper">
        <div class="user-network"></div>
        <el-icon class="main-icon" :size="120"><Avatar /></el-icon>
      </div>

      <h1 class="title">用户管理</h1>
      <h2 class="subtitle">User Management</h2>

      <p class="description">
        👥 监控用户活动、权限分配与系统使用统计
      </p>

      <div class="features">
        <div class="feature-item">
          <el-icon><UserFilled /></el-icon>
          <span>用户列表管理</span>
        </div>
        <div class="feature-item">
          <el-icon><Key /></el-icon>
          <span>角色权限控制</span>
        </div>
        <div class="feature-item">
          <el-icon><DataLine /></el-icon>
          <span>行为数据分析</span>
        </div>
      </div>

      <div class="status-badge">
        <el-tag type="info" size="large" effect="dark">
          👥 敬请期待 · Coming Soon
        </el-tag>
      </div>

      <div class="progress-info">
        <p>开发进度：<strong>42%</strong></p>
        <el-progress :percentage="42" :stroke-width="10" color="#909399" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { Avatar, UserFilled, Key, DataLine } from '@element-plus/icons-vue'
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
      background: rgba(144, 147, 153, 0.08);
      border-color: rgba(177, 179, 184, 0.25);

      .el-icon {
        color: #909399;
      }

      &:hover {
        background: rgba(144, 147, 153, 0.15);
        border-color: rgba(177, 179, 184, 0.5);
        box-shadow: 0 5px 20px rgba(144, 147, 153, 0.3);
      }
    }
  }
}

.icon-wrapper {
  position: relative;
  display: inline-block;
  margin-bottom: 30px;
}

.user-network {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 220px;
  height: 220px;

  &::before,
  &::after {
    content: '';
    position: absolute;
    border-radius: 50%;
    border: 2px solid rgba(144, 147, 153, 0.2);
  }

  &::before {
    width: 180px;
    height: 180px;
    top: 20px;
    left: 20px;
    animation: network-expand 4s ease-in-out infinite;
  }

  &::after {
    width: 120px;
    height: 120px;
    top: 50px;
    left: 50px;
    animation: network-contract 3s ease-in-out infinite reverse;
  }

  span {
    position: absolute;
    width: 12px;
    height: 12px;
    background: rgba(144, 147, 153, 0.4);
    border-radius: 50%;
    box-shadow: 0 0 10px rgba(144, 147, 153, 0.6);

    &:nth-child(1) { top: 30%; left: 20%; animation: node-float 3s ease-in-out infinite; }
    &:nth-child(2) { top: 70%; left: 80%; animation: node-float 4s ease-in-out infinite 0.5s; }
    &:nth-child(3) { top: 20%; left: 75%; animation: node-float 3.5s ease-in-out infinite 1s; }
    &:nth-child(4) { top: 80%; left: 25%; animation: node-float 4.5s ease-in-out infinite 1.5s; }
  }
}

@keyframes network-expand {
  0%, 100% { transform: scale(1); opacity: 0.3; }
  50% { transform: scale(1.1); opacity: 0.6; }
}

@keyframes network-contract {
  0%, 100% { transform: scale(1); opacity: 0.4; }
  50% { transform: scale(0.95); opacity: 0.7; }
}

@keyframes node-float {
  0%, 100% { transform: translate(0, 0); }
  50% { transform: translate(10px, -15px); }
}

.main-icon {
  position: relative;
  z-index: 1;
  background: linear-gradient(135deg, #909399, #b1b3b8);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 25px rgba(144, 147, 153, 0.6));
  animation: user-pulse 2.5s ease-in-out infinite;
}

@keyframes user-pulse {
  0%, 100% {
    filter: drop-shadow(0 0 20px rgba(144, 147, 153, 0.4));
    transform: scale(1);
  }
  50% {
    filter: drop-shadow(0 0 35px rgba(177, 179, 184, 0.8));
    transform: scale(1.03);
  }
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
      color: #b1b3b8;
      font-size: 18px;
    }
  }
}
</style>
