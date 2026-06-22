<template>
  <el-card shadow="hover">
    <div slot="header"><span>空闲教室查询</span></div>
    <el-form :inline="true" size="small" style="margin-bottom:10px">
      <el-form-item label="星期">
        <el-select v-model="dayOfWeek" placeholder="请选择">
          <el-option v-for="(d,i) in dayNames" :key="i+1" :label="d" :value="i+1"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="节次">
        <el-select v-model="timeSlot" placeholder="请选择">
          <el-option label="1-2节" value="1-2"></el-option>
          <el-option label="3-4节" value="3-4"></el-option>
          <el-option label="5-6节" value="5-6"></el-option>
          <el-option label="7-8节" value="7-8"></el-option>
          <el-option label="9-10节" value="9-10"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="queryAvailable">查询空闲教室</el-button>
      </el-form-item>
    </el-form>
    <el-table :data="tableData" border stripe v-loading="loading" style="width:100%">
      <el-table-column prop="roomNo" label="教室编号" width="120"></el-table-column>
      <el-table-column prop="campus" label="校区" width="100"></el-table-column>
      <el-table-column prop="building" label="建筑" width="100"></el-table-column>
      <el-table-column prop="capacity" label="座位数" width="80" align="center"></el-table-column>
      <el-table-column prop="status" label="状态" width="80" align="center">
        <template slot-scope="s"><el-tag type="success" size="small">{{ s.row.status }}</el-tag></template>
      </el-table-column>
      <el-table-column prop="description" label="描述" min-width="200" show-overflow-tooltip></el-table-column>
    </el-table>
    <el-empty v-if="!loading && tableData.length === 0 && queried" description="该时间段暂无空闲教室"></el-empty>
  </el-card>
</template>

<script>
import request from '../../utils/request'
export default {
  name: 'ClassroomAvailable',
  data() {
    return {
      dayOfWeek: 1, timeSlot: '1-2', tableData: [], loading: false, queried: false,
      dayNames: ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
    }
  },
  methods: {
    async queryAvailable() {
      this.loading = true; this.queried = true
      try {
        const res = await request.get('/classroom/available', { params: { dayOfWeek: this.dayOfWeek, timeSlot: this.timeSlot } })
        this.tableData = res.data
      } catch (e) {} finally { this.loading = false }
    }
  }
}
</script>
