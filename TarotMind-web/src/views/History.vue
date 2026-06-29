<template>
  <div class="history-container">
    <div class="coming-soon-card">
      <div class="mystical-orb"></div>
      <div class="tarot-symbols">📜 ✨ 🌟</div>
      <h1 class="title">历史记录</h1>
      <p class="subtitle">查看您的塔罗牌解读历程</p>

      <div class="feature-preview">
        <div class="preview-item">
          <span class="icon">🎴</span>
          <span>抽牌记录</span>
        </div>
        <div class="preview-item">
          <span class="icon">🤖</span>
          <span>AI 解读结果</span>
        </div>
        <div class="preview-item">
          <span class="icon">📊</span>
          <span>数据分析</span>
        </div>
      </div>

      <el-button type="primary" size="large" @click="$router.push('/dashboard')" class="back-btn">
        返回首页
      </el-button>
    </div>
  </div>
</template>

<script setup>
</script>

<style lang="scss" scoped>
.history-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
}

.coming-soon-card {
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

.mystical-orb {
  width: 100px;
  height: 100px;
  margin: 0 auto 24px;
  border-radius: 50%;
  background:
    radial-gradient(circle at 30% 30%, rgba(218, 112, 214, 0.4), transparent),
    radial-gradient(circle at 70% 70%, rgba(138, 43, 226, 0.4), transparent);
  box-shadow: 0 0 40px rgba(138, 43, 226, 0.6);
  animation: pulse 3s ease-in-out infinite;
}

@keyframes pulse {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.05); }
}

.tarot-symbols {
  font-size: 40px;
  letter-spacing: 12px;
  margin-bottom: 20px;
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

.feature-preview {
  display: flex;
  justify-content: center;
  gap: 20px;
  margin-bottom: 36px;
  flex-wrap: wrap;

  .preview-item {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 8px;
    padding: 20px 28px;
    background: linear-gradient(135deg, rgba(138, 43, 226, 0.15), rgba(75, 0, 130, 0.25));
    border: 2px solid rgba(186, 85, 211, 0.4);
    border-radius: 12px;
    transition: all 0.3s ease;

    &:hover {
      transform: translateY(-5px);
      box-shadow: 0 8px 25px rgba(138, 43, 226, 0.3);
    }

    .icon {
      font-size: 32px;
    }

    span:last-child {
      color: #dda0dd;
      font-size: 14px;
      font-weight: 500;
    }
  }
}

.back-btn {
  min-width: 160px;
  background: linear-gradient(135deg, #8a2be2, #ba55d3);

  &:hover {
    box-shadow: 0 0 25px rgba(138, 43, 226, 0.5);
    transform: translateY(-2px);
  }
}
</style>
