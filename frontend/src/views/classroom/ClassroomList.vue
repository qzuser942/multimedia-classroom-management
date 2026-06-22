<template>
  <div>
    <el-card shadow="hover">
      <div slot="header">
        <span>教室管理</span>
        <div style="float:right">
          <el-button type="success" size="small" @click="handleExport" :loading="exportLoading">导出Excel</el-button>
          <el-upload :action="uploadUrl" :headers="uploadHeaders" :on-success="uploadSuccess" :on-error="uploadError" :show-file-list="false" accept=".xlsx,.xls" style="display:inline-block;margin-left:8px">
            <el-button type="warning" size="small">导入Excel</el-button>
          </el-upload>
          <el-button type="primary" size="small" style="margin-left:8px" @click="openDialog()">新增教室</el-button>
        </div>
      </div>
      <el-form :inline="true" size="small" style="margin-bottom:10px">
        <el-form-item label="关键词"><el-input v-model="keyword" placeholder="教室编号/校区/建筑" clearable @keyup.enter="search"></el-input></el-form-item>
        <el-form-item><el-button type="primary" @click="search">查询</el-button><el-button @click="resetSearch">重置</el-button></el-form-item>
      </el-form>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="roomNo" label="教室编号" width="110"></el-table-column>
        <el-table-column prop="campus" label="校区" width="100"></el-table-column>
        <el-table-column prop="building" label="建筑" width="100"></el-table-column>
        <el-table-column prop="capacity" label="座位数" width="80" align="center"></el-table-column>
        <el-table-column prop="status" label="状态" width="90" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status==='可用'?'success':s.row.status==='维护中'?'warning':'info'" size="small">{{ s.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" min-width="200" show-overflow-tooltip></el-table-column>
        <el-table-column label="操作" width="120">
          <template slot-scope="s">
            <el-button type="text" size="small" @click="openDialog(s.row)">编辑</el-button>
            <el-button type="text" size="small" style="color:#f56c6c" @click="handleDelete(s.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination @size-change="s=>{pageSize=s;loadData()}" @current-change="p=>{pageNum=p;loadData()}"
        :current-page="pageNum" :page-sizes="[5,10,20,50]" :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper" :total="total" style="margin-top:15px">
      </el-pagination>
    </el-card>

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="教室编号" prop="roomNo"><el-input v-model="form.roomNo" :disabled="!!form.id"></el-input></el-form-item>
        <el-form-item label="所在校区"><el-input v-model="form.campus"></el-input></el-form-item>
        <el-form-item label="所属建筑"><el-input v-model="form.building"></el-input></el-form-item>
        <el-form-item label="座位数" prop="capacity"><el-input-number v-model="form.capacity" :min="0" :max="500"></el-input-number></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status">
            <el-option label="可用" value="可用"></el-option>
            <el-option label="维护中" value="维护中"></el-option>
            <el-option label="已占用" value="已占用"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="描述"><el-input type="textarea" v-model="form.description" :rows="2"></el-input></el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from '../../utils/request'
export default {
  name: 'ClassroomList',
  data() {
    return {
      tableData: [], total: 0, pageNum: 1, pageSize: 10, keyword: '', loading: false,
      dialogVisible: false, saving: false, exportLoading: false,
      form: { id: null, roomNo: '', campus: '', building: '', capacity: 60, status: '可用', description: '' },
      rules: {
        roomNo: [{ required: true, message: '请输入教室编号', trigger: 'blur' }],
        capacity: [{ required: true, message: '请输入座位数', trigger: 'blur' }]
      }
    }
  },
  computed: {
    dialogTitle() { return this.form.id ? '编辑教室' : '新增教室' },
    uploadUrl() { return '/api/classroom/import' },
    uploadHeaders() { return { Authorization: 'Bearer ' + localStorage.getItem('token') } }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await request.get('/classroom/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize, keyword: this.keyword } })
        this.tableData = res.data.records; this.total = res.data.total
      } catch (e) {} finally { this.loading = false }
    },
    search() { this.pageNum = 1; this.loadData() },
    resetSearch() { this.keyword = ''; this.search() },
    openDialog(row) {
      this.form = row ? { ...row } : { id: null, roomNo: '', campus: '', building: '', capacity: 60, status: '可用', description: '' }
      this.dialogVisible = true
      this.$nextTick(() => this.$refs.form && this.$refs.form.clearValidate())
    },
    async handleSave() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.saving = true
      try {
        this.form.id ? await request.put('/classroom', this.form) : await request.post('/classroom', this.form)
        this.$message.success('保存成功'); this.dialogVisible = false; this.loadData()
      } catch (e) {} finally { this.saving = false }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确认删除？', '提示')
        await request.delete('/classroom/' + id)
        this.$message.success('删除成功'); this.loadData()
      } catch (e) {}
    },
    uploadSuccess(res) {
      if (res.code === 200) {
        this.$message.success(res.data || '导入成功')
        this.loadData()
      }
    },
    uploadError() {
      this.$message.error('导入失败')
    },
    async handleExport() {
      this.exportLoading = true
      try {
        const res = await request.get('/classroom/export')
        if (res.data) {
          window.open('/api' + res.data, '_blank')
        }
      } catch (e) {} finally { this.exportLoading = false }
    }
  }
}
</script>
