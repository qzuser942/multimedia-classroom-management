<template>
  <div>
    <el-card shadow="hover">
      <div slot="header"><span>设备管理</span><el-button type="primary" size="small" style="float:right" @click="openDialog()">新增设备</el-button></div>
      <el-form :inline="true" size="small" style="margin-bottom:10px">
        <el-form-item label="关键词"><el-input v-model="keyword" placeholder="设备名称/编号" clearable @keyup.enter="search"></el-input></el-form-item>
        <el-form-item><el-button type="primary" @click="search">查询</el-button><el-button @click="resetSearch">重置</el-button></el-form-item>
      </el-form>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="equipmentNo" label="设备编号" width="130"></el-table-column>
        <el-table-column prop="equipmentName" label="设备名称" width="150"></el-table-column>
        <el-table-column prop="classroomName" label="所属教室" width="100"></el-table-column>
        <el-table-column prop="status" label="状态" width="110" align="center">
          <template slot-scope="s">
            <el-tag :type="s.row.status==='正常'?'success':s.row.status==='故障报修中'?'danger':'info'" size="small">{{ s.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="purchaseDate" label="购买日期" width="110"></el-table-column>
        <el-table-column prop="description" label="描述" min-width="180" show-overflow-tooltip></el-table-column>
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
        <el-form-item label="设备编号" prop="equipmentNo"><el-input v-model="form.equipmentNo" :disabled="!!form.id"></el-input></el-form-item>
        <el-form-item label="设备名称" prop="equipmentName"><el-input v-model="form.equipmentName"></el-input></el-form-item>
        <el-form-item label="所属教室"><el-select v-model="form.classroomId" placeholder="请选择" filterable clearable style="width:100%">
          <el-option v-for="r in classroomList" :key="r.id" :label="r.roomNo" :value="r.id"></el-option>
        </el-select></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status">
            <el-option label="正常" value="正常"></el-option>
            <el-option label="故障报修中" value="故障报修中"></el-option>
            <el-option label="已报废" value="已报废"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="购买日期"><el-date-picker v-model="form.purchaseDate" type="date" value-format="yyyy-MM-dd" style="width:100%"></el-date-picker></el-form-item>
        <el-form-item label="设备描述"><el-input type="textarea" v-model="form.description" :rows="2"></el-input></el-form-item>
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
  name: 'EquipmentList',
  data() {
    return {
      tableData: [], total: 0, pageNum: 1, pageSize: 10, keyword: '', loading: false,
      dialogVisible: false, saving: false, classroomList: [],
      form: { id: null, equipmentNo: '', equipmentName: '', classroomId: null, status: '正常', purchaseDate: '', description: '' },
      rules: {
        equipmentNo: [{ required: true, message: '请输入设备编号', trigger: 'blur' }],
        equipmentName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }]
      }
    }
  },
  computed: { dialogTitle() { return this.form.id ? '编辑设备' : '新增设备' } },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const [listRes, roomRes] = await Promise.all([
          request.get('/equipment/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize, keyword: this.keyword } }),
          request.get('/classroom/list')
        ])
        this.tableData = listRes.data.records; this.total = listRes.data.total
        this.classroomList = roomRes.data
      } catch (e) {} finally { this.loading = false }
    },
    search() { this.pageNum = 1; this.loadData() },
    resetSearch() { this.keyword = ''; this.search() },
    openDialog(row) {
      this.form = row ? { ...row } : { id: null, equipmentNo: '', equipmentName: '', classroomId: null, status: '正常', purchaseDate: '', description: '' }
      this.dialogVisible = true
      this.$nextTick(() => this.$refs.form && this.$refs.form.clearValidate())
    },
    async handleSave() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.saving = true
      try {
        this.form.id ? await request.put('/equipment', this.form) : await request.post('/equipment', this.form)
        this.$message.success('保存成功'); this.dialogVisible = false; this.loadData()
      } catch (e) {} finally { this.saving = false }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确认删除？', '提示')
        await request.delete('/equipment/' + id)
        this.$message.success('删除成功'); this.loadData()
      } catch (e) {}
    }
  }
}
</script>
