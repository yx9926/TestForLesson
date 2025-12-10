<template>
  <div class="dashboard">
    <!-- 欢迎信息 -->
    <el-card class="welcome-card">
      <div class="welcome-content">
        <div class="welcome-text">
          <h2>欢迎回来，{{ userStore.userInfo?.name || '用户' }}！</h2>
          <p>{{ currentTime }}</p>
        </div>
        <el-avatar :size="60" :icon="UserFilled" />
      </div>
    </el-card>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stat-row">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #409EFF;">
              <el-icon :size="30"><User /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.employeeCount }}</p>
              <p class="stat-label">员工总数</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #67C23A;">
              <el-icon :size="30"><OfficeBuilding /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.departmentCount }}</p>
              <p class="stat-label">部门数量</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #E6A23C;">
              <el-icon :size="30"><Switch /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.changeCount }}</p>
              <p class="stat-label">本月变动</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="background: #F56C6C;">
              <el-icon :size="30"><Warning /></el-icon>
            </div>
            <div class="stat-info">
              <p class="stat-value">{{ stats.leaveCount }}</p>
              <p class="stat-label">本月离职</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 最新人事变动 -->
    <el-row :gutter="20">
      <el-col :span="16">
        <el-card class="change-card">
          <template #header>
            <div class="card-header">
              <span>最新人事变动</span>
              <el-button type="primary" link @click="$router.push('/personnel')">
                查看更多
              </el-button>
            </div>
          </template>
          <el-table :data="latestChanges" style="width: 100%">
            <el-table-column prop="personName" label="员工姓名" width="100" />
            <el-table-column prop="departmentName" label="部门" width="120" />
            <el-table-column prop="changeName" label="变动类型" width="100">
              <template #default="{ row }">
                <el-tag :type="getChangeTagType(row.changeCode)">
                  {{ row.changeName }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="description" label="变动说明" show-overflow-tooltip />
            <el-table-column prop="changeDate" label="变动日期" width="120" />
          </el-table>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card class="quick-card">
          <template #header>
            <span>快捷操作</span>
          </template>
          <div class="quick-actions">
            <el-button type="primary" @click="$router.push('/employee/add')">
              <el-icon><Plus /></el-icon> 新增员工
            </el-button>
            <el-button type="success" @click="$router.push('/department')">
              <el-icon><OfficeBuilding /></el-icon> 部门管理
            </el-button>
            <el-button type="warning" @click="$router.push('/personnel')">
              <el-icon><Switch /></el-icon> 人事变动
            </el-button>
            <el-button type="info" @click="$router.push('/employee')">
              <el-icon><Search /></el-icon> 员工查询
            </el-button>
          </div>
        </el-card>
        
        <el-card class="system-card" style="margin-top: 20px;">
          <template #header>
            <span>系统信息</span>
          </template>
          <div class="system-info">
            <p><span>系统名称：</span>{{ systemInfo.name }}</p>
            <p><span>版本号：</span>{{ systemInfo.version }}</p>
            <p><span>系统状态：</span>
              <el-tag :type="healthStatus === 'UP' ? 'success' : 'danger'">
                {{ healthStatus === 'UP' ? '运行正常' : '异常' }}
              </el-tag>
            </p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { UserFilled } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { getLatestChanges } from '@/api/personnel'
import { getDepartmentList } from '@/api/department'
import { getEmployeePage } from '@/api/employee'
import { getHealth, getSystemInfo } from '@/api/db'

const userStore = useUserStore()

const currentTime = ref('')
const stats = ref({
  employeeCount: 0,
  departmentCount: 0,
  changeCount: 0,
  leaveCount: 0
})
const latestChanges = ref([])
const systemInfo = ref({ name: '', version: '' })
const healthStatus = ref('UP')

let timer = null

const updateTime = () => {
  const now = new Date()
  currentTime.value = now.toLocaleString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    weekday: 'long',
    hour: '2-digit',
    minute: '2-digit'
  })
}

const getChangeTagType = (code) => {
  const types = {
    '1': 'primary',   // 职务变动
    '2': 'success',   // 部门调动
    '3': 'warning',   // 薪资调整
    '4': 'danger',    // 离职
    '5': 'info'       // 入职
  }
  return types[code] || 'info'
}

const loadData = async () => {
  try {
    // 获取员工统计
    const empRes = await getEmployeePage({ pageNum: 1, pageSize: 1 })
    stats.value.employeeCount = empRes.data.total || 0

    // 获取部门统计
    const deptRes = await getDepartmentList()
    stats.value.departmentCount = deptRes.data?.length || 0

    // 获取最新人事变动
    const changeRes = await getLatestChanges({ pageNum: 1, pageSize: 5 })
    latestChanges.value = changeRes.data?.records || []
    
    // 获取系统信息
    const infoRes = await getSystemInfo()
    systemInfo.value = infoRes || { name: '人事管理系统', version: '1.0.0' }
    
    // 获取健康状态
    const healthRes = await getHealth()
    healthStatus.value = healthRes?.status || 'UP'
  } catch (error) {
    console.error('加载数据失败:', error)
  }
}

onMounted(() => {
  updateTime()
  timer = setInterval(updateTime, 60000)
  loadData()
})

onUnmounted(() => {
  if (timer) clearInterval(timer)
})
</script>

<style scoped>
.dashboard {
  padding: 0;
}

.welcome-card {
  margin-bottom: 20px;
}

.welcome-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.welcome-text h2 {
  margin: 0 0 10px 0;
  color: #333;
}

.welcome-text p {
  margin: 0;
  color: #999;
}

.stat-row {
  margin-bottom: 20px;
}

.stat-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.stat-card:hover {
  transform: translateY(-5px);
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  margin-right: 15px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin: 0;
}

.stat-label {
  font-size: 14px;
  color: #999;
  margin: 5px 0 0 0;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.quick-actions {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.quick-actions .el-button {
  width: 100%;
  justify-content: flex-start;
}

.system-info p {
  margin: 10px 0;
  color: #666;
}

.system-info span {
  color: #999;
}
</style>