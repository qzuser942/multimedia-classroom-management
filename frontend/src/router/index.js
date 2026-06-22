import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

const router = new Router({
  mode: 'history',
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('../views/login/Login.vue')
    },
    {
      path: '/',
      component: () => import('../views/Layout.vue'),
      redirect: '/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'Dashboard',
          component: () => import('../views/dashboard/Index.vue'),
          meta: { title: '首页', icon: 'el-icon-s-home' }
        },
        {
          path: 'admin',
          name: 'Admin',
          component: () => import('../views/admin/AdminList.vue'),
          meta: { title: '管理员管理', icon: 'el-icon-user', roles: ['admin'] }
        },
        {
          path: 'teacher',
          name: 'Teacher',
          component: () => import('../views/teacher/TeacherList.vue'),
          meta: { title: '教师管理', icon: 'el-icon-user-solid', roles: ['admin'] }
        },
        {
          path: 'club',
          name: 'Club',
          component: () => import('../views/club/ClubList.vue'),
          meta: { title: '社团管理', icon: 'el-icon-s-custom', roles: ['admin'] }
        },
        {
          path: 'class',
          name: 'StudentClass',
          component: () => import('../views/class/ClassList.vue'),
          meta: { title: '班级管理', icon: 'el-icon-s-grid', roles: ['admin'] }
        },
        {
          path: 'classroom',
          name: 'Classroom',
          component: () => import('../views/classroom/ClassroomList.vue'),
          meta: { title: '教室管理', icon: 'el-icon-office-building' }
        },
        {
          path: 'classroom-available',
          name: 'ClassroomAvailable',
          component: () => import('../views/classroom/ClassroomAvailable.vue'),
          meta: { title: '空闲教室查询', icon: 'el-icon-search' }
        },
        {
          path: 'equipment',
          name: 'Equipment',
          component: () => import('../views/equipment/EquipmentList.vue'),
          meta: { title: '设备管理', icon: 'el-icon-monitor', roles: ['admin'] }
        },
        {
          path: 'schedule',
          name: 'Schedule',
          component: () => import('../views/schedule/ScheduleList.vue'),
          meta: { title: '课表管理', icon: 'el-icon-date' }
        },
        {
          path: 'application',
          name: 'Application',
          component: () => import('../views/application/ApplicationList.vue'),
          meta: { title: '申请审批', icon: 'el-icon-document', roles: ['admin'] }
        },
        {
          path: 'application-my',
          name: 'ApplicationMy',
          component: () => import('../views/application/ApplicationMy.vue'),
          meta: { title: '我的申请', icon: 'el-icon-edit-outline' }
        },
        {
          path: 'repair',
          name: 'Repair',
          component: () => import('../views/repair/RepairList.vue'),
          meta: { title: '报修管理', icon: 'el-icon-s-tools', roles: ['admin'] }
        },
        {
          path: 'repair-my',
          name: 'RepairMy',
          component: () => import('../views/repair/RepairMy.vue'),
          meta: { title: '我的报修', icon: 'el-icon-warning-outline' }
        }
      ]
    }
  ]
})

// 路由导航守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/dashboard')
  } else {
    next()
  }
})

export default router
