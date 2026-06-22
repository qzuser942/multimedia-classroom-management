<template>
  <div>
    <el-card shadow="hover">
      <div slot="header"><span>班级管理</span><el-button type="primary" size="small" style="float:right" @click="openDialog()">新增班级</el-button></div>
      <el-form :inline="true" size="small" style="margin-bottom:10px">
        <el-form-item label="关键词"><el-input v-model="keyword" placeholder="班级编号/院系/班长" clearable @keyup.enter="search"></el-input></el-form-item>
        <el-form-item><el-button type="primary" @click="search">查询</el-button><el-button @click="resetSearch">重置</el-button></el-form-item>
      </el-form>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="classNo" label="班级编号" width="110"></el-table-column>
        <el-table-column prop="department" label="所属院系" width="150"></el-table-column>
        <el-table-column prop="major" label="专业" width="130"></el-table-column>
        <el-table-column prop="grade" label="年级" width="80"></el-table-column>
        <el-table-column prop="monitor" label="班长姓名" width="100"></el-table-column>
        <el-table-column prop="monitorPhone" label="班长电话" width="130"></el-table-column>
        <el-table-column prop="status" label="状态" width="70">
          <template slot-scope="s"><el-tag :type="s.row.status===1?'success':'danger'" size="small">{{ s.row.status===1?'启用':'禁用' }}</el-tag></template>
        </el-table-column>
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
      <el-form :model="form" :rules="rules" ref="form" label-width="110px">
        <el-form-item label="班级编号" prop="classNo"><el-input v-model="form.classNo" :disabled="!!form.id"></el-input></el-form-item>
        <el-form-item label="所属院系"><el-input v-model="form.department"></el-input></el-form-item>
        <el-form-item label="专业"><el-input v-model="form.major"></el-input></el-form-item>
        <el-form-item label="年级"><el-input v-model="form.grade"></el-input></el-form-item>
        <el-form-item label="班长姓名"><el-input v-model="form.monitor"></el-input></el-form-item>
        <el-form-item label="班长手机号"><el-input v-model="form.monitorPhone"></el-input></el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status"><el-radio :label="1">启用</el-radio><el-radio :label="0">禁用</el-radio></el-radio-group>
        </el-form-item>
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
  name: 'ClassList',
  data() {
    return {
      tableData: [], total: 0, pageNum: 1, pageSize: 10, keyword: '', loading: false,
      dialogVisible: false, saving: false,
      form: { id: null, classNo: '', department: '', major: '', grade: '', monitor: '', monitorPhone: '', status: 1 },
      rules: { classNo: [{ required: true, message: '请输入班级编号', trigger: 'blur' }] }
    }
  },
  computed: { dialogTitle() { return this.form.id ? '编辑班级' : '新增班级' } },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await request.get('/class/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize, keyword: this.keyword } })
        this.tableData = res.data.records; this.total = res.data.total
      } catch (e) {} finally { this.loading = false }
    },
    search() { this.pageNum = 1; this.loadData() },
    resetSearch() { this.keyword = ''; this.search() },
    openDialog(row) {
      this.form = row ? { ...row } : { id: null, classNo: '', department: '', major: '', grade: '', monitor: '', monitorPhone: '', status: 1 }
      this.dialogVisible = true
      this.$nextTick(() => this.$refs.form && this.$refs.form.clearValidate())
    },
    async handleSave() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.saving = true
      try {
        this.form.id ? await request.put('/class', this.form) : await request.post('/class', this.form)
        this.$message.success('保存成功'); this.dialogVisible = false; this.loadData()
      } catch (e) {} finally { this.saving = false }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确认删除？', '提示')
        await request.delete('/class/' + id)
        this.$message.success('删除成功'); this.loadData()
      } catch (e) {}
    }
  }
}
</script>
