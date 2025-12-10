import request from '@/utils/request'

// 分页查询员工列表
export function getEmployeePage(params) {
  return request({
    url: '/employee/page',
    method: 'get',
    params
  })
}

// 获取员工详情
export function getEmployeeById(id) {
  return request({
    url: `/employee/${id}`,
    method: 'get'
  })
}

// 添加员工
export function addEmployee(data) {
  return request({
    url: '/employee',
    method: 'post',
    data
  })
}

// 修改员工
export function updateEmployee(data) {
  return request({
    url: '/employee',
    method: 'put',
    data
  })
}

// 删除员工（离职）
export function deleteEmployee(id) {
  return request({
    url: `/employee/${id}`,
    method: 'delete'
  })
}

// 修改密码
export function changePassword(oldPassword, newPassword) {
  return request({
    url: '/employee/change-password',
    method: 'post',
    params: { oldPassword, newPassword }
  })
}

// 重置密码
export function resetPassword(id) {
  return request({
    url: `/employee/reset-password/${id}`,
    method: 'post'
  })
}