import request from '@/utils/request'

// 获取指定类型的代码列表
export function getCodeByType(type) {
  return request({
    url: `/code/${type}`,
    method: 'get',
    params: { type }
  })
}

// 添加代码
export function addCode(data) {
  return request({
    url: '/code',
    method: 'post',
    data
  })
}

// 修改代码
export function updateCode(data) {
  return request({
    url: '/code',
    method: 'put',
    data
  })
}

// 删除代码
export function deleteCode(id) {
  return request({
    url: `/code/${id}`,
    method: 'delete'
  })
}