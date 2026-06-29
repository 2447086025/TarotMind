import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

NProgress.configure({ showSpinner: false })

const Layout = () => import('@/layout/index.vue')

const constantRoutes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/Home.vue'),
    meta: { title: 'TarotMind - 探索命运的奥秘', requiresAuth: false }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录 - TarotMind', requiresAuth: false }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue'),
    meta: { title: '注册 - TarotMind', requiresAuth: false }
  },
  {
    path: '/403',
    name: 'Forbidden',
    component: () => import('@/views/error/403.vue'),
    meta: { title: '403 - 无权限访问', requiresAuth: false }
  },
  {
    path: '/404',
    name: 'NotFound',
    component: () => import('@/views/error/404.vue'),
    meta: { title: '404 - 页面未找到', requiresAuth: false }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes: constantRoutes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0 }
    }
  }
})

const userMenuRoutes = [
  {
    path: '/dashboard',
    component: Layout,
    redirect: '/dashboard/draw',
    children: [
      {
        path: 'draw',
        name: 'DrawView',
        component: () => import('@/views/user/DrawView.vue'),
        meta: { title: '抽牌', icon: 'MagicStick', role: ['USER', 'ADMIN'] }
      },
      {
        path: 'analyze',
        name: 'AnalyzeView',
        component: () => import('@/views/user/AnalyzeView.vue'),
        meta: { title: 'AI分析', icon: 'Cpu', role: ['USER', 'ADMIN'] }
      },
      {
        path: 'history',
        name: 'HistoryView',
        component: () => import('@/views/user/HistoryView.vue'),
        meta: { title: '历史记录', icon: 'Clock', role: ['USER', 'ADMIN'] }
      },
      {
        path: 'profile',
        name: 'ProfileView',
        component: () => import('@/views/user/ProfileView.vue'),
        meta: { title: '账号设置', icon: 'UserFilled', role: ['USER', 'ADMIN'] }
      }
    ]
  },
  {
    path: '/admin',
    component: Layout,
    redirect: '/admin/cards',
    meta: { role: ['ADMIN'] },
    children: [
      {
        path: 'cards',
        name: 'CardManageView',
        component: () => import('@/views/admin/CardManageView.vue'),
        meta: { title: '塔罗牌管理', icon: 'Postcard', role: ['ADMIN'] }
      },
      {
        path: 'spreads',
        name: 'SpreadManageView',
        component: () => import('@/views/admin/SpreadManageView.vue'),
        meta: { title: '牌阵管理', icon: 'Grid', role: ['ADMIN'] }
      },
      {
        path: 'users',
        name: 'UserManageView',
        component: () => import('@/views/admin/UserManageView.vue'),
        meta: { title: '用户管理', icon: 'Avatar', role: ['ADMIN'] }
      }
    ]
  }
]

let hasAddedDynamicRoutes = false

function filterAsyncRoutes(routes, role) {
  const res = []
  routes.forEach(route => {
    const tmp = { ...route }
    if (!tmp.meta?.role || tmp.meta.role.includes(role)) {
      if (tmp.children) {
        tmp.children = filterAsyncRoutes(tmp.children, role)
      }
      res.push(tmp)
    }
  })
  return res
}

function addDynamicRoutes(role) {
  if (hasAddedDynamicRoutes) {
    return
  }

  console.log('🎯 [Router] 添加动态路由, 角色:', role)

  const accessedRoutes = filterAsyncRoutes(userMenuRoutes, role)
  console.log('🎯 [Router] 过滤后路由数量:', accessedRoutes.length)

  accessedRoutes.forEach(route => {
    router.addRoute(route)
  })

  router.addRoute({
    path: '/:pathMatch(.*)*',
    redirect: '/404'
  })

  hasAddedDynamicRoutes = true
}

router.beforeEach(async (to, from, next) => {
  NProgress.start()

  document.title = to.meta.title || 'TarotMind AI Decision System'

  const userStore = useUserStore()

  if (to.meta.requiresAuth === false) {
    if ((to.name === 'Login' || to.name === 'Register') && userStore.isLoggedIn) {
      next({ path: '/dashboard/draw' })
      NProgress.done()
    } else {
      next()
      NProgress.done()
    }
    return
  }

  if (userStore.isLoggedIn) {
    userStore.restoreState()

    let currentRole = userStore.role
    if (!currentRole || currentRole.trim() === '') {
      currentRole = 'USER'
    }

    if (!hasAddedDynamicRoutes) {
      addDynamicRoutes(currentRole)
      next({ ...to, replace: true })
      NProgress.done()
    } else {
      if (to.matched.length === 0) {
        if (to.path !== '/404' && to.path !== '/403') {
          addDynamicRoutes(currentRole)
          next({ ...to, replace: true })
          NProgress.done()
        } else {
          next()
          NProgress.done()
        }
      } else if (to.meta.role && !to.meta.role.includes(currentRole)) {
        next('/403')
        NProgress.done()
      } else {
        next()
        NProgress.done()
      }
    }
  } else {
    next(`/login?redirect=${to.path}`)
    NProgress.done()
  }
})

router.afterEach(() => {
  NProgress.done()
})

export function resetRouter() {
  const newRouter = createRouter({
    history: createWebHistory(),
    routes: constantRoutes
  })
  router.matcher = newRouter.matcher
  hasAddedDynamicRoutes = false
}

export default router
