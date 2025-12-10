import request from '@/utils/request'

// 获取所有部门
export function getDepartmentList() {
  return request({
    url: '/department',
    method: 'get'
  })
}

// 添加部门
export function addDepartment(data) {
  return request({
    url: '/department',
    method: 'post',
    data
  })
}

// 修改部门
export function updateDepartment(data) {
  return request({
    url: '/department',
    method: 'put',
    data
  })
}

// 删除部门
export function deleteDepartment(id) {
  return request({
    url: `/department/${id}`,
    method: 'delete'
  })
}