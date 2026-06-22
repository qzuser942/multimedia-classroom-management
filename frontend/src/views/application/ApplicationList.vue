<template>
  <div>
    <el-card shadow="hover">
      <div slot="header"><span>申请审批管理</span></div>
      <el-tabs v-model="activeTab" @tab-click="loadData">
        <el-tab-pane label="待审核" name="pending">
          <el-table :data="pendingData" border stripe v-loading="loading" style="width:100%">
            <el-table-column prop="appNo" label="申请编号" width="170"></el-table-column>
            <el-table-column prop="applicantName" label="申请人" width="120"></el-table-column>
            <el-table-column prop="applyType" label="类型" width="80" align="center">
              <template slot-scope="s"><el-tag size="small">{{ s.row.applyType }}</el-tag></template>
            </el-table-column>
            <el-table-column prop="roomNo" label="教室" width="80"></el-table-column>
            <el-table-column label="使用时间" width="150">
              <template slot-scope="s">第{{ s.row.week }}周 {{ dayNames[s.row.dayOfWeek] }} {{ s.row.timeSlot }}节</template>
            </el-table-column>
            <el-table-column prop="purpose" label="用途" width="120" show-overflow-tooltip></el-table-column>
            <el-table-column prop="usageDesc" label="备注" min-width="150" show-overflow-tooltip></el-table-column>
            <el-table-column prop="createTime" label="申请时间" width="160"></el-table-column>
            <el-table-column label="操作" width="180">
              <template slot-scope="s">
                <el-button type="success" size="mini" @click="handleAudit(s.row.id, '已批准')">批准</el-button>
                <el-button type="danger" size="mini" @click="showRejectDialog(s.row.id)">拒绝</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-empty v-if="!loading && pendingData.length === 0" description="暂无待审核申请"></el-empty>
        </el-tab-pane>
        <el-tab-pane label="全部申请" name="all">
          <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
            <el-table-column prop="appNo" label="申请编号" width="170"></el-table-column>
            <el-table-column prop="applicantName" label="申请人" width="120"></el-table-column>
            <el-table-column prop="applyType" label="类型" width="70"></el-table-column>
            <el-table-column prop="roomNo" label="教室" width="70"></el-table-column>
            <el-table-column label="使用时间" width="150">
              <template slot-scope="s">第{{ s.row.week }}周 {{ dayNames[s.row.dayOfWeek] }} {{ s.row.timeSlot }}节</template>
            </el-table-column>
            <el-table-column prop="purpose" label="用途" width="100" show-overflow-tooltip></el-table-column>
            <el-table-column prop="status" label="状态" width="80" align="center">
              <template slot-scope="s">
                <el-tag :type="s.row.status==='已批准'?'success':s.row.status==='已拒绝'?'danger':'warning'" size="small">{{ s.row.status }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="auditComment" label="审核意见" width="150" show-overflow-tooltip></el-table-column>
            <el-table-column prop="createTime" label="申请时间" width="155"></el-table-column>
          </el-table>
          <el-pagination @size-change="s=>{pageSize=s;loadData()}" @current-change="p=>{pageNum=p;loadData()}"
            :current-page="pageNum" :page-sizes="[5,10,20,50]" :page-size="pageSize"
            layout="total, sizes, prev, pager, next, jumper" :total="total" style="margin-top:15px">
          </el-pagination>
        </el-tab-pane>
      </el-tabs>
    </el-card>

    <el-dialog title="拒绝申请" :visible.sync="rejectDialogVisible" width="400px">
      <el-input type="textarea" v-model="rejectComment" placeholder="请输入拒绝原因" :rows="3"></el-input>
      <div slot="footer">
        <el-button @click="rejectDialogVisible = false">取消</el-button>
        <el-button type="danger" @click="confirmReject">确认拒绝</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from '../../utils/request'
export default {
  name: 'ApplicationList',
  data() {
    return {
      activeTab: 'pending', tableData: [], pendingData: [], total: 0, pageNum: 1, pageSize: 10,
      loading: false, rejectDialogVisible: false, rejectComment: '', rejectId: null,
      dayNames: ['', '周一', '周二', '周三', '周四', '周五', '周六', '周日']
    }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const [pendingRes, allRes] = await Promise.all([
          request.get('/application/pending'),
          request.get('/application/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize } })
        ])
        this.pendingData = pendingRes.data
        this.tableData = allRes.data.records; this.total = allRes.data.total
      } catch (e) {} finally { this.loading = false }
    },
    async handleAudit(id, status) {
      try {
        await this.$confirm('确认' + (status === '已批准' ? '批准' : '拒绝') + '该申请？', '提示')
        await request.put('/application/audit', null, { params: { id, status, comment: '' } })
        this.$message.success('审核完成'); this.loadData()
      } catch (e) {}
    },
    showRejectDialog(id) {
      this.rejectId = id; this.rejectComment = ''; this.rejectDialogVisible = true
    },
    async confirmReject() {
      try {
        await request.put('/application/audit', null, { params: { id: this.rejectId, status: '已拒绝', comment: this.rejectComment } })
        this.$message.success('已拒绝'); this.rejectDialogVisible = false; this.loadData()
      } catch (e) {}
    }
  }
}
</script>
