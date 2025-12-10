<template>
  <div class="code-dict">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>代码字典管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>新增代码
          </el-button>
        </div>
      </template>

      <!-- 类型选择 -->
      <el-tabs v-model="currentType" @tab-change="loadData">
        <el-tab-pane label="学历" name="EDU_LEVEL" />
        <el-tab-pane label="职务" name="JOB" />
        <el-tab-pane label="变动类型" name="CHANGE_TYPE" />
      </el-tabs>

      <!-- 表格 -->
      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column prop="code" label="代码" width="100" />
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="sortOrder" label="排序" width="100" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">
              <el-icon><Edit /></el-icon>编辑
            </el-button>
            <el-button type="danger" link @click="handleDelete(row)">
              <el-icon><Delete /></el-icon>删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog 
      v-model="dialogVisible" 
      :title="isEdit ? '编辑代码' : '新增代码'" 
      width="400px"
    >
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="类型">
          <el-input :value="currentType" disabled />
        </el-form-item>
        <el-form-item label="代码" prop="code">
          <el-input v-model="form.code" placeholder="请输入代码" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" placeholder="请输入描述" />
        </el-form-item>
        <el-form-item label="排序" prop="sortOrder">
          <el-input-number v-model="form.sortOrder" :min="1" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCodeByType, addCode, updateCode, deleteCode } from '@/api/code'

const loading = ref(false)
const submitLoading = ref(false)
const tableData = ref([])
const currentType = ref('EDU_LEVEL')
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const form = reactive({
  id: null,
  type: '',
  code: '',
  description: '',
  sortOrder: 1
})

const rules = {
  code: [{ required: true, message: '请输入代码', trigger: 'blur' }],
  description: [{ required: true, message: '请输入描述', trigger: 'blur' }]
}

// 加载代码列表
const loadData = async () => {
  loading.value = true
  try {
    const res = await getCodeByType(currentType.value)
    if (res.code === 200) {
      tableData.value = res.data
    }
  } catch (error) {
    console.error('加载代码列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 新增
const handleAdd = () => {
  isEdit.value = false
  form.id = null
  form.type = currentType.value
  form.code = ''
  form.description = ''
  form.sortOrder = tableData.value.length + 1
  dialogVisible.value = true
}

// 编辑
const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(form, row)
  form.type = currentType.value
  dialogVisible.value = true
}

// 删除
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定要删除代码 ${row.description} 吗？`, '提示', {
    type: 'warning'
  }).then(async () => {
    try {
      await deleteCode(row.id)
      ElMessage.success('删除成功')
      loadData()
    } catch (error) {
      console.error('删除失败:', error)
    }
  }).catch(() => {})
}

// 提交
const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  submitLoading.value = true
  try {
    if (isEdit.value) {
      await updateCode(form)
      ElMessage.success('修改成功')
    } else {
      await addCode(form)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (error) {
    console.error('保存失败:', error)
  } finally {
    submitLoading.value = false
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>