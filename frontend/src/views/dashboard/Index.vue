<template>
  <div class="dashboard">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stat-row">
      <el-col :span="3" v-for="(card, idx) in statCards" :key="card.label">
        <el-card shadow="hover" class="stat-card" :body-style="{ padding: '20px 15px', textAlign: 'center' }">
          <div class="stat-icon" :style="{ background: iconColors[idx] }">
            <i :class="iconList[idx]"></i>
          </div>
          <div class="stat-num">{{ card.count }}</div>
          <div class="stat-label">{{ card.label }}</div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表 -->
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <div slot="header" class="chart-header">
            <i class="el-icon-office-building"></i>
            <span>教室状态分布</span>
          </div>
          <div ref="classroomChart" class="chart-box"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <div slot="header" class="chart-header">
            <i class="el-icon-monitor"></i>
            <span>设备状态分布</span>
          </div>
          <div ref="equipmentChart" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" class="chart-second-row">
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <div slot="header" class="chart-header">
            <i class="el-icon-date"></i>
            <span>一周课表分布</span>
          </div>
          <div ref="scheduleChart" class="chart-box"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover" class="chart-card">
          <div slot="header" class="chart-header">
            <i class="el-icon-document"></i>
            <span>申请状态分布</span>
          </div>
          <div ref="applicationChart" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import request from '../../utils/request'
import * as echarts from 'echarts'

export default {
  name: 'Dashboard',
  data() {
    return {
      statCards: [],
      iconList: [
        'el-icon-office-building',
        'el-icon-monitor',
        'el-icon-user-solid',
        'el-icon-s-flag',
        'el-icon-school',
        'el-icon-date',
        'el-icon-document',
        'el-icon-s-tools'
      ],
      iconColors: [
        'linear-gradient(135deg, #667eea, #764ba2)',
        'linear-gradient(135deg, #f093fb, #f5576c)',
        'linear-gradient(135deg, #4facfe, #00f2fe)',
        'linear-gradient(135deg, #43e97b, #38f9d7)',
        'linear-gradient(135deg, #fa709a, #fee140)',
        'linear-gradient(135deg, #a18cd1, #fbc2eb)',
        'linear-gradient(135deg, #fccb90, #d57eeb)',
        'linear-gradient(135deg, #e0c3fc, #8ec5fc)'
      ]
    }
  },
  computed: {
    isDark() {
      return this.$store.state.theme === 'dark'
    }
  },
  watch: {
    isDark() {
      this.$nextTick(() => {
        this.reRenderCharts()
      })
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const [statsRes, crRes, eqRes, scRes, apRes] = await Promise.all([
          request.get('/dashboard/stats'),
          request.get('/dashboard/classroomStatus'),
          request.get('/dashboard/equipmentStatus'),
          request.get('/dashboard/weeklySchedule'),
          request.get('/dashboard/applicationStatus')
        ])
        const stats = statsRes.data
        this.statCards = [
          { label: '教室总数', count: stats.classroomCount },
          { label: '设备总数', count: stats.equipmentCount },
          { label: '教师数', count: stats.teacherCount },
          { label: '社团数', count: stats.clubCount },
          { label: '班级数', count: stats.classCount },
          { label: '排课数', count: stats.scheduleCount },
          { label: '待审申请', count: stats.pendingAppCount },
          { label: '待修报修', count: stats.pendingRepairCount }
        ]

        this.$nextTick(() => {
          this.renderPieChart('classroomChart', '教室状态', crRes.data)
          this.renderPieChart('equipmentChart', '设备状态', eqRes.data)
          this.renderBarChart('scheduleChart', '一周课表', scRes.data)
          this.renderPieChart('applicationChart', '申请状态', apRes.data)
        })
      } catch (e) {
        console.error('Dashboard load error:', e)
      }
    },
    reRenderCharts() {
      // 重新渲染所有图表以适配主题
      Object.keys(this.$refs).forEach(key => {
        const chart = echarts.getInstanceByDom(this.$refs[key])
        if (chart) chart.dispose()
      })
    },
    renderPieChart(ref, title, data) {
      const chart = echarts.init(this.$refs[ref])
      const textColor = this.isDark ? '#c0c4cc' : '#606266'
      chart.setOption({
        title: { text: '', left: 'center' },
        tooltip: { trigger: 'item' },
        legend: {
          bottom: 0,
          textStyle: { color: textColor, fontSize: 12 }
        },
        series: [{
          type: 'pie',
          radius: ['40%', '65%'],
          center: ['50%', '48%'],
          data: data.map(d => ({ name: d.name, value: d.value })),
          label: {
            color: textColor,
            formatter: '{b}: {c}',
            fontSize: 11
          },
          emphasis: {
            itemStyle: {
              shadowBlur: 10,
              shadowOffsetX: 0,
              shadowColor: 'rgba(0,0,0,0.5)'
            }
          }
        }]
      })
    },
    renderBarChart(ref, title, data) {
      const chart = echarts.init(this.$refs[ref])
      const textColor = this.isDark ? '#c0c4cc' : '#606266'
      const axisColor = this.isDark ? '#2d3340' : '#e8e8e8'
      chart.setOption({
        title: { text: '', left: 'center' },
        tooltip: { trigger: 'axis' },
        grid: { left: '3%', right: '4%', bottom: '8%', top: '5%', containLabel: true },
        xAxis: {
          type: 'category',
          data: data.categories,
          axisLabel: { color: textColor },
          axisLine: { lineStyle: { color: axisColor } },
          axisTick: { show: false }
        },
        yAxis: {
          type: 'value',
          minInterval: 1,
          axisLabel: { color: textColor },
          axisLine: { show: false },
          axisTick: { show: false },
          splitLine: { lineStyle: { color: axisColor } }
        },
        series: [{
          type: 'bar',
          data: data.data,
          barWidth: '40%',
          itemStyle: {
            borderRadius: [6, 6, 0, 0],
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: '#409EFF' },
              { offset: 1, color: '#79bbff' }
            ])
          }
        }]
      })
    }
  }
}
</script>

<style scoped>
.dashboard {
  padding: 0;
}

/* ===== 统计卡片行 ===== */
.stat-row {
  margin-bottom: 20px;
}

/* ===== 统计卡片 ===== */
.stat-card {
  cursor: pointer;
  overflow: hidden;
  position: relative;
}
.stat-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 3px;
  background: var(--accent-color);
  border-radius: 14px 14px 0 0;
  opacity: 0;
  transition: opacity 0.3s ease;
}
.stat-card:hover::before {
  opacity: 1;
}
.stat-icon {
  width: 44px;
  height: 44px;
  margin: 0 auto 12px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  color: #fff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.stat-num {
  font-size: 28px;
  font-weight: bold;
  color: var(--stat-num-color);
  transition: color 0.3s ease;
  line-height: 1.2;
}
.stat-label {
  font-size: 13px;
  color: var(--text-secondary);
  margin-top: 4px;
  transition: color 0.3s ease;
}

/* ===== 图表卡片 ===== */
.chart-card {
  height: 100%;
}
.chart-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
  color: var(--text-primary);
}
.chart-header i {
  color: var(--accent-color);
  font-size: 16px;
}
.chart-box {
  height: 300px;
}
.chart-second-row {
  margin-top: 20px;
}
</style>
