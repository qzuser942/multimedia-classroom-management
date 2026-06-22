<template>
  <div>
    <el-card shadow="hover">
      <div slot="header">
        <span>教师管理</span>
        <el-button type="primary" size="small" style="float:right" @click="openDialog()">新增教师</el-button>
      </div>
      <el-form :inline="true" size="small" style="margin-bottom:10px">
        <el-form-item label="关键词">
          <el-input v-model="keyword" placeholder="姓名/职工号/院系" clearable @keyup.enter="search"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="teacherNo" label="职工号" width="120"></el-table-column>
        <el-table-column prop="name" label="姓名" width="100"></el-table-column>
        <el-table-column prop="department" label="所属院系" width="150"></el-table-column>
        <el-table-column prop="major" label="专业" width="130"></el-table-column>
        <el-table-column prop="course" label="讲授课程" min-width="180"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="130"></el-table-column>
        <el-table-column prop="email" label="邮箱" width="160"></el-table-column>
        <el-table-column prop="status" label="状态" width="70" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status === 1 ? 'success' : 'danger'" size="small">
              {{ s.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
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

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="职工号" prop="teacherNo">
          <el-input v-model="form.teacherNo" :disabled="!!form.id"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name"></el-input>
        </el-form-item>
        <el-form-item label="所属院系">
          <el-input v-model="form.department"></el-input>
        </el-form-item>
        <el-form-item label="专业">
          <el-input v-model="form.major"></el-input>
        </el-form-item>
        <el-form-item label="讲授课程">
          <el-input v-model="form.course"></el-input>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone"></el-input>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email"></el-input>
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
  name: 'TeacherList',
  data() {
    return {
      tableData: [], total: 0, pageNum: 1, pageSize: 10, keyword: '', loading: false,
      dialogVisible: false, saving: false,
      form: { id: null, teacherNo: '', name: '', department: '', major: '', course: '', phone: '', email: '', status: 1 },
      rules: {
        teacherNo: [{ required: true, message: '请输入职工号', trigger: 'blur' }],
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }]
      }
    }
  },
  computed: { dialogTitle() { return this.form.id ? '编辑教师' : '新增教师' } },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await request.get('/teacher/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize, keyword: this.keyword } })
        this.tableData = res.data.records; this.total = res.data.total
      } catch (e) {} finally { this.loading = false }
    },
    search() { this.pageNum = 1; this.loadData() },
    resetSearch() { this.keyword = ''; this.search() },
    openDialog(row) {
      this.form = row ? { ...row } : { id: null, teacherNo: '', name: '', department: '', major: '', course: '', phone: '', email: '', status: 1 }
      this.dialogVisible = true
      this.$nextTick(() => this.$refs.form && this.$refs.form.clearValidate())
    },
    async handleSave() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.saving = true
      try {
        this.form.id ? await request.put('/teacher', this.form) : await request.post('/teacher', this.form)
        this.$message.success('保存成功'); this.dialogVisible = false; this.loadData()
      } catch (e) {} finally { this.saving = false }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确认删除？', '提示')
        await request.delete('/teacher/' + id)
        this.$message.success('删除成功'); this.loadData()
      } catch (e) {}
    }
  }
}
</script>
