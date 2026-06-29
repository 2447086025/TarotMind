import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import router from '@/router'
import request from '@/utils/request'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || '{}'))
  const role = ref(localStorage.getItem('role') || '')

  const isLoggedIn = computed(() => !!token.value)
  const isAdmin = computed(() => role.value === 'ADMIN')
  const isUser = computed(() => role.value === 'USER')

  const username = computed(() => userInfo.value?.username || '')
  const userId = computed(() => userInfo.value?.userId || '')
  const nickname = computed(() => userInfo.value?.nickname || userInfo.value?.username || '用户')

  function setToken(newToken) {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  function setUserInfo(info) {
    userInfo.value = info
    role.value = info.role || ''
    localStorage.setItem('userInfo', JSON.stringify(info))
    if (info.role) {
      localStorage.setItem('role', info.role)
    }
  }

  async function login(loginData) {
    try {
      const res = await request.post('/user/login', loginData)

      if (res.code === 200) {
        setToken(res.data.token)

        const userInfo = res.data.userInfo || {}

        let userRole = userInfo.role || 'USER'
        userRole = userRole.toUpperCase()

        console.log('📥 [Auth] 登录成功, 角色:', userRole)

        userInfo.role = userRole
        setUserInfo(userInfo)

        return res
      } else {
        throw new Error(res.message || '登录失败')
      }
    } catch (error) {
      console.error('❌ [Auth] 登录失败:', error)
      throw error
    }
  }

  async function register(registerData) {
    try {
      const res = await request.post('/user/register', registerData)

      if (res.code === 200) {
        return res
      } else {
        throw new Error(res.message || '注册失败')
      }
    } catch (error) {
      throw error
    }
  }

  function logout() {
    token.value = ''
    userInfo.value = {}
    role.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    localStorage.removeItem('role')

    router.push('/login')
  }

  function restoreState() {
    const savedToken = localStorage.getItem('token')
    const savedUserInfo = localStorage.getItem('userInfo')
    let savedRole = localStorage.getItem('role') || ''

    if (savedRole) {
      savedRole = savedRole.toUpperCase()
    }

    if (savedToken && savedUserInfo) {
      token.value = savedToken
      userInfo.value = JSON.parse(savedUserInfo)
      role.value = savedRole

      if (savedRole && userInfo.value) {
        userInfo.value.role = savedRole
      }
    }
  }

  return {
    token,
    userInfo,
    role,
    isLoggedIn,
    isAdmin,
    isUser,
    username,
    userId,
    nickname,
    setToken,
    setUserInfo,
    login,
    register,
    logout,
    restoreState
  }
})
