import request from '@/utils/request'

// 测试数据库连接
export function testConnection() {
  return request({
    url: '/db/test',
    method: 'get'
  })
}

// 获取所有表
export function getTables() {
  return request({
    url: '/db/tables',
    method: 'get'
  })
}

// 获取健康状态
export function getHealth() {
  return request({
    url: '/health',
    method: 'get'
  })
}

// 获取系统信息
export function getSystemInfo() {
  return request({
    url: '/info',
    method: 'get'
  })
}