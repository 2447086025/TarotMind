<template>
  <div class="register-container">
    <!-- 背景装饰 -->
    <div class="mystical-bg"></div>

    <div class="register-card">
      <!-- Logo区域 -->
      <div class="header-section">
        <div class="tarot-symbols">🔮 ✨ 🌙</div>
        <h1 class="logo">TarotMind</h1>
        <p class="subtitle">开启您的命运探索之旅</p>
      </div>

      <!-- 注册表单 -->
      <el-form
        ref="registerFormRef"
        :model="registerForm"
        :rules="registerRules"
        class="register-form"
        @submit.prevent="handleRegister"
      >
        <!-- 邮箱 -->
        <el-form-item prop="email">
          <el-input
            v-model="registerForm.email"
            placeholder="请输入邮箱地址（作为用户名）"
            prefix-icon="Message"
            size="large"
            clearable
          />
        </el-form-item>

        <!-- 昵称 -->
        <el-form-item prop="nickname">
          <el-input
            v-model="registerForm.nickname"
            placeholder="请输入昵称（不超过6个字）"
            prefix-icon="User"
            size="large"
            maxlength="6"
          />
        </el-form-item>

        <!-- 密码 -->
        <el-form-item prop="password">
          <el-input
            v-model="registerForm.password"
            type="password"
            placeholder="请输入密码（英文+数字组合，不超过6位）"
            prefix-icon="Lock"
            size="large"
            show-password
          />
        </el-form-item>

        <!-- 验证码 -->
        <el-form-item prop="code">
          <div class="code-input-wrapper">
            <el-input
              v-model="registerForm.code"
              placeholder="6位验证码"
              prefix-icon="Key"
              size="large"
              maxlength="6"
              @keyup.enter="handleRegister"
            />
            <el-button
              type="primary"
              size="large"
              :disabled="countdown > 0 || loading"
              @click="sendCode"
              class="code-btn"
            >
              {{ countdown > 0 ? `${countdown}s` : '获取验证码' }}
            </el-button>
          </div>
        </el-form-item>

        <!-- 注册按钮 -->
        <el-form-item>
          <el-button
            type="primary"
            size="large"
            class="register-btn"
            :loading="loading"
            @click="handleRegister"
          >
            <span v-if="!loading">✨ 加入命运探索者行列</span>
            <span v-else>正在连接星辰...</span>
          </el-button>
        </el-form-item>

        <!-- 底部链接区域（对称布局：左-返回首页 | 右-登录链接） -->
        <div class="footer-links">
          <router-link to="/home" class="link back-home-link">
            ⬅ 返回首页
          </router-link>
          <router-link to="/login" class="link auth-link">
            已有账号？立即登录
          </router-link>
        </div>
      </el-form>
    </div>

    <!-- 版权信息 -->
    <div class="copyright">
      🎴 TarotMind · 塔罗牌智能决策辅助系统<br/>
      <small>由星辰指引 · 为您揭示未来的可能性</small>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { sendRegisterCode } from '@/api/user'

const router = useRouter()
const userStore = useUserStore()

const registerFormRef = ref(null)
const loading = ref(false)
const countdown = ref(0)

const registerForm = reactive({
  email: '',
  nickname: '',
  password: '',
  code: ''
})

const registerRules = {
  email: [
    { required: true, message: '请输入邮箱地址', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' },
    { max: 6, message: '昵称不能超过6个字', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    {
      pattern: /^(?=.*[a-zA-Z])(?=.*\d)[a-zA-Z\d]{1,6}$/,
      message: '密码必须是英文和数字的组合，且不能超过6位',
      trigger: 'blur'
    }
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { pattern: /^\d{6}$/, message: '验证码必须为6位数字', trigger: 'blur' }
  ]
}

// 发送验证码
async function sendCode() {
  if (!registerForm.email) {
    ElMessage.warning('请先输入邮箱地址')
    return
  }

  // 简单的邮箱格式校验
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  if (!emailRegex.test(registerForm.email)) {
    ElMessage.error('请输入正确的邮箱格式')
    return
  }

  try {
    await sendRegisterCode(registerForm.email)
    ElMessage.success('✨ 验证码已发送，请查收邮件')

    // 开始倒计时
    countdown.value = 60
    const timer = setInterval(() => {
      countdown.value--
      if (countdown.value <= 0) {
        clearInterval(timer)
      }
    }, 1000)
  } catch (error) {
    console.error('发送验证码失败:', error)
  }
}

// 注册
async function handleRegister() {
  if (!registerFormRef.value) return

  await registerFormRef.value.validate(async (valid) => {
    if (!valid) return

    loading.value = true
    try {
      await userStore.register(registerForm)
      ElMessage.success('🎉 注册成功！欢迎加入命运探索者的行列')

      setTimeout(() => {
        router.push('/login')
      }, 1500)
    } catch (error) {
      console.error('注册失败:', error)
    } finally {
      loading.value = false
    }
  })
}
</script>

<style lang="scss" scoped>
.register-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 20px;
  position: relative;
}

// 神秘背景效果
.mystical-bg {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background:
    radial-gradient(circle at 80% 30%, rgba(138, 43, 226, 0.15) 0%, transparent 50%),
    radial-gradient(circle at 20% 70%, rgba(218, 112, 214, 0.1) 0%, transparent 50%);
  pointer-events: none;
  z-index: 0;
}

// 注册卡片
.register-card {
  width: 100%;
  max-width: 480px;
  background: rgba(26, 5, 51, 0.95);
  border-radius: 20px;
  border: 2px solid rgba(138, 43, 226, 0.3);
  box-shadow: 0 0 50px rgba(138, 43, 226, 0.3), inset 0 0 60px rgba(75, 0, 130, 0.1);
  padding: 52px 44px 40px;
  position: relative;
  z-index: 1;
  backdrop-filter: blur(10px);
  animation: fadeInUp 0.8s ease-out;

  @media (max-width: 480px) {
    max-width: 100%;
    padding: 36px 28px 32px;
    border-radius: 16px;
  }

  @media (max-width: 375px) {
    padding: 28px 20px 28px;
  }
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

// 头部区域
.header-section {
  text-align: center;
  margin-bottom: 40px;   // 恢复到 40px（因为移除了顶部返回按钮）
}

.tarot-symbols {
  font-size: 30px;
  letter-spacing: 14px;
  margin-bottom: 18px;
  animation: float 3s ease-in-out infinite;

  @media (max-width: 480px) {
    font-size: 26px;
    letter-spacing: 10px;
    margin-bottom: 14px;
  }
}

@keyframes float {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-10px);
  }
}

.logo {
  font-size: 44px;
  font-weight: bold;
  font-family: Georgia, serif;
  background: linear-gradient(135deg, #da70d6, #9370db, #ba55d3);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: 3px;
  margin-bottom: 10px;
  text-shadow: 0 0 30px rgba(218, 112, 214, 0.5);

  @media (max-width: 480px) {
    font-size: 36px;
  }
}

.subtitle {
  color: #b19cd9;
  font-size: 15px;
  font-weight: 500;
  font-style: italic;
  letter-spacing: 2px;

  @media (max-width: 480px) {
    font-size: 13px;
  }
}

// 表单样式（优化版）
.register-form {
  .el-form-item {
    margin-bottom: 26px;

    &:last-of-type {
      margin-bottom: 24px;
    }
  }

  // 输入框容器
  :deep(.el-input__wrapper) {
    background: rgba(138, 43, 226, 0.08);
    border: 1.5px solid rgba(186, 85, 211, 0.4);
    border-radius: 12px;
    padding: 5px 14px;
    transition: all 0.3s ease;

    &:hover,
    &.is-focus {
      border-color: #da70d6;
      box-shadow: 0 0 18px rgba(218, 112, 214, 0.25);
      background: rgba(138, 43, 226, 0.12);
    }
  }

  // 输入框文字（核心：增大字体 + 加粗）
  :deep(.el-input__inner) {
    color: #e6e6fa;
    height: 52px;
    line-height: 52px;
    font-size: 17px;
    font-weight: 600;

    &::placeholder {
      color: rgba(230, 230, 250, 0.5);
      font-size: 16px;
      font-weight: 400;
    }
  }

  // 前缀图标（等比例放大）
  :deep(.el-input__prefix) {
    color: #b19cd9;
    font-size: 21px;

    .el-icon {
      font-size: 21px;
    }
  }

  // 后缀图标（密码眼睛、清除按钮等）
  :deep(.el-input__suffix) {
    font-size: 19px;

    .el-icon {
      font-size: 19px;
    }
  }

  // 错误提示文字
  :deep(.el-form-item__error) {
    font-size: 13px;
    font-weight: 500;
    padding-top: 4px;
  }
}

// 验证码输入框
.code-input-wrapper {
  display: flex;
  gap: 14px;
  width: 100%;
  align-items: stretch;

  .el-input {
    flex: 1;
  }

  // 验证码按钮（等比例放大 + 加粗）
  .code-btn {
    min-width: 140px;
    height: 52px;
    background: linear-gradient(135deg, #8a2be2, #ba55d3);
    border: none;
    border-radius: 12px;
    font-size: 15px;
    font-weight: 700;
    transition: all 0.3s ease;
    white-space: nowrap;

    &:hover:not(:disabled) {
      background: linear-gradient(135deg, #9370db, #da70d6);
      box-shadow: 0 0 24px rgba(138, 43, 226, 0.4);
      transform: translateY(-2px);
    }

    &:disabled {
      opacity: 0.7;
      cursor: not-allowed;
    }
  }
}

// 注册按钮（等比例放大 + 加粗）
.register-btn {
  width: 100%;
  height: 54px;
  font-size: 18px;
  font-weight: 700;
  border-radius: 13px;
  background: linear-gradient(135deg, #8a2be2, #ba55d3, #da70d6);
  border: none;
  letter-spacing: 2px;
  transition: all 0.4s ease;
  position: relative;
  overflow: hidden;

  &::before {
    content: '';
    position: absolute;
    top: 0;
    left: -100%;
    width: 100%;
    height: 100%;
    background: linear-gradient(
      90deg,
      transparent,
      rgba(255, 255, 255, 0.2),
      transparent
    );
    transition: left 0.5s ease;
  }

  &:hover:not(:disabled) {
    transform: translateY(-3px);
    box-shadow: 0 10px 35px rgba(138, 43, 226, 0.5);

    &::before {
      left: 100%;
    }
  }

  &:active:not(:disabled) {
    transform: translateY(-1px);
  }
}

// 底部链接区域（对称布局）
.footer-links {
  display: flex;                    // 使用 Flexbox 实现水平布局
  justify-content: space-between;   // 两端对齐（左右对称）
  align-items: center;             // 垂直居中
  margin-top: 28px;                 // 增加顶部间距
  padding: 0 4px;                   // 左右留出小间距

  // 统一链接样式（确保完全一致）
  .link {
    color: #b19cd9;                 // 相同颜色
    font-size: 15px;               // 相同字体大小
    font-weight: 600;              // 相同字重
    text-decoration: none;         // 无下划线
    transition: all 0.3s ease;     // 相同过渡效果
    position: relative;
    padding: 6px 12px;             // 内边距一致
    border-radius: 8px;            // 圆角一致

    // 悬停下划线动画（统一效果）
    &::after {
      content: '';
      position: absolute;
      bottom: 2px;
      left: 50%;                   // 从中心开始
      width: 0;
      height: 2px;
      background: linear-gradient(90deg, #da70d6, #9370db);
      transition: all 0.3s ease;
      transform: translateX(-50%);  // 居中对齐
    }

    &:hover {
      color: #dda0dd;              // 相同悬停颜色
      background: rgba(138, 43, 226, 0.08);  // 轻微背景

      &::after {
        width: 80%;                // 下划线展开（不占满宽度）
      }
    }
  }

  // 返回首页链接（左侧）
  .back-home-link {
    // 可以添加特殊样式（如果需要）
    // 目前与 auth-link 完全相同以保持对称
  }

  // 登录/注册链接（右侧）
  .auth-link {
    // 可以添加特殊样式（如果需要）
    // 目前与 back-home-link 完全相同以保持对称
  }
}

// 版权信息（加粗）
.copyright {
  text-align: center;
  margin-top: 34px;
  color: #9370db;
  font-size: 14px;
  font-weight: 500;
  line-height: 1.8;
  position: relative;
  z-index: 1;

  small {
    opacity: 0.7;
    font-size: 12px;
    font-weight: 400;
  }
}
</style>
