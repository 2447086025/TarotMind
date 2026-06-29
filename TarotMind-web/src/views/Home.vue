<template>
  <div class="home-container">
    <!-- 星空背景 -->
    <div class="starfield"></div>

    <!-- 主内容区域 -->
    <div class="main-content">
      <!-- Logo 区域 -->
      <header class="hero-section">
        <div class="mystical-orb"></div>
        <div class="tarot-symbols">🔮 ✨ 🌙</div>
        <h1 class="main-title">TarotMind</h1>
        <p class="tagline">探索命运的奥秘</p>
      </header>

      <!-- 按钮组 -->
      <section class="action-section">
        <router-link to="/login" class="btn btn-primary">
          <span class="btn-icon">🌟</span>
          <span>立即登录</span>
          <span class="btn-glow"></span>
        </router-link>

        <router-link to="/register" class="btn btn-secondary">
          <span class="btn-icon">✨</span>
          <span>免费注册</span>
          <span class="btn-glow"></span>
        </router-link>
      </section>

      <!-- 版权信息 -->
      <footer class="footer">
        <p>🎴 TarotMind · 塔罗牌智能决策辅助系统</p>
      </footer>
    </div>

    <!-- 浮动装饰 -->
    <div class="floating-elements">
      <div class="float-item star-1">⭐</div>
      <div class="float-item star-2">✨</div>
      <div class="float-item moon">🌙</div>
    </div>
  </div>
</template>

<script setup>
</script>

<style lang="scss" scoped>
.home-container {
  min-height: 100vh;
  position: relative;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
}

// 星空背景
.starfield {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background:
    radial-gradient(2px 2px at 10% 15%, rgba(255, 255, 255, 0.8), transparent),
    radial-gradient(2px 2px at 25% 35%, rgba(255, 255, 255, 0.6), transparent),
    radial-gradient(1.5px 1.5px at 45% 20%, rgba(255, 255, 255, 0.7), transparent),
    radial-gradient(2px 2px at 65% 55%, rgba(255, 255, 255, 0.6), transparent),
    radial-gradient(1.5px 1.5px at 85% 30%, rgba(255, 255, 255, 0.8), transparent),
    radial-gradient(2px 2px at 15% 75%, rgba(255, 255, 255, 0.7), transparent),
    radial-gradient(1.5px 1.5px at 55% 85%, rgba(255, 255, 255, 0.6), transparent);
  background-size: 200% 200%;
  animation: twinkle 8s ease-in-out infinite alternate;
  z-index: 0;
}

@keyframes twinkle {
  0% { background-position: 0% 0%; opacity: 0.4; }
  50% { opacity: 0.9; }
  100% { background-position: 100% 100%; opacity: 0.4; }
}

// 主内容
.main-content {
  position: relative;
  z-index: 1;
  text-align: center;
  padding: 60px 40px;
  max-width: 500px;

  @media (max-width: 480px) {
    padding: 40px 24px;
  }
}

// Hero 区域
.hero-section {
  margin-bottom: 56px;
}

.mystical-orb {
  width: 120px;
  height: 120px;
  margin: 0 auto 28px;
  border-radius: 50%;
  background:
    radial-gradient(circle at 30% 30%, rgba(218, 112, 214, 0.4), transparent),
    radial-gradient(circle at 70% 70%, rgba(138, 43, 226, 0.4), transparent);
  box-shadow:
    0 0 50px rgba(138, 43, 226, 0.7),
    inset 0 0 35px rgba(186, 85, 211, 0.3);
  animation: pulse 3s ease-in-out infinite;

  @media (max-width: 480px) {
    width: 90px;
    height: 90px;
    margin-bottom: 20px;
  }
}

@keyframes pulse {
  0%, 100% {
    transform: scale(1);
    box-shadow:
      0 0 50px rgba(138, 43, 226, 0.7),
      inset 0 0 35px rgba(186, 85, 211, 0.3);
  }
  50% {
    transform: scale(1.05);
    box-shadow:
      0 0 70px rgba(218, 112, 214, 0.9),
      inset 0 0 45px rgba(186, 85, 211, 0.4);
  }
}

.tarot-symbols {
  font-size: 36px;
  letter-spacing: 14px;
  margin-bottom: 24px;
  animation: float 3s ease-in-out infinite;

  @media (max-width: 480px) {
    font-size: 28px;
    letter-spacing: 10px;
    margin-bottom: 18px;
  }
}

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-12px); }
}

.main-title {
  font-size: 68px;
  font-weight: bold;
  font-family: Georgia, serif;
  background: linear-gradient(
    135deg,
    #da70d6 0%,
    #9370db 25%,
    #ba55d3 50%,
    #dda0dd 75%,
    #da70d6 100%
  );
  background-size: 300% 300%;
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: 6px;
  margin-bottom: 16px;
  text-shadow: 0 0 50px rgba(218, 112, 214, 0.6);
  animation: gradientShift 5s ease infinite;

  @media (max-width: 768px) {
    font-size: 52px;
    letter-spacing: 4px;
  }

  @media (max-width: 480px) {
    font-size: 40px;
    letter-spacing: 3px;
  }
}

@keyframes gradientShift {
  0% { background-position: 0% 50%; }
  50% { background-position: 100% 50%; }
  100% { background-position: 0% 50%; }
}

.tagline {
  color: #b19cd9;
  font-size: 19px;
  letter-spacing: 4px;
  font-style: italic;
  opacity: 0.95;

  @media (max-width: 480px) {
    font-size: 16px;
    letter-spacing: 2px;
  }
}

// 按钮区域
.action-section {
  display: flex;
  flex-direction: column;
  gap: 20px;
  align-items: center;
  margin-bottom: 52px;

  @media (max-width: 480px) {
    gap: 16px;
    margin-bottom: 40px;
  }
}

.btn {
  position: relative;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  width: 100%;
  max-width: 320px;
  padding: 18px 36px;
  font-size: 18px;
  font-weight: 600;
  border-radius: 12px;
  text-decoration: none;
  overflow: hidden;
  transition: all 0.4s ease;
  letter-spacing: 1.5px;

  .btn-icon {
    font-size: 24px;
    transition: all 0.4s ease;
  }

  .btn-glow {
    position: absolute;
    top: 0;
    left: -100%;
    width: 100%;
    height: 100%;
    background: linear-gradient(
      90deg,
      transparent,
      rgba(255, 255, 255, 0.25),
      transparent
    );
    transition: left 0.6s ease;
  }

  &:hover {
    transform: translateY(-4px);

    .btn-icon {
      transform: scale(1.2) rotate(10deg);
    }

    .btn-glow {
      left: 100%;
    }
  }

  &:active {
    transform: translateY(-2px);
  }

  &.btn-primary {
    background: linear-gradient(135deg, #8a2be2, #ba55d3, #da70d6);
    color: white;
    box-shadow: 0 8px 30px rgba(138, 43, 226, 0.5);

    &:hover {
      box-shadow: 0 12px 40px rgba(138, 43, 226, 0.7);
    }
  }

  &.btn-secondary {
    background: transparent;
    color: #dda0dd;
    border: 2px solid rgba(186, 85, 211, 0.6);
    box-shadow: 0 4px 20px rgba(138, 43, 226, 0.2);

    &:hover {
      background: rgba(138, 43, 226, 0.15);
      border-color: rgba(218, 112, 214, 0.8);
      box-shadow: 0 8px 30px rgba(138, 43, 226, 0.4);
    }
  }

  @media (max-width: 480px) {
    padding: 16px 28px;
    font-size: 17px;
    max-width: 280px;
  }
}

// 底部版权
.footer {
  p {
    color: rgba(147, 112, 219, 0.6);
    font-size: 13px;
    font-style: italic;
    line-height: 1.8;
  }
}

// 浮动装饰元素
.floating-elements {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
  overflow: hidden;
}

.float-item {
  position: absolute;
  font-size: 28px;
  opacity: 0.5;
  animation: floatAround 15s ease-in-out infinite;

  &.star-1 {
    top: 15%;
    left: 8%;
    animation-delay: 0s;
    animation-duration: 12s;
  }

  &.star-2 {
    top: 25%;
    right: 12%;
    animation-delay: 3s;
    animation-duration: 14s;
  }

  &.moon {
    bottom: 20%;
    left: 15%;
    animation-delay: 6s;
    animation-duration: 16s;
    font-size: 34px;
  }
}

@keyframes floatAround {
  0%, 100% {
    transform: translate(0, 0) rotate(0deg) scale(1);
    opacity: 0.5;
  }
  25% {
    transform: translate(20px, -30px) rotate(90deg) scale(1.1);
    opacity: 0.7;
  }
  50% {
    transform: translate(-15px, -50px) rotate(180deg) scale(0.9);
    opacity: 0.4;
  }
  75% {
    transform: translate(25px, -20px) rotate(270deg) scale(1.05);
    opacity: 0.6;
  }
}
</style>
