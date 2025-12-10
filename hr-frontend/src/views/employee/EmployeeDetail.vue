<template>
  <div class="employee-detail">
    <el-card v-loading="loading">
      <template #header>
        <div class="header">
          <span>员工详情</span>
          <div>
            <el-button type="primary" @click="$router.push(`/employee/edit/${employee.id}`)">
              编辑
            </el-button>
            <el-button @click="$router.back()">返回</el-button>
          </div>
        </div>
      </template>
      
      <el-descriptions :column="2" border>
        <el-descriptions-item label="员工号">{{ employee.id }}</el-descriptions-item>
        <el-descriptions-item label="姓名">{{ employee.name }}</el-descriptions-item>
        <el-descriptions-item label="性别">{{ employee.sex === 'M' ? '男' : '女' }}</el-descriptions-item>
        <el-descriptions-item label="出生日期">{{ employee.birthday }}</el-descriptions-item>
        <el-descriptions-item label="部门">{{ employee.departmentName }}</el-descriptions-item>
        <el-descriptions-item label="职务">{{ employee.jobName }}</el-descriptions-item>
        <el-descriptions-item label="学历">{{ employee.eduName }}</el-descriptions-item>
        <el-descriptions-item label="专业">{{ employee.specialty }}</el-descriptions-item>
        <el-descriptions-item label="联系电话">{{ employee.tel }}</el-descriptions-item>
        <el-descriptions-item label="邮箱">{{ employee.email }}</el-descriptions-item>
        <el-descriptions-item label="地址" :span="2">{{ employee.address }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="employee.state === 'T' ? 'success' : 'danger'">
            {{ employee.state === 'T' ? '在职' : '离职' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ employee.createTime }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ employee.remark || '无' }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
    
    <!-- 人事变动历史 -->
    <el-card style="margin-top: 20px;">
      <template #header>
        <span>人事变动历史</span>
      </template>
      <el-timeline>
        <el-timeline-item 
          v-for="item in changeHistory" 
          :key="item.id"
          :timestamp="item.changeDate"
          placement="top"
        >
          <el-card>
            <h4>{{ item.changeName || '变动记录' }}</h4>
            <p>{{ item.description }}</p>
          </el-card>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-if="changeHistory.length === 0" description="暂无变动记录" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getEmployeeById } from '@/api/employee'
import { getPersonnelHistory } from '@/api/personnel'

const route = useRoute()
const loading = ref(false)
const employee = ref({})
const changeHistory = ref([])

const loadData = async () => {
  loading.value = true
  try {
    const res = await getEmployeeById(route.params.id)
    employee.value = res.data || {}
    
    const historyRes = await getPersonnelHistory(route.params.id, { pageNum: 1, pageSize: 20 })
    changeHistory.value = historyRes.data?.records || []
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>