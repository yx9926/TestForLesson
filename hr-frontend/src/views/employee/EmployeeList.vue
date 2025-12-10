<template>
  <div class="employee-list">
    <el-card>
      <!-- 搜索区域 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="姓名">
          <el-input v-model="searchForm.name" placeholder="请输入姓名" clearable />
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
        <el-form-item label="状态">
          <el-select v-model="searchForm.state" placeholder="请选择状态" clearable>
            <el-option label="在职" value="T" />
            <el-option label="离职" value="F" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch" :icon="Search">搜索</el-button>
          <el-button @click="resetSearch" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 操作按钮 -->
      <div class="toolbar">
        <el-button type="primary" @click="$router.push('/employee/add')" :icon="Plus">
          新增员工
        </el-button>
      </div>

      <!-- 表格 -->
      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column prop="id" label="员工号" width="120" />
        <el-table-column prop="name" label="姓名" width="100" />
        <el-table-column prop="sex" label="性别" width="60">
          <template #default="{ row }">
            {{ row.sex === 'M' ? '男' : '女' }}
          </template>
        </el-table-column>
        <el-table-column prop="departmentName" label="部门" width="120" />
        <el-table-column prop="jobName" label="职务" width="100" />
        <el-table-column prop="eduName" label="学历" width="80" />
        <el-table-column prop="tel" label="电话" width="130" />
        <el-table-column prop="state" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.state === 'T' ? 'success' : 'danger'">
              {{ row.state === 'T' ? '在职' : '离职' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="280" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="viewDetail(row.id)">查看</el-button>
            <el-button type="primary" link @click="editEmployee(row.id)">编辑</el-button>
            <el-button type="warning" link @click="addChange(row)">人事变动</el-button>
            <el-button 
              type="danger" 
              link 
              @click="handleDelete(row)" 
              v-if="row.state === 'T'"
            >
              离职
            </el-button>
            <el-button 
              type="info" 
              link 
              @click="handleResetPassword(row)"
              v-if="userStore.isAdmin"
            >
              重置密码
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

    <!-- 人事变动对话框 -->
    <el-dialog v-model="changeDialogVisible" title="添加人事变动" width="500px">
      <el-form :model="changeForm" :rules="changeRules" ref="changeFormRef" label-width="100px">
        <el-form-item label="员工">
          <el-input :value="currentEmployee?.name" disabled />
        </el-form-item>
        <el-form-item label="变动类型" prop="changeCode">
          <el-select v-model="changeForm.changeCode" placeholder="请选择变动类型" style="width: 100%">
            <el-option label="职务变动" value="1" />
            <el-option label="部门调动" value="2" />
            <el-option label="薪资调整" value="3" />
            <el-option label="离职" value="4" />
            <el-option label="入职" value="5" />
          </el-select>
        </el-form-item>
        <el-form-item label="变动说明" prop="description">
          <el-input 
            v-model="changeForm.description" 
            type="textarea" 
            :rows="4" 
            placeholder="请输入变动说明"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="changeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitChange" :loading="changeLoading">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus } from '@element-plus/icons-vue'
import { getEmployeePage, deleteEmployee, resetPassword } from '@/api/employee'
import { getDepartmentList } from '@/api/department'
import { addPersonnelChange } from '@/api/personnel'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()

const loading = ref(false)
const tableData = ref([])
const departments = ref([])

const searchForm = reactive({
  name: '',
  department: '',
  state: ''
})

const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

// 人事变动
const changeDialogVisible = ref(false)
const changeLoading = ref(false)
const changeFormRef = ref(null)
const currentEmployee = ref(null)
const changeForm = reactive({
  changeCode: '',
  description: ''
})

const changeRules = {
  changeCode: [{ required: true, message: '请选择变动类型', trigger: 'change' }],
  description: [{ required: true, message: '请输入变动说明', trigger: 'blur' }]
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
    const res = await getEmployeePage(params)
    tableData.value = res.data.records || []
    pagination.total = res.data.total || 0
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
  searchForm.name = ''
  searchForm.department = ''
  searchForm.state = ''
  handleSearch()
}

const viewDetail = (id) => {
  router.push(`/employee/detail/${id}`)
}

const editEmployee = (id) => {
  router.push(`/employee/edit/${id}`)
}

const addChange = (row) => {
  currentEmployee.value = row
  changeForm.changeCode = ''
  changeForm.description = ''
  changeDialogVisible.value = true
}

const submitChange = async () => {
  const valid = await changeFormRef.value.validate().catch(() => false)
  if (!valid) return

  changeLoading.value = true
  try {
    await addPersonnelChange({
      personId: currentEmployee.value.id,
      changeCode: changeForm.changeCode,
      description: changeForm.description
    })
    ElMessage.success('人事变动记录成功')
    changeDialogVisible.value = false
  } catch (error) {
    console.error(error)
  } finally {
    changeLoading.value = false
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm(`确定要将员工 ${row.name} 设为离职状态吗？`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await deleteEmployee(row.id)
      ElMessage.success('操作成功')
      loadData()
    } catch (error) {
      console.error(error)
    }
  }).catch(() => {})
}

const handleResetPassword = (row) => {
  ElMessageBox.confirm(`确定要重置员工 ${row.name} 的密码吗？`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await resetPassword(row.id)
      ElMessage.success('密码重置成功')
    } catch (error) {
      console.error(error)
    }
  }).catch(() => {})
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

.toolbar {
  margin-bottom: 15px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>