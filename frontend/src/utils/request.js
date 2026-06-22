import axios from 'axios'
import { Message } from 'element-ui'
import router from '../router'

// 创建axios实例
const request = axios.create({
  baseURL: '/api',
  timeout: 30000,
  headers: {
    'Content-Type': 'application/json;charset=UTF-8'
  }
})

// 请求拦截器——自动添加JWT令牌
request.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器——统一处理错误
request.interceptors.response.use(
  response => {
    const res = response.data
    // 业务状态码非200则为失败
    if (res.code !== 200) {
      Message.error(res.msg || '请求失败')
      // 401未授权，跳转登录页
      if (res.code === 401) {
        localStorage.removeItem('token')
        localStorage.removeItem('userType')
        localStorage.removeItem('username')
        router.push('/login')
      }
      return Promise.reject(new Error(res.msg || '请求失败'))
    }
    return res
  },
  error => {
    // HTTP状态码处理
    if (error.response) {
      const status = error.response.status
      if (status === 401) {
        localStorage.removeItem('token')
        localStorage.removeItem('userType')
        localStorage.removeItem('username')
        router.push('/login')
        Message.error('登录已过期，请重新登录')
      } else if (status === 403) {
        Message.error('无权限访问')
      } else if (status === 500) {
        Message.error('服务器错误')
      } else {
        Message.error('请求失败')
      }
    } else {
      Message.error('网络连接失败，请检查网络')
    }
    return Promise.reject(error)
  }
)

export default request
