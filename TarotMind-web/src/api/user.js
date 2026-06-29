import request from '@/utils/request'

// 发送注册验证码
export function sendRegisterCode(email) {
  return request({
    url: '/user/send-code',
    method: 'post',
    data: { email }
  })
}

// 用户注册
export function register(data) {
  return request({
    url: '/user/register',
    method: 'post',
    data
  })
}

// 发送登录验证码
export function sendLoginCode(email) {
  return request({
    url: '/user/send-login-code',
    method: 'post',
    data: { email }
  })
}

// 用户登录
export function login(data) {
  return request({
    url: '/user/login',
    method: 'post',
    data
  })
}
