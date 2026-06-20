import { defineStore } from 'pinia'
import { loginApi, logoutApi, getUserInfo, updateUserInfo as updateUserInfoApi } from '../api/article'
import { ElMessage } from 'element-plus'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: localStorage.getItem('token') || null,
    userInfo: null,
    isLoggedIn: !!localStorage.getItem('token')
  }),
  actions: {
    async login(credentials) {
      const res = await loginApi(credentials)
      this.token = res.data.token
      this.userInfo = res.data.userInfo
      this.isLoggedIn = true
      localStorage.setItem('token', this.token)
    },
    async logout() {
      try {
        await logoutApi()
      } catch (e) { /* ignore */ }
      this.token = null
      this.userInfo = null
      this.isLoggedIn = false
      localStorage.removeItem('token')
    },
    async fetchUserInfo() {
      const res = await getUserInfo()
      this.userInfo = res.data
    },
    async updateUserInfo(data) {
      await updateUserInfoApi(data)
      await this.fetchUserInfo()
      ElMessage.success('保存成功')
    }
  }
})
