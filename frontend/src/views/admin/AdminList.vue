<template>
  <div>
    <el-card shadow="hover">
      <div slot="header">
        <span>管理员管理</span>
        <el-button type="primary" size="small" style="float:right" @click="openDialog()">新增管理员</el-button>
      </div>
      <el-form :inline="true" size="small" style="margin-bottom:10px">
        <el-form-item label="关键词">
          <el-input v-model="keyword" placeholder="姓名/职工号/电话" clearable @keyup.enter="search"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="adminNo" label="职工号" width="120"></el-table-column>
        <el-table-column prop="name" label="姓名" width="120"></el-table-column>
        <el-table-column prop="phone" label="联系方式" width="150"></el-table-column>
        <el-table-column prop="superAdmin" label="超级管理员" width="100" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.superAdmin === 1 ? 'danger' : 'info'" size="small">
              {{ s.row.superAdmin === 1 ? '是' : '否' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status === 1 ? 'success' : 'danger'" size="small">
              {{ s.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
        <el-table-column label="操作" min-width="150">
          <template slot-scope="s">
            <el-button type="text" size="small" @click="openDialog(s.row)">编辑</el-button>
            <el-button type="text" size="small" style="color:#e6a23c" @click="handleDelete(s.row.id)" :disabled="s.row.superAdmin === 1">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        @size-change="size => { pageSize = size; loadData() }"
        @current-change="page => { pageNum = page; loadData() }"
        :current-page="pageNum"
        :page-sizes="[5,10,20,50]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total" style="margin-top:15px">
      </el-pagination>
    </el-card>

    <!-- 编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="职工号" prop="adminNo">
          <el-input v-model="form.adminNo" :disabled="!!form.id"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name"></el-input>
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="form.phone"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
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
  name: 'AdminList',
  data() {
    return {
      tableData: [],
      total: 0,
      pageNum: 1,
      pageSize: 10,
      keyword: '',
      loading: false,
      dialogVisible: false,
      saving: false,
      form: { id: null, adminNo: '', name: '', phone: '', status: 1 },
      rules: {
        adminNo: [{ required: true, message: '请输入职工号', trigger: 'blur' }],
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
      }
    }
  },
  computed: {
    dialogTitle() { return this.form.id ? '编辑管理员' : '新增管理员' }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await request.get('/admin/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize, keyword: this.keyword } })
        this.tableData = res.data.records
        this.total = res.data.total
      } catch (e) {} finally { this.loading = false }
    },
    search() { this.pageNum = 1; this.loadData() },
    resetSearch() { this.keyword = ''; this.search() },
    openDialog(row) {
      this.form = row ? { ...row } : { id: null, adminNo: '', name: '', phone: '', status: 1 }
      this.dialogVisible = true
      this.$nextTick(() => this.$refs.form && this.$refs.form.clearValidate())
    },
    async handleSave() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.saving = true
      try {
        if (this.form.id) {
          await request.put('/admin', this.form)
        } else {
          await request.post('/admin', this.form)
        }
        this.$message.success('保存成功')
        this.dialogVisible = false
        this.loadData()
      } catch (e) {} finally { this.saving = false }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确认删除该管理员？', '提示')
        await request.delete('/admin/' + id)
        this.$message.success('删除成功')
        this.loadData()
      } catch (e) {}
    }
  }
}
</script>
