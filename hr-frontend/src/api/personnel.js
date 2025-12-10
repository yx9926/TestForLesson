import request from '@/utils/request'

// 记录人事变动
export function addPersonnelChange(data) {
  return request({
    url: '/personnel/change',
    method: 'post',
    data
  })
}

// 获取人事变动公示列表
export function getPersonnelPublicList(params) {
  return request({
    url: '/personnel/public/list',
    method: 'get',
    params
  })
}

// 获取员工人事变动历史
export function getPersonnelHistory(personId, params) {
  return request({
    url: `/personnel/history/${personId}`,
    method: 'get',
    params
  })
}

// 获取最新人事变动
export function getLatestChanges(params) {
  return request({
    url: '/personnel/public/latest',
    method: 'get',
    params
  })
}

// 获取变动详情
export function getPersonnelById(id) {
  return request({
    url: `/personnel/${id}`,
    method: 'get'
  })
}