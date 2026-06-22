<template>
  <div>
    <el-card shadow="hover">
      <div slot="header">
        <span>课表管理</span>
        <el-button type="primary" size="small" style="float:right" @click="openDialog()" v-if="userType==='admin'">新增排课</el-button>
      </div>
      <el-form :inline="true" size="small" style="margin-bottom:10px">
        <el-form-item label="关键词"><el-input v-model="keyword" placeholder="课程名称/编号/院系" clearable @keyup.enter="search"></el-input></el-form-item>
        <el-form-item><el-button type="primary" @click="search">查询</el-button><el-button @click="resetSearch">重置</el-button></el-form-item>
      </el-form>
      <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
        <el-table-column prop="courseNo" label="课程编号" width="100"></el-table-column>
        <el-table-column prop="courseName" label="课程名称" width="130"></el-table-column>
        <el-table-column prop="teacherName" label="任课教师" width="100"></el-table-column>
        <el-table-column prop="roomNo" label="教室" width="80"></el-table-column>
        <el-table-column prop="className" label="上课班级" width="120"></el-table-column>
        <el-table-column prop="dayOfWeek" label="星期" width="70" align="center">
          <template slot-scope="s">{{ dayNames[s.row.dayOfWeek] || '' }}</template>
        </el-table-column>
        <el-table-column prop="timeSlot" label="节次" width="70" align="center"></el-table-column>
        <el-table-column prop="weekType" label="单双周" width="70" align="center"></el-table-column>
        <el-table-column prop="totalWeeks" label="总周数" width="70" align="center"></el-table-column>
        <el-table-column prop="studentCount" label="人数" width="60" align="center"></el-table-column>
        <el-table-column prop="semester" label="学期" width="80"></el-table-column>
        <el-table-column prop="academicYear" label="学年" width="90"></el-table-column>
        <el-table-column label="操作" width="120" v-if="userType==='admin'">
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

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="700px">
      <el-form :model="form" :rules="rules" ref="form" label-width="110px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="课程编号"><el-input v-model="form.courseNo"></el-input></el-form-item>
            <el-form-item label="课程名称" prop="courseName"><el-input v-model="form.courseName"></el-input></el-form-item>
            <el-form-item label="所属院系"><el-input v-model="form.department"></el-input></el-form-item>
            <el-form-item label="开设专业"><el-input v-model="form.major"></el-input></el-form-item>
            <el-form-item label="上课班级"><el-input v-model="form.className" placeholder="多个用逗号分隔"></el-input></el-form-item>
            <el-form-item label="学生人数" prop="studentCount"><el-input-number :min="0" v-model="form.studentCount"></el-input-number></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="任课教师" prop="teacherId">
              <el-select v-model="form.teacherId" placeholder="请选择" filterable clearable style="width:100%">
                <el-option v-for="t in teacherList" :key="t.id" :label="t.name + '(' + t.teacherNo + ')'" :value="t.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="教室" prop="classroomId">
              <el-select v-model="form.classroomId" placeholder="请选择" filterable clearable style="width:100%">
                <el-option v-for="r in roomList" :key="r.id" :label="r.roomNo + '(' + r.campus + ')'" :value="r.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="课程总周数" prop="totalWeeks"><el-input-number :min="1" :max="20" v-model="form.totalWeeks"></el-input-number></el-form-item>
            <el-form-item label="单双周"><el-select v-model="form.weekType"><el-option label="全周" value="全周"></el-option><el-option label="单周" value="单周"></el-option><el-option label="双周" value="双周"></el-option></el-select></el-form-item>
            <el-form-item label="星期" prop="dayOfWeek">
              <el-select v-model="form.dayOfWeek" placeholder="请选择">
                <el-option v-for="(d,i) in dayNames" :key="i" :label="d" :value="i" v-if="i>0"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="上课节次" prop="timeSlot">
              <el-select v-model="form.timeSlot">
                <el-option label="1-2节" value="1-2"></el-option>
                <el-option label="3-4节" value="3-4"></el-option>
                <el-option label="5-6节" value="5-6"></el-option>
                <el-option label="7-8节" value="7-8"></el-option>
                <el-option label="9-10节" value="9-10"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="学期">
              <el-select v-model="form.semester"><el-option label="第一学期" value="第一学期"></el-option><el-option label="第二学期" value="第二学期"></el-option></el-select>
            </el-form-item>
            <el-form-item label="学年" prop="academicYear"><el-input v-model="form.academicYear" placeholder="如2025-2026"></el-input></el-form-item>
          </el-col>
        </el-row>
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
  name: 'ScheduleList',
  data() {
    return {
      tableData: [], total: 0, pageNum: 1, pageSize: 10, keyword: '', loading: false,
      dialogVisible: false, saving: false, teacherList: [], roomList: [],
      dayNames: ['', '周一', '周二', '周三', '周四', '周五', '周六', '周日'],
      form: { id: null, courseNo: '', courseName: '', department: '', major: '', className: '',
        studentCount: 30, totalWeeks: 16, weekType: '全周', dayOfWeek: 1, timeSlot: '1-2',
        teacherId: null, classroomId: null, semester: '第一学期', academicYear: '2025-2026' },
      rules: {
        courseName: [{ required: true, message: '请输入课程名称', trigger: 'blur' }],
        teacherId: [{ required: true, message: '请选择任课教师', trigger: 'change' }],
        classroomId: [{ required: true, message: '请选择教室', trigger: 'change' }],
        dayOfWeek: [{ required: true, message: '请选择星期', trigger: 'change' }],
        timeSlot: [{ required: true, message: '请选择节次', trigger: 'change' }],
        academicYear: [{ required: true, message: '请填写学年', trigger: 'blur' }]
      }
    }
  },
  computed: {
    dialogTitle() { return this.form.id ? '编辑排课' : '新增排课' },
    userType() { return this.$store.state.userType }
  },
  mounted() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const [schRes, teaRes, roomRes] = await Promise.all([
          request.get('/schedule/page', { params: { pageNum: this.pageNum, pageSize: this.pageSize, keyword: this.keyword } }),
          request.get('/teacher/list'),
          request.get('/classroom/list')
        ])
        this.tableData = schRes.data.records; this.total = schRes.data.total
        this.teacherList = teaRes.data; this.roomList = roomRes.data
      } catch (e) {} finally { this.loading = false }
    },
    search() { this.pageNum = 1; this.loadData() },
    resetSearch() { this.keyword = ''; this.search() },
    openDialog(row) {
      this.form = row ? { ...row } : { id: null, courseNo: '', courseName: '', department: '', major: '', className: '',
        studentCount: 30, totalWeeks: 16, weekType: '全周', dayOfWeek: 1, timeSlot: '1-2',
        teacherId: null, classroomId: null, semester: '第一学期', academicYear: '2025-2026' }
      this.dialogVisible = true
      this.$nextTick(() => this.$refs.form && this.$refs.form.clearValidate())
    },
    async handleSave() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.saving = true
      try {
        this.form.id ? await request.put('/schedule', this.form) : await request.post('/schedule', this.form)
        this.$message.success('保存成功'); this.dialogVisible = false; this.loadData()
      } catch (e) {} finally { this.saving = false }
    },
    async handleDelete(id) {
      try {
        await this.$confirm('确认删除？', '提示')
        await request.delete('/schedule/' + id)
        this.$message.success('删除成功'); this.loadData()
      } catch (e) {}
    }
  }
}
</script>
