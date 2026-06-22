import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    token: localStorage.getItem('token') || '',
    userType: localStorage.getItem('userType') || '',
    username: localStorage.getItem('username') || '',
    realName: localStorage.getItem('realName') || '',
    theme: localStorage.getItem('theme') || 'light'
  },
  mutations: {
    setLoginInfo(state, payload) {
      state.token = payload.token
      state.userType = payload.userType
      state.username = payload.username
      state.realName = payload.realName
      localStorage.setItem('token', payload.token)
      localStorage.setItem('userType', payload.userType)
      localStorage.setItem('username', payload.username)
      localStorage.setItem('realName', payload.realName)
    },
    logout(state) {
      state.token = ''
      state.userType = ''
      state.username = ''
      state.realName = ''
      localStorage.removeItem('token')
      localStorage.removeItem('userType')
      localStorage.removeItem('username')
      localStorage.removeItem('realName')
    },
    toggleTheme(state) {
      state.theme = state.theme === 'light' ? 'dark' : 'light'
      localStorage.setItem('theme', state.theme)
    }
  },
  getters: {
    isLoggedIn: state => !!state.token,
    isAdmin: state => state.userType === 'admin',
    isTeacher: state => state.userType === 'teacher',
    isClub: state => state.userType === 'club',
    isClass: state => state.userType === 'class',
    isDark: state => state.theme === 'dark'
  }
})
