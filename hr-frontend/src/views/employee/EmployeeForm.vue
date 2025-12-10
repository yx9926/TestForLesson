<template>
  <div class="employee-form">
    <el-card>
      <template #header>
        <span>{{ isEdit ? '编辑员工' : '新增员工' }}</span>
      </template>
      
      <el-form 
        ref="formRef" 
        :model="form" 
        :rules="rules" 
        label-width="100px"
        style="max-width: 600px;"
      >
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        
        <el-form-item label="性别" prop="sex">
          <el-radio-group v-model="form.sex">
            <el-radio value="M">男</el-radio>
            <el-radio value="F">女</el-radio>
          </el-radio-group>
        </el-form-item>
        
        <el-form-item label="出生日期" prop="birthday">
          <el-date-picker 
            v-model="form.birthday" 
            type="date" 
            placeholder="选择日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>
        
        <el-form-item label="部门" prop="department">
          <el-select v-model="form.department" placeholder="请选择部门" style="width: 100%">
            <el-option 
              v-for="dept in departments" 
              :key="dept.id" 
              :label="dept.name" 
              :value="dept.id" 
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="职务" prop="job">
          <el-select v-model="form.job" placeholder="请选择职务" style="width: 100%">
            <el-option 
              v-for="item in jobList" 
              :key="item.code" 
              :label="item.description" 
              :value="item.code" 
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="学历" prop="eduLevel">
          <el-select v-model="form.eduLevel" placeholder="请选择学历" style="width: 100%">
            <el-option 
              v-for="item in eduList" 
              :key="item.code" 
              :label="item.description" 
              :value="item.code" 
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="专业">
          <el-input v-model="form.specialty" placeholder="请输入专业" />
        </el-form-item>
        
        <el-form-item label="联系电话" prop="tel">
          <el-input v-model="form.tel" placeholder="请输入联系电话" />
        </el-form-item>
        
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        
        <el-form-item label="地址">
          <el-input v-model="form.address" placeholder="请输入地址" />
        </el-form-item>
        
        <el-form-item label="状态" v-if="isEdit">
          <el-radio-group v-model="form.state">
            <el-radio value="T">在职</el-radio>
            <el-radio value="F">离职</el-radio>
          </el-radio-group>
        </el-form-item>
        
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="请输入备注" />
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">
            {{ isEdit ? '保存修改' : '立即创建' }}
          </el-button>
          <el-button @click="$router.back()">返回</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getEmployeeById, addEmployee, updateEmployee } from '@/api/employee'
import { getDepartmentList } from '@/api/department'
import { getCodeByType } from '@/api/code'

const route = useRoute()
const router = useRouter()

const isEdit = computed(() => !!route.params.id)
const formRef = ref(null)
const loading = ref(false)
const departments = ref([])
const jobList = ref([])
const eduList = ref([])

const form = reactive({
  id: '',
  name: '',
  sex: 'M',
  birthday: '',
  department: '',
  job: '',
  eduLevel: '',
  specialty: '',
  tel: '',
  email: '',
  address: '',
  state: 'T',
  remark: ''
})

const rules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  sex: [{ required: true, message: '请选择性别', trigger: 'change' }],
  department: [{ required: true, message: '请选择部门', trigger: 'change' }],
  job: [{ required: true, message: '请选择职务', trigger: 'change' }],
  tel: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }],
  email: [{ type: 'email', message: '请输入正确的邮箱', trigger: 'blur' }]
}

const loadDepartments = async () => {
  try {
    const res = await getDepartmentList()
    departments.value = res.data || []
  } catch (error) {
    console.error(error)
  }
}

const loadCodeList = async () => {
  try {
    const [jobRes, eduRes] = await Promise.all([
      getCodeByType('JOB'),
      getCodeByType('EDU_LEVEL')
    ])
    jobList.value = jobRes.data || []
    eduList.value = eduRes.data || []
  } catch (error) {
    console.error(error)
  }
}

const loadEmployee = async () => {
  if (!route.params.id) return
  
  try {
    const res = await getEmployeeById(route.params.id)
    Object.assign(form, res.data)
  } catch (error) {
    console.error(error)
    ElMessage.error('加载员工信息失败')
  }
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  loading.value = true
  try {
    if (isEdit.value) {
      await updateEmployee(form)
      ElMessage.success('修改成功')
    } else {
      await addEmployee(form)
      ElMessage.success('创建成功')
    }
    router.push('/employee')
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadDepartments()
  loadCodeList()
  loadEmployee()
})
</script>

<style scoped>
.employee-form {
  max-width: 800px;
}
</style>