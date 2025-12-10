<template>
  <div class="change-history">
    <el-card>
      <template #header>
        <div class="header">
          <span>人事变动历史 - {{ employeeName }}</span>
          <el-button @click="$router.back()">返回</el-button>
        </div>
      </template>
      
      <!-- 加载状态 -->
      <el-skeleton v-if="loading" animated :rows="5" class="skeleton-container" />
      
      <el-timeline v-else>
        <el-timeline-item 
          v-for="item in historyList" 
          :key="item.id"
          :timestamp="item.changeDate"
          :type="getTimelineType(item.changeCode)"
          placement="top"
        >
          <el-card shadow="hover">
            <h4>{{ getChangeName(item.changeCode) }}</h4>
            <p class="description">{{ item.description || '无变动描述' }}</p>
            <p class="time">记录时间：{{ item.createTime }}</p>
          </el-card>
        </el-timeline-item>
      </el-timeline>
      
      <el-empty v-if="historyList.length === 0 && !loading" description="暂无变动记录" />
      
      <!-- 分页 -->
      <el-pagination
        v-if="pagination.total > pagination.pageSize"
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :total="pagination.total"
        layout="total, prev, pager, next, jumper"
        class="pagination"
        @current-change="loadData"
        @size-change="handleSizeChange"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getPersonnelHistory } from '@/api/personnel'
import { getEmployeeById } from '@/api/employee'

const route = useRoute()
const loading = ref(false)
const historyList = ref([])
const employeeName = ref('')

const pagination = reactive({
  pageNum: 1,
  pageSize: 20,
  total: 0
})

// 变动类型映射
const changeNames = {
  '1': '职务变动',
  '2': '部门调动',
  '3': '薪资调整',
  '4': '离职',
  '5': '入职'
}

// 获取变动类型名称
const getChangeName = (code) => changeNames[code] || '其他'

// 获取时间线类型
const getTimelineType = (code) => {
  const types = {
    '1': 'primary',
    '2': 'success',
    '3': 'warning',
    '4': 'danger',
    '5': 'info'
  }
  return types[code] || ''
}

// 加载变动历史数据
const loadData = async () => {
  loading.value = true
  try {
    // 校验员工ID
    if (!route.params.id) {
      ElMessage.warning('员工ID不能为空')
      return
    }
    
    const res = await getPersonnelHistory(route.params.id, {
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize
    })
    
    if (res.code === 200) { // 假设接口返回code=200为成功
      historyList.value = res.data?.records || []
      pagination.total = res.data?.total || 0
    } else {
      ElMessage.error(res.msg || '获取变动历史失败')
    }
  } catch (error) {
    console.error('加载人事变动历史失败：', error)
    ElMessage.error('加载变动历史失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 加载员工信息
const loadEmployeeInfo = async () => {
  try {
    if (!route.params.id) return
    
    const res = await getEmployeeById(route.params.id)
    if (res.code === 200) {
      employeeName.value = res.data?.name || `未知员工(${route.params.id})`
    } else {
      employeeName.value = `未知员工(${route.params.id})`
    }
  } catch (error) {
    console.error('加载员工信息失败：', error)
    employeeName.value = `未知员工(${route.params.id})`
  }
}

// 处理每页条数变化
const handleSizeChange = (val) => {
  pagination.pageSize = val
  pagination.pageNum = 1 // 重置页码
  loadData()
}

// 页面挂载时加载数据
onMounted(() => {
  loadEmployeeInfo()
  loadData()
})
</script>

<style scoped>
.change-history {
  padding: 20px;
  min-height: calc(100vh - 120px);
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 16px;
  font-weight: 600;
}

/* 时间线样式 */
:deep(.el-timeline) {
  padding-left: 20px;
  margin-top: 20px;
}

:deep(.el-timeline-item__timestamp) {
  font-size: 14px;
  color: #666;
  font-weight: 500;
}

:deep(.el-timeline-item__content) {
  margin-top: 8px;
}

/* 卡片样式 */
:deep(.el-card) {
  margin-bottom: 16px;
  border-radius: 8px;
}

:deep(.el-card__body) {
  padding: 16px;
}

/* 描述文本 */
.description {
  color: #333;
  line-height: 1.6;
  margin: 8px 0;
}

/* 时间文本 */
.time {
  color: #999;
  font-size: 12px;
  margin-top: 10px;
}

/* 分页样式 */
.pagination {
  margin-top: 30px;
  text-align: right;
}

/* 骨架屏样式 */
.skeleton-container {
  padding: 20px;
}

/* 空状态样式 */
:deep(.el-empty) {
  padding: 40px 0;
  text-align: center;
}
</style>