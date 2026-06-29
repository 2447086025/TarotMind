<template>
  <div class="dashboard-container">
    <div class="welcome-card">
      <div class="tarot-symbols">🔮 ✨ 🌙</div>
      <h1 class="title">欢迎回来，旅者</h1>
      <p class="subtitle">命运之轮已为您转动，新的旅程即将开始...</p>

      <div class="coming-soon">
        <div class="icon">🎴</div>
        <h2>更多功能即将解锁</h2>
        <p>塔罗牌抽牌 · AI智能解读 · 历史记录查询</p>
      </div>

      <el-button type="primary" size="large" @click="handleLogout" class="logout-btn">
        退出登录
      </el-button>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

function handleLogout() {
  userStore.logout()
  ElMessage.success('已安全退出')
  router.push('/login')
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
}

.welcome-card {
  max-width: 600px;
  width: 100%;
  background: rgba(26, 5, 51, 0.95);
  border-radius: 20px;
  border: 2px solid rgba(138, 43, 226, 0.3);
  box-shadow: 0 0 50px rgba(138, 43, 226, 0.3);
  padding: 60px 40px;
  text-align: center;
  animation: fadeInUp 0.8s ease-out;
}

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.tarot-symbols {
  font-size: 48px;
  letter-spacing: 16px;
  margin-bottom: 24px;
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-10px); }
}

.title {
  font-size: 36px;
  font-family: Georgia, serif;
  background: linear-gradient(135deg, #da70d6, #9370db);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin-bottom: 12px;
}

.subtitle {
  color: #b19cd9;
  font-size: 16px;
  margin-bottom: 40px;
  font-style: italic;
}

.coming-soon {
  background: linear-gradient(135deg, rgba(138, 43, 226, 0.15), rgba(75, 0, 130, 0.25));
  border: 2px solid rgba(186, 85, 211, 0.4);
  border-radius: 16px;
  padding: 32px;
  margin-bottom: 36px;

  .icon {
    font-size: 56px;
    margin-bottom: 16px;
  }

  h2 {
    color: #dda0dd;
    font-size: 22px;
    margin-bottom: 8px;
  }

  p {
    color: #b19cd9;
    font-size: 14px;
  }
}

.logout-btn {
  min-width: 160px;
  background: linear-gradient(135deg, #8a2be2, #ba55d3);

  &:hover {
    box-shadow: 0 0 25px rgba(138, 43, 226, 0.5);
    transform: translateY(-2px);
  }
}
</style>
