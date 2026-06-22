<template>
  <div>
    <el-card shadow="hover">
      <div slot="header"><span>报修管理</span></div>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="repairNo" label="报修编号" width="170"></el-table-column>
        <el-table-column prop="roomNo" label="教室" width="70"></el-table-column>
        <el-table-column prop="equipmentName" label="设备" width="120"></el-table-column>
        <el-table-column prop="faultDescription" label="故障描述" min-width="200" show-overflow-tooltip></el-table-column>
        <el-table-column prop="reporterName" label="报修人" width="100"></el-table-column>
        <el-table-column prop="reportTime" label="报修时间" width="155"></el-table-column>
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status==='已处理'?'success':s.row.status==='处理中'?'warning':'danger'" size="small">{{ s.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="handlerName" label="处理人" width="90"></el-table-column>
        <el-table-column prop="repairDesc" label="维修描述" min-width="150" show-overflow-tooltip></el-table-column>
        <el-table-column label="操作" width="140">
          <template slot-scope="s">
            <el-button type="warning" size="mini" v-if="s.row.status==='待处理'" @click="handleRepair(s.row.id, '处理中')">接单</el-button>
            <el-button type="success" size="mini" v-if="s.row.status==='处理中'" @click="showCompleteDialog(s.row.id)">完成</el-button>
            <span v-else-if="s.row.status==='已处理'" style="color:#999">已完成</span>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-if="!loading && tableData.length === 0" description="暂无报修记录"></el-empty>
    </el-card>

    <el-dialog title="维修完成" :visible.sync="completeDialogVisible" width="400px">
      <el-input type="textarea" v-model="repairDesc" placeholder="请填写维修描述" :rows="3"></el-input>
      <div slot="footer">
        <el-button @click="completeDialogVisible = false">取消</el-button>
        <el-button type="success" @click="confirmComplete">确认完成</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from '../../utils/request'
export default {
  name: 'RepairList',
  data() {
    return {
      tableData: [], loading: false,
      completeDialogVisible: false, repairDesc: '', completeId: null
    }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await request.get('/repair/all')
        this.tableData = res.data
      } catch (e) {} finally { this.loading = false }
    },
    async handleRepair(id, status) {
      try {
        await this.$confirm('确认接单处理？', '提示')
        await request.put('/repair/handle', null, { params: { id, status } })
        this.$message.success('已接单'); this.loadData()
      } catch (e) {}
    },
    showCompleteDialog(id) {
      this.completeId = id; this.repairDesc = ''; this.completeDialogVisible = true
    },
    async confirmComplete() {
      try {
        await request.put('/repair/handle', null, { params: { id: this.completeId, status: '已处理', repairDesc: this.repairDesc } })
        this.$message.success('维修完成'); this.completeDialogVisible = false; this.loadData()
      } catch (e) {}
    }
  }
}
</script>
