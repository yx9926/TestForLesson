import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/Login.vue'),
    meta: { title: '登录', requiresAuth: false }
  },
  {
    path: '/',
    component: () => import('@/components/Layout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/Dashboard.vue'),
        meta: { title: '首页' }
      },
      {
        path: 'employee',
        name: 'EmployeeList',
        component: () => import('@/views/employee/EmployeeList.vue'),
        meta: { title: '员工管理' }
      },
      {
        path: 'employee/add',
        name: 'EmployeeAdd',
        component: () => import('@/views/employee/EmployeeForm.vue'),
        meta: { title: '新增员工' }
      },
      {
        path: 'employee/edit/:id',
        name: 'EmployeeEdit',
        component: () => import('@/views/employee/EmployeeForm.vue'),
        meta: { title: '编辑员工' }
      },
      {
        path: 'employee/detail/:id',
        name: 'EmployeeDetail',
        component: () => import('@/views/employee/EmployeeDetail.vue'),
        meta: { title: '员工详情' }
      },
      {
        path: 'department',
        name: 'DepartmentList',
        component: () => import('@/views/department/DepartmentList.vue'),
        meta: { title: '部门管理' }
      },
      {
        path: 'personnel',
        name: 'ChangeList',
        component: () => import('@/views/personnel/ChangeList.vue'),
        meta: { title: '人事变动' }
      },
      {
        path: 'personnel/history/:id',
        name: 'ChangeHistory',
        component: () => import('@/views/personnel/ChangeHistory.vue'),
        meta: { title: '变动历史' }
      },
      {
        path: 'system/code',
        name: 'CodeDict',
        component: () => import('@/views/system/CodeDict.vue'),
        meta: { title: '代码字典' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 人事管理系统` : '人事管理系统'
  
  const userStore = useUserStore()
  
  if (to.meta.requiresAuth === false) {
    next()
  } else if (!userStore.token) {
    next('/login')
  } else {
    next()
  }
})

export default router