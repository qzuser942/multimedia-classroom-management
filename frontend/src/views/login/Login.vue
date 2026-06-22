<template>
  <div class="login-container">
    <!-- 背景装饰 -->
    <div class="bg-decoration">
      <div class="bg-circle circle-1"></div>
      <div class="bg-circle circle-2"></div>
      <div class="bg-circle circle-3"></div>
    </div>

    <div class="login-card">
      <div class="login-header">
        <div class="login-icon">
          <i class="el-icon-s-management"></i>
        </div>
        <h2>多媒体教室管理系统</h2>
        <p>Multimedia Classroom Management System</p>
      </div>
      <el-form :model="loginForm" :rules="loginRules" ref="loginForm" label-width="0">
        <el-form-item prop="username">
          <el-input v-model="loginForm.username" placeholder="请输入用户名" prefix-icon="el-icon-user" size="large"></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" size="large" show-password></el-input>
        </el-form-item>
        <el-form-item prop="userType">
          <el-radio-group v-model="loginForm.userType" class="login-radio-group">
            <el-radio-button label="admin">管理员</el-radio-button>
            <el-radio-button label="teacher">任课教师</el-radio-button>
            <el-radio-button label="club">学生社团</el-radio-button>
            <el-radio-button label="class">学生班级</el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" :loading="loading" class="login-btn" size="large">登 录</el-button>
        </el-form-item>
      </el-form>
      <div class="login-footer">
        <p class="footer-tip">默认密码: 123456</p>
        <p class="footer-accounts">
          管理员: admin001<br>
          教师: T2020001 / T2020002 / T2020003<br>
          社团: CLUB001 / CLUB002 / CLUB003<br>
          班级: CS2401 / CS2402 / MATH2401
        </p>
      </div>
    </div>
  </div>
</template>

<script>
import request from '../../utils/request'

export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        username: 'admin001',
        password: '123456',
        userType: 'admin'
      },
      loginRules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        userType: [{ required: true, message: '请选择用户类型', trigger: 'change' }]
      },
      loading: false
    }
  },
  methods: {
    async handleLogin() {
      const valid = await this.$refs.loginForm.validate().catch(() => false)
      if (!valid) return
      this.loading = true
      try {
        const res = await request.post('/auth/login', this.loginForm)
        this.$store.commit('setLoginInfo', {
          token: res.data.token,
          userType: res.data.userType,
          username: res.data.username,
          realName: res.data.realName
        })
        this.$message.success('登录成功！')
        this.$router.push('/dashboard')
      } catch (e) {
        // error handled by interceptor
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
/* ===== 登录容器 ===== */
.login-container {
  height: 100vh;
  background: var(--login-gradient);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
  transition: background 0.5s ease;
}

/* 背景装饰圆 */
.bg-decoration {
  position: absolute;
  inset: 0;
  pointer-events: none;
}
.bg-circle {
  position: absolute;
  border-radius: 50%;
  opacity: 0.12;
}
.circle-1 {
  width: 400px;
  height: 400px;
  background: #fff;
  top: -100px;
  right: -80px;
}
.circle-2 {
  width: 300px;
  height: 300px;
  background: #fff;
  bottom: -60px;
  left: -60px;
}
.circle-3 {
  width: 200px;
  height: 200px;
  background: #fff;
  top: 40%;
  left: 60%;
}

/* ===== 毛玻璃登录卡片 ===== */
.login-card {
  width: 420px;
  background: rgba(255, 255, 255, 0.18);
  backdrop-filter: blur(24px) saturate(160%);
  -webkit-backdrop-filter: blur(24px) saturate(160%);
  border: 1px solid rgba(255, 255, 255, 0.25);
  border-radius: 20px;
  padding: 40px;
  box-shadow: 0 8px 40px rgba(0, 0, 0, 0.15), 0 0 0 0.5px rgba(255, 255, 255, 0.1) inset;
  position: relative;
  z-index: 1;
  transition: all 0.3s ease;
}
.login-card:hover {
  box-shadow: 0 12px 48px rgba(0, 0, 0, 0.25), 0 0 0 0.5px rgba(255, 255, 255, 0.15) inset;
  transform: translateY(-2px);
}

/* ===== 登录头部 ===== */
.login-header {
  text-align: center;
  margin-bottom: 30px;
}
.login-icon {
  width: 56px;
  height: 56px;
  margin: 0 auto 16px;
  background: rgba(255, 255, 255, 0.25);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: #fff;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
}
.login-header h2 {
  font-size: 22px;
  color: #fff;
  margin-bottom: 8px;
  font-weight: 700;
  letter-spacing: 1px;
}
.login-header p {
  font-size: 12px;
  color: rgba(255, 255, 255, 0.7);
  letter-spacing: 0.5px;
}

/* ===== 用户类型选择 ===== */
.login-radio-group {
  width: 100%;
  display: flex;
}
.login-radio-group .el-radio-button {
  flex: 1;
}
.login-radio-group .el-radio-button__inner {
  background: rgba(255, 255, 255, 0.12) !important;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border-color: rgba(255, 255, 255, 0.18) !important;
  color: rgba(255, 255, 255, 0.75) !important;
  font-size: 12px;
  transition: all 0.3s ease;
}
.login-radio-group .el-radio-button__inner:hover {
  background: rgba(255, 255, 255, 0.22) !important;
  color: #fff !important;
}
.login-radio-group .el-radio-button.is-active .el-radio-button__inner {
  background: rgba(255, 255, 255, 0.3) !important;
  color: #fff !important;
  border-color: rgba(255, 255, 255, 0.4) !important;
  font-weight: 600;
}

/* ===== 登录按钮 ===== */
.login-btn {
  width: 100%;
  border-radius: 10px !important;
  background: rgba(255, 255, 255, 0.25) !important;
  border: 1px solid rgba(255, 255, 255, 0.3) !important;
  color: #fff !important;
  font-weight: 600;
  font-size: 15px;
  letter-spacing: 2px;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  transition: all 0.3s ease;
}
.login-btn:hover {
  background: rgba(255, 255, 255, 0.35) !important;
  border-color: rgba(255, 255, 255, 0.45) !important;
  transform: translateY(-1px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.2);
}

/* ===== 登录页脚 ===== */
.login-footer {
  text-align: center;
  margin-top: 8px;
}
.footer-tip {
  color: rgba(255, 255, 255, 0.65);
  font-size: 13px;
}
.footer-accounts {
  font-size: 11px;
  color: rgba(255, 255, 255, 0.5);
  margin-top: 8px;
  line-height: 1.8;
}
</style>
