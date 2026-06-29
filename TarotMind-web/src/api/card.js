import request from '@/utils/request'

// 获取塔罗牌分页列表
export function getCardList(params) {
  return request({
    url: '/card/list',
    method: 'get',
    params
  })
}

// 根据ID获取塔罗牌详情
export function getCardById(id) {
  return request({
    url: `/card/${id}`,
    method: 'get'
  })
}

// 添加塔罗牌
export function addCard(data) {
  return request({
    url: '/card',
    method: 'post',
    data
  })
}

// 修改塔罗牌
export function updateCard(data) {
  return request({
    url: '/card',
    method: 'put',
    data
  })
}

// 删除塔罗牌
export function deleteCard(id) {
  return request({
    url: `/card/${id}`,
    method: 'delete'
  })
}

// 获取所有塔罗牌（不分页，用于下拉选择）
export function getAllCards() {
  return request({
    url: '/card/all',
    method: 'get'
  })
}
