<template>
  <div class="change-list">
    <el-card>
      <!-- 搜索区域 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="员工姓名">
          <el-input v-model="searchForm.personName" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="部门">
          <el-select v-model="searchForm.department" placeholder="请选择部门" clearable>
            <el-option 
              v-for="dept in departments" 
              :key="dept.id" 
              :label="dept.name" 
              :value="dept.id" 
            />
          </el-select>
        </el-form-item>
        <el-form-item label="变动类型">
          <el-select v-model="searchForm.changeCode" placeholder="请选择" clearable>
            <el-option label="职务变动" value="1" />
            <el-option label="部门调动" value="2" />
            <el-option label="薪资调整" value="3" />
            <el-option label="离职" value="4" />
            <el-option label="入职" value="5" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch" :icon="Search">搜索</el-button>
          <el-button @click="resetSearch" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 表格 -->
      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column prop="personId" label="员工号" width="120" />
        <el-table-column prop="personName" label="姓名" width="100" />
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
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button 
              type="primary" 
              link 
              @click="$router.push(`/personnel/history/${row.personId}`)"
            >
              查看历史
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        class="pagination"
        @size-change="loadData"
        @current-change="loadData"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Refresh } from '@element-plus/icons-vue'
import { getPersonnelPublicList } from '@/api/personnel'
import { getDepartmentList } from '@/api/department'

const loading = ref(false)
const tableData = ref([])
const departments = ref([])

const searchForm = reactive({
  personName: '',
  department: '',
  changeCode: ''
})

const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const getChangeTagType = (code) => {
  const types = {
    '1': 'primary',
    '2': 'success',
    '3': 'warning',
    '4': 'danger',
    '5': 'info'
  }
  return types[code] || 'info'
}

const loadDepartments = async () => {
  try {
    const res = await getDepartmentList()
    departments.value = res.data || []
  } catch (error) {
    console.error(error)
  }
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {
      ...searchForm,
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize
    }
    const res = await getPersonnelPublicList(params)
    tableData.value = res.data?.records || []
    pagination.total = res.data?.total || 0
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.pageNum = 1
  loadData()
}

const resetSearch = () => {
  searchForm.personName = ''
  searchForm.department = ''
  searchForm.changeCode = ''
  handleSearch()
}

onMounted(() => {
  loadDepartments()
  loadData()
})
</script>

<style scoped>
.search-form {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>