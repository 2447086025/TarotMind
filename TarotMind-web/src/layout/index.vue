<template>
  <div class="layout-container">
    <!-- 左侧菜单 -->
    <div class="sidebar" :class="{ 'is-collapse': isCollapse }">
      <!-- Logo 区域 -->
      <div class="logo-container">
        <h1 class="logo-title">
          <span class="logo-icon">🔮</span>
          <span v-show="!isCollapse" class="logo-text">TarotMind</span>
        </h1>
        <p v-show="!isCollapse" class="logo-subtitle">AI Decision System</p>
      </div>

      <!-- 菜单 -->
      <el-scrollbar>
        <el-menu
          :default-active="activeMenu"
          :collapse="isCollapse"
          :unique-opened="true"
          background-color="transparent"
          text-color="#b19cd9"
          active-text-color="#da70d6"
          router
        >
          <template v-for="menu in menuList" :key="menu.path">
            <!-- 有子菜单 -->
            <el-sub-menu v-if="menu.children && menu.children.length > 0" :index="menu.path">
              <template #title>
                <el-icon><component :is="menu.meta?.icon || 'Folder'" /></el-icon>
                <span>{{ menu.meta?.title }}</span>
              </template>

              <el-menu-item
                v-for="child in menu.children"
                :key="child.path"
                :index="`${menu.path}/${child.path}`"
              >
                <el-icon><component :is="child.meta?.icon || 'Document'" /></el-icon>
                <span>{{ child.meta?.title }}</span>
              </el-menu-item>
            </el-sub-menu>

            <!-- 无子菜单 -->
            <el-menu-item v-else :index="menu.path">
              <el-icon><component :is="menu.meta?.icon || 'Document'" /></el-icon>
              <span>{{ menu.meta?.title }}</span>
            </el-menu-item>
          </template>
        </el-menu>
      </el-scrollbar>
    </div>

    <!-- 主内容区 -->
    <div class="main-container">
      <!-- 顶部导航栏 -->
      <div class="navbar">
        <!-- 左侧：折叠按钮 + 面包屑 -->
        <div class="navbar-left">
          <el-icon class="collapse-btn" @click="toggleSidebar">
            <Fold v-if="!isCollapse" />
            <Expand v-else />
          </el-icon>

          <el-breadcrumb separator="/">
            <el-breadcrumb-item v-for="item in breadcrumbList" :key="item.path">
              {{ item.meta?.title }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>

        <!-- 右侧：用户信息 -->
        <div class="navbar-right">
          <!-- 角色标签 -->
          <el-tag :type="userStore.isAdmin ? 'danger' : 'primary'" size="large" effect="dark" class="role-tag">
            {{ userStore.isAdmin ? '管理员' : '用户' }}
          </el-tag>

          <!-- 用户头像与昵称 -->
          <el-dropdown trigger="click" @command="handleCommand">
            <div class="user-info">
              <el-avatar :size="40" :icon="UserFilled" class="user-avatar" />
              <span class="username">{{ userStore.nickname }}</span>
              <el-icon class="arrow"><ArrowDown /></el-icon>
            </div>

            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><UserFilled /></el-icon>账号设置
                </el-dropdown-item>
                <el-dropdown-item command="logout" divided>
                  <el-icon><SwitchButton /></el-icon>退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>

      <!-- 内容区域 -->
      <div class="app-main">
        <router-view v-slot="{ Component }">
          <transition name="fade-transform" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import {
  Fold,
  Expand,
  UserFilled,
  ArrowDown,
  SwitchButton,
  MagicStick,
  Cpu,
  Clock,
  Postcard,
  Grid,
  Avatar
} from '@element-plus/icons-vue'
import { ElMessageBox, ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const isCollapse = ref(false)

const activeMenu = computed(() => route.path)

const menuList = computed(() => {
  const role = userStore.role

  const userMenus = [
    {
      path: '/dashboard',
      meta: { title: '功能菜单', icon: 'MagicStick' },
      children: [
        { path: 'draw', meta: { title: '抽牌', icon: 'MagicStick' } },
        { path: 'analyze', meta: { title: 'AI分析', icon: 'Cpu' } },
        { path: 'history', meta: { title: '历史记录', icon: 'Clock' } },
        { path: 'profile', meta: { title: '账号设置', icon: 'UserFilled' } }
      ]
    }
  ]

  if (role === 'ADMIN') {
    userMenus.push({
      path: '/admin',
      meta: { title: '系统管理', icon: 'Setting' },
      children: [
        { path: 'cards', meta: { title: '塔罗牌管理', icon: 'Postcard' } },
        { path: 'spreads', meta: { title: '牌阵管理', icon: 'Grid' } },
        { path: 'users', meta: { title: '用户管理', icon: 'Avatar' } }
      ]
    })
  }

  return userMenus
})

const breadcrumbList = computed(() => route.matched.filter(item => item.meta && item.meta.title))

function toggleSidebar() {
  isCollapse.value = !isCollapse.value
}

async function handleCommand(command) {
  switch (command) {
    case 'profile':
      router.push('/dashboard/profile')
      break

    case 'logout':
      try {
        await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })

        userStore.logout()
        ElMessage.success('已成功退出登录')
      } catch (error) {
        // 用户取消
      }
      break
  }
}
</script>

<style lang="scss" scoped>
.layout-container {
  display: flex;
  height: 100vh;
  width: 100%;
  background: linear-gradient(135deg, #0a0e27 0%, #1a1f3a 100%);
}

// 左侧菜单
.sidebar {
  width: 260px;
  background: rgba(15, 10, 40, 0.95);
  border-right: 1px solid rgba(138, 43, 226, 0.2);
  display: flex;
  flex-direction: column;
  transition: width 0.3s ease;
  box-shadow: 4px 0 20px rgba(0, 0, 0, 0.3);
  backdrop-filter: blur(10px);

  &.is-collapse {
    width: 80px;

    .logo-text,
    .logo-subtitle {
      display: none;
    }

    .el-menu--collapse {
      width: 80px;
    }
  }
}

// Logo 区域
.logo-container {
  height: 100px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid rgba(138, 43, 226, 0.2);
  background: linear-gradient(180deg, rgba(138, 43, 226, 0.1) 0%, transparent 100%);
}

.logo-title {
  margin: 0;
  font-size: 26px;
  font-weight: bold;
  color: #da70d6;
  display: flex;
  align-items: center;
  gap: 10px;
  white-space: nowrap;
}

.logo-icon {
  font-size: 34px;
  animation: pulse 2s ease-in-out infinite;
}

@keyframes pulse {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.1);
  }
}

.logo-subtitle {
  margin: 6px 0 0;
  font-size: 14px;
  font-weight: 600;
  color: #b19cd9;
  letter-spacing: 2px;
  opacity: 0.8;
}

// 菜单样式
:deep(.el-menu) {
  border-right: none;
  padding: 16px 0;

  .el-menu-item,
  .el-sub-menu__title {
    height: 56px;
    line-height: 56px;
    margin: 6px 14px;
    border-radius: 10px;
    transition: all 0.3s ease;
    font-size: 16px;
    font-weight: 600;

    &:hover {
      background: rgba(138, 43, 226, 0.15) !important;
      color: #dda0dd !important;
    }

    &.is-active {
      background: linear-gradient(90deg, rgba(138, 43, 226, 0.3), transparent) !important;
      color: #da70d6 !important;
      border-left: 4px solid #da70d6;
      font-weight: 700;

      &::before {
        content: '';
        position: absolute;
        right: 14px;
        top: 50%;
        transform: translateY(-50%);
        width: 8px;
        height: 8px;
        background: #da70d6;
        border-radius: 50%;
        box-shadow: 0 0 12px #da70d6;
      }
    }

    .el-icon {
      font-size: 22px;
      margin-right: 12px;
    }
  }

  .el-sub-menu {
    .el-sub-menu__title {
      font-size: 17px;
      font-weight: 700;
    }

    .el-menu {
      background: rgba(0, 0, 0, 0.2) !important;

      .el-menu-item {
        height: 52px;
        line-height: 52px;
        margin: 4px 12px 4px 24px;
        font-size: 15px;
        font-weight: 600;
      }
    }
  }
}

// 主内容区
.main-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

// 顶部导航栏
.navbar {
  height: 70px;
  background: rgba(15, 10, 40, 0.95);
  border-bottom: 1px solid rgba(138, 43, 226, 0.2);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  backdrop-filter: blur(10px);
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.2);
}

.navbar-left {
  display: flex;
  align-items: center;
  gap: 20px;
}

.collapse-btn {
  font-size: 50px;
  color: #b19cd9;
  cursor: pointer;
  transition: all 0.3s ease;
  padding: 10px;
  border-radius: 8px;

  &:hover {
    color: #da70d6;
    background: rgba(138, 43, 226, 0.15);
  }
}

:deep(.el-breadcrumb) {
  font-size: 16px;

  .el-breadcrumb__inner {
    color: #b19cd9;
    font-weight: 600;
    font-size: 16px;

    &.is-link:hover {
      color: #da70d6;
    }
  }

  .el-breadcrumb__separator {
    color: #666;
    font-size: 16px;
  }
}

.navbar-right {
  display: flex;
  align-items: center;
  gap: 18px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 8px 16px;
  border-radius: 10px;
  transition: all 0.3s ease;

  &:hover {
    background: rgba(138, 43, 226, 0.15);
  }
}

.user-avatar {
  background: linear-gradient(135deg, #8a2be2, #ba55d3);
  border: 2px solid rgba(218, 112, 214, 0.5);
  box-shadow: 0 0 15px rgba(138, 43, 226, 0.4);
}

.username {
  color: #e6e6fa;
  font-size: 17px;
  font-weight: 700;
  max-width: 150px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.arrow {
  color: #b19cd9;
  font-size: 14px;
  transition: transform 0.3s ease;
}

.user-info:hover .arrow {
  transform: rotate(180deg);
}

.role-tag {
  font-size: 15px;
  font-weight: 700;
  padding: 6px 14px;
}

// 内容区域
.app-main {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
  position: relative;

  &::-webkit-scrollbar {
    width: 6px;
  }

  &::-webkit-scrollbar-thumb {
    background: rgba(138, 43, 226, 0.3);
    border-radius: 3px;

    &:hover {
      background: rgba(138, 43, 226, 0.5);
    }
  }

  &::-webkit-scrollbar-track {
    background: transparent;
  }
}

// 页面切换动画
.fade-transform-enter-active,
.fade-transform-leave-active {
  transition: all 0.3s ease;
}

.fade-transform-enter-from {
  opacity: 0;
  transform: translateX(-30px);
}

.fade-transform-leave-to {
  opacity: 0;
  transform: translateX(30px);
}
</style>
