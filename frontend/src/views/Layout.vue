<template>
  <el-container class="layout-container">
    <!-- 侧边栏 -->
    <el-aside :width="isCollapse ? '64px' : '220px'" class="layout-aside">
      <div class="logo" @click="$router.push('/dashboard')">
        <img src="data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='white'%3E%3Cpath d='M12 3L1 9l4 2.18v6L12 21l7-3.82v-6l2-1.09V17h2V9L12 3zm6.82 6L12 12.72 5.18 9 12 5.28 18.82 9zM17 15.99l-5 2.73-5-2.73v-3.72L12 15l5-2.73v3.72z'/%3E%3C/svg%3E"
             class="logo-img">
        <span v-show="!isCollapse" class="logo-text">MCMS系统</span>
      </div>
      <el-menu
        :default-active="currentRoute"
        :collapse="isCollapse"
        background-color="transparent"
        text-color="var(--text-sidebar)"
        :active-text-color="isDark ? '#66b1ff' : '#409EFF'"
        router
        class="layout-menu">
        <el-menu-item index="/dashboard">
          <i class="el-icon-s-home"></i>
          <span slot="title">首页</span>
        </el-menu-item>

        <!-- 管理员专属菜单 -->
        <template v-if="userType === 'admin'">
          <el-submenu index="system">
            <template slot="title">
              <i class="el-icon-setting"></i>
              <span>系统管理</span>
            </template>
            <el-menu-item index="/admin">管理员管理</el-menu-item>
            <el-menu-item index="/teacher">教师管理</el-menu-item>
            <el-menu-item index="/club">社团管理</el-menu-item>
            <el-menu-item index="/class">班级管理</el-menu-item>
          </el-submenu>
          <el-menu-item index="/equipment">
            <i class="el-icon-monitor"></i>
            <span slot="title">设备管理</span>
          </el-menu-item>
          <el-menu-item index="/schedule">
            <i class="el-icon-date"></i>
            <span slot="title">课表管理</span>
          </el-menu-item>
          <el-menu-item index="/application">
            <i class="el-icon-document"></i>
            <span slot="title">申请审批</span>
          </el-menu-item>
          <el-menu-item index="/repair">
            <i class="el-icon-s-tools"></i>
            <span slot="title">报修管理</span>
          </el-menu-item>
        </template>

        <!-- 公共菜单 -->
        <el-menu-item index="/classroom">
          <i class="el-icon-office-building"></i>
          <span slot="title">教室管理</span>
        </el-menu-item>
        <el-menu-item index="/classroom-available">
          <i class="el-icon-search"></i>
          <span slot="title">空闲教室查询</span>
        </el-menu-item>
        <el-menu-item index="/schedule">
          <i class="el-icon-date"></i>
          <span slot="title">课表查询</span>
        </el-menu-item>
        <el-menu-item index="/application-my">
          <i class="el-icon-edit-outline"></i>
          <span slot="title">我的申请</span>
        </el-menu-item>
        <el-menu-item index="/repair-my">
          <i class="el-icon-warning-outline"></i>
          <span slot="title">我的报修</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 主区域 -->
    <el-container>
      <!-- 顶部栏 -->
      <el-header class="layout-header">
        <div class="header-left">
          <el-button @click="isCollapse = !isCollapse" type="text" class="collapse-btn">
            <i :class="isCollapse ? 'el-icon-s-unfold' : 'el-icon-s-fold'"></i>
          </el-button>
          <span class="header-title">{{ pageTitle }}</span>
        </div>
        <div class="header-right">
          <!-- 主题切换 -->
          <el-tooltip :content="isDark ? '切换到白天模式' : '切换到黑夜模式'" placement="bottom">
            <el-button
              type="text"
              class="theme-toggle-btn"
              @click="$store.commit('toggleTheme')">
              <i :class="isDark ? 'el-icon-sunny' : 'el-icon-moon'"></i>
            </el-button>
          </el-tooltip>

          <el-dropdown @command="handleCommand">
            <span class="el-dropdown-link">
              <el-avatar :size="32" class="user-avatar">
                {{ realName ? realName.charAt(0) : 'U' }}
              </el-avatar>
              <span class="user-name">{{ realName || username }}</span>
              <i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="password">修改密码</el-dropdown-item>
              <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </el-header>

      <!-- 主内容 -->
      <el-main class="layout-main">
        <router-view />
      </el-main>
    </el-container>

    <!-- 修改密码对话框 -->
    <el-dialog title="修改密码" :visible.sync="dialogPasswordVisible" width="400px">
      <el-form :model="passwordForm" :rules="passwordRules" ref="passwordForm" label-width="80px">
        <el-form-item label="旧密码" prop="oldPassword">
          <el-input v-model="passwordForm.oldPassword" type="password" show-password></el-input>
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input v-model="passwordForm.newPassword" type="password" show-password></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="passwordForm.confirmPassword" type="password" show-password></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogPasswordVisible = false">取消</el-button>
        <el-button type="primary" @click="updatePassword">确认</el-button>
      </div>
    </el-dialog>
  </el-container>
</template>

<script>
import request from '../utils/request'

export default {
  name: 'Layout',
  data() {
    const validateConfirm = (rule, value, callback) => {
      if (value !== this.passwordForm.newPassword) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    }
    return {
      isCollapse: false,
      dialogPasswordVisible: false,
      passwordForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      passwordRules: {
        oldPassword: [{ required: true, message: '请输入旧密码', trigger: 'blur' }],
        newPassword: [{ required: true, message: '请输入新密码', trigger: 'blur' }],
        confirmPassword: [
          { required: true, message: '请确认新密码', trigger: 'blur' },
          { validator: validateConfirm, trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    currentRoute() {
      return this.$route.path
    },
    pageTitle() {
      return this.$route.meta.title || '多媒体教室管理系统'
    },
    userType() {
      return this.$store.state.userType
    },
    username() {
      return this.$store.state.username
    },
    realName() {
      return this.$store.state.realName
    },
    isDark() {
      return this.$store.state.theme === 'dark'
    }
  },
  methods: {
    handleCommand(command) {
      if (command === 'logout') {
        this.$confirm('确认退出登录？', '提示').then(() => {
          this.$store.commit('logout')
          this.$router.push('/login')
          this.$message.success('已退出登录')
        }).catch(() => {})
      } else if (command === 'password') {
        this.passwordForm = { oldPassword: '', newPassword: '', confirmPassword: '' }
        this.dialogPasswordVisible = true
      }
    },
    async updatePassword() {
      const valid = await this.$refs.passwordForm.validate().catch(() => false)
      if (!valid) return
      try {
        await request.put('/' + this.userType + '/password', {
          oldPassword: this.passwordForm.oldPassword,
          newPassword: this.passwordForm.newPassword
        })
        this.$message.success('密码修改成功')
        this.dialogPasswordVisible = false
      } catch (e) {
        // error handled by interceptor
      }
    }
  }
}
</script>

<style scoped>
/* ===== 布局容器 ===== */
.layout-container {
  height: 100vh;
  background: var(--bg-primary);
  transition: background 0.3s ease;
}

/* ===== 侧边栏 ===== */
.layout-aside {
  background: var(--bg-sidebar) !important;
  backdrop-filter: blur(20px) saturate(160%);
  -webkit-backdrop-filter: blur(20px) saturate(160%);
  border-right: 1px solid rgba(255, 255, 255, 0.08);
  transition: width 0.3s ease;
  overflow: hidden;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  transition: all 0.3s ease;
}
.logo:hover {
  background: rgba(255, 255, 255, 0.05);
}
.logo-img {
  width: 28px;
  height: 28px;
  margin-right: 8px;
}
.logo-text {
  color: #fff;
  font-size: 16px;
  font-weight: bold;
  white-space: nowrap;
}

/* 侧边栏菜单 */
.layout-menu {
  border-right: none !important;
  background: transparent !important;
  overflow-y: auto;
  overflow-x: hidden;
}
.layout-menu .el-menu-item {
  color: var(--text-sidebar) !important;
  transition: all 0.3s ease;
}
.layout-menu .el-menu-item:hover,
.layout-menu .el-menu-item:focus {
  background-color: var(--bg-sidebar-hover) !important;
  color: #fff !important;
}
.layout-menu .el-menu-item.is-active {
  color: var(--text-sidebar-active) !important;
  background: var(--bg-sidebar-hover) !important;
  border-right: 3px solid var(--accent-color);
}
.layout-menu .el-submenu__title {
  color: var(--text-sidebar) !important;
  transition: all 0.3s ease;
}
.layout-menu .el-submenu__title:hover {
  background-color: var(--bg-sidebar-hover) !important;
  color: #fff !important;
}
.layout-menu .el-submenu .el-menu {
  background: rgba(0, 0, 0, 0.15) !important;
}
.layout-menu .el-submenu .el-menu-item {
  color: var(--text-sidebar) !important;
  padding-left: 56px !important;
}
.layout-menu .el-submenu .el-menu-item:hover {
  background: rgba(255, 255, 255, 0.08) !important;
  color: #fff !important;
}
.layout-menu .el-submenu .el-menu-item.is-active {
  color: var(--text-sidebar-active) !important;
}

/* ===== 顶部栏 ===== */
.layout-header {
  background: var(--bg-header) !important;
  backdrop-filter: blur(18px) saturate(160%);
  -webkit-backdrop-filter: blur(18px) saturate(160%);
  border-bottom: 1px solid var(--border-color) !important;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 60px;
  padding: 0 20px;
  transition: all 0.3s ease;
}

.header-left {
  display: flex;
  align-items: center;
}
.collapse-btn {
  font-size: 20px;
  color: var(--text-secondary) !important;
  transition: color 0.3s ease;
}
.collapse-btn:hover {
  color: var(--accent-color) !important;
}
.header-title {
  margin-left: 15px;
  font-size: 14px;
  color: var(--text-secondary);
  transition: color 0.3s ease;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 8px;
}

/* 主题切换按钮 */
.theme-toggle-btn {
  font-size: 20px;
  color: var(--text-secondary) !important;
  padding: 6px 8px;
  border-radius: 8px;
  transition: all 0.3s ease;
}
.theme-toggle-btn:hover {
  color: var(--accent-color) !important;
  background: var(--accent-bg) !important;
}

/* 用户信息 */
.el-dropdown-link {
  cursor: pointer;
  display: flex;
  align-items: center;
  color: var(--text-regular);
  transition: color 0.3s ease;
}
.user-avatar {
  vertical-align: middle;
  background: var(--accent-color) !important;
}
.user-name {
  margin: 0 8px;
  vertical-align: middle;
  color: var(--text-regular);
  transition: color 0.3s ease;
}

/* ===== 主内容区 ===== */
.layout-main {
  background: transparent !important;
  overflow-y: auto;
  padding: 20px;
  transition: background 0.3s ease;
}
</style>
