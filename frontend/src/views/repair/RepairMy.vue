<template>
  <div>
    <el-card shadow="hover">
      <div slot="header">
        <span>我的报修</span>
        <el-button type="danger" size="small" style="float:right" @click="openRepairDialog">提交报修</el-button>
      </div>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="repairNo" label="报修编号" width="180"></el-table-column>
        <el-table-column prop="roomNo" label="教室" width="80"></el-table-column>
        <el-table-column prop="equipmentName" label="设备" width="120"></el-table-column>
        <el-table-column prop="faultDescription" label="故障描述" min-width="200" show-overflow-tooltip></el-table-column>
        <el-table-column prop="reportTime" label="报修时间" width="160"></el-table-column>
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status==='已处理'?'success':s.row.status==='处理中'?'warning':'danger'" size="small">{{ s.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="handlerName" label="处理人" width="90"></el-table-column>
        <el-table-column prop="repairDesc" label="维修描述" min-width="150" show-overflow-tooltip></el-table-column>
      </el-table>
      <el-empty v-if="!loading && tableData.length === 0" description="暂无报修记录"></el-empty>
    </el-card>

    <el-dialog title="提交报修" :visible.sync="repairDialogVisible" width="500px">
      <el-form :model="repairForm" :rules="repairRules" ref="repairForm" label-width="100px">
        <el-form-item label="教室" prop="classroomId">
          <el-select v-model="repairForm.classroomId" placeholder="请选择" filterable style="width:100%" @change="onClassroomChange">
            <el-option v-for="r in roomList" :key="r.id" :label="r.roomNo + '(' + r.campus + ')'" :value="r.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="设备">
          <el-select v-model="repairForm.equipmentId" placeholder="请选择(可选)" filterable clearable style="width:100%">
            <el-option v-for="e in equipmentList" :key="e.id" :label="e.equipmentName + '(' + e.equipmentNo + ')'" :value="e.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="repairForm.reporterPhone"></el-input>
        </el-form-item>
        <el-form-item label="故障描述" prop="faultDescription">
          <el-input type="textarea" v-model="repairForm.faultDescription" :rows="3" placeholder="请详细描述故障现象"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="repairDialogVisible = false">取消</el-button>
        <el-button type="danger" @click="submitRepair" :loading="submitting">提交报修</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from '../../utils/request'
export default {
  name: 'RepairMy',
  data() {
    return {
      tableData: [], loading: false,
      repairDialogVisible: false, submitting: false,
      roomList: [], equipmentList: [],
      repairForm: { classroomId: null, equipmentId: null, faultDescription: '', reporterPhone: '' },
      repairRules: {
        classroomId: [{ required: true, message: '请选择教室', trigger: 'change' }],
        faultDescription: [{ required: true, message: '请描述故障现象', trigger: 'blur' }]
      }
    }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const [repRes, roomRes] = await Promise.all([
          request.get('/repair/my'),
          request.get('/classroom/list')
        ])
        this.tableData = repRes.data; this.roomList = roomRes.data
      } catch (e) {} finally { this.loading = false }
    },
    openRepairDialog() {
      this.repairForm = { classroomId: null, equipmentId: null, faultDescription: '', reporterPhone: '' }
      this.equipmentList = []
      this.repairDialogVisible = true
      this.$nextTick(() => this.$refs.repairForm && this.$refs.repairForm.clearValidate())
    },
    async onClassroomChange(roomId) {
      if (roomId) {
        try {
          const res = await request.get('/equipment/classroom/' + roomId)
          this.equipmentList = res.data
        } catch (e) { this.equipmentList = [] }
      } else {
        this.equipmentList = []
      }
      this.repairForm.equipmentId = null
    },
    async submitRepair() {
      const valid = await this.$refs.repairForm.validate().catch(() => false)
      if (!valid) return
      this.submitting = true
      try {
        await request.post('/repair', this.repairForm)
        this.$message.success('报修提交成功')
        this.repairDialogVisible = false; this.loadData()
      } catch (e) {} finally { this.submitting = false }
    }
  }
}
</script>
