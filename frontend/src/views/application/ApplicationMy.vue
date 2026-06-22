<template>
  <div>
    <el-card shadow="hover">
      <div slot="header">
        <span>我的申请</span>
        <el-button type="primary" size="small" style="float:right" @click="openApplyDialog">提交申请</el-button>
      </div>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="appNo" label="申请编号" width="180"></el-table-column>
        <el-table-column prop="applyType" label="类型" width="80"></el-table-column>
        <el-table-column prop="roomNo" label="教室" width="80"></el-table-column>
        <el-table-column label="使用时间" width="160">
          <template slot-scope="s">第{{ s.row.week }}周 {{ dayNames[s.row.dayOfWeek] }} {{ s.row.timeSlot }}节</template>
        </el-table-column>
        <el-table-column prop="purpose" label="用途" width="120" show-overflow-tooltip></el-table-column>
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status==='已批准'?'success':s.row.status==='已拒绝'?'danger':'warning'" size="small">{{ s.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="auditComment" label="审核意见" min-width="150" show-overflow-tooltip></el-table-column>
        <el-table-column prop="createTime" label="申请时间" width="165"></el-table-column>
      </el-table>
      <el-empty v-if="!loading && tableData.length === 0" description="暂无申请记录"></el-empty>
    </el-card>

    <el-dialog title="提交申请" :visible.sync="applyDialogVisible" width="500px">
      <el-form :model="applyForm" :rules="applyRules" ref="applyForm" label-width="100px">
        <el-form-item label="申请类型">
          <el-radio-group v-model="applyForm.applyType">
            <el-radio label="临时使用">临时使用</el-radio>
            <el-radio label="调换课">调换课</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="教室" prop="classroomId">
          <el-select v-model="applyForm.classroomId" placeholder="请选择" filterable style="width:100%">
            <el-option v-for="r in roomList" :key="r.id" :label="r.roomNo + '(' + r.campus + ')'" :value="r.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="周次" prop="week">
          <el-input-number :min="1" :max="30" v-model="applyForm.week"></el-input-number>
        </el-form-item>
        <el-form-item label="星期" prop="dayOfWeek">
          <el-select v-model="applyForm.dayOfWeek">
            <el-option v-for="(d,i) in dayNames" :key="i" :label="d" :value="i" v-if="i>0"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="节次" prop="timeSlot">
          <el-select v-model="applyForm.timeSlot">
            <el-option label="1-2节" value="1-2"></el-option>
            <el-option label="3-4节" value="3-4"></el-option>
            <el-option label="5-6节" value="5-6"></el-option>
            <el-option label="7-8节" value="7-8"></el-option>
            <el-option label="9-10节" value="9-10"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="使用用途" prop="purpose">
          <el-input v-model="applyForm.purpose"></el-input>
        </el-form-item>
        <el-form-item label="备注">
          <el-input type="textarea" v-model="applyForm.usageDesc" :rows="2"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="applyDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitApplication" :loading="submitting">提交</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from '../../utils/request'
export default {
  name: 'ApplicationMy',
  data() {
    return {
      tableData: [], loading: false,
      applyDialogVisible: false, submitting: false, roomList: [],
      dayNames: ['', '周一', '周二', '周三', '周四', '周五', '周六', '周日'],
      applyForm: {
        applyType: '临时使用', classroomId: null, week: 1, dayOfWeek: 1,
        timeSlot: '1-2', purpose: '', usageDesc: ''
      },
      applyRules: {
        classroomId: [{ required: true, message: '请选择教室', trigger: 'change' }],
        week: [{ required: true, message: '请填写周次', trigger: 'blur' }],
        dayOfWeek: [{ required: true, message: '请选择星期', trigger: 'change' }],
        timeSlot: [{ required: true, message: '请选择节次', trigger: 'change' }],
        purpose: [{ required: true, message: '请填写用途', trigger: 'blur' }]
      }
    }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const [appRes, roomRes] = await Promise.all([
          request.get('/application/my'),
          request.get('/classroom/list')
        ])
        this.tableData = appRes.data; this.roomList = roomRes.data
      } catch (e) {} finally { this.loading = false }
    },
    openApplyDialog() {
      this.applyForm = { applyType: '临时使用', classroomId: null, week: 1, dayOfWeek: 1, timeSlot: '1-2', purpose: '', usageDesc: '' }
      this.applyDialogVisible = true
      this.$nextTick(() => this.$refs.applyForm && this.$refs.applyForm.clearValidate())
    },
    async submitApplication() {
      const valid = await this.$refs.applyForm.validate().catch(() => false)
      if (!valid) return
      this.submitting = true
      try {
        await request.post('/application', this.applyForm)
        this.$message.success('申请提交成功，请等待管理员审核')
        this.applyDialogVisible = false; this.loadData()
      } catch (e) {} finally { this.submitting = false }
    }
  }
}
</script>
