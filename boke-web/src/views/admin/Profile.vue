<template>
  <div class="profile" v-loading="loading">
    <el-tabs v-model="activeTab">
      <el-tab-pane label="个人信息" name="info">
        <el-form :model="infoForm" label-width="100px" style="max-width:500px">
          <el-form-item label="昵称">
            <el-input v-model="infoForm.nickname" />
          </el-form-item>
          <el-form-item label="个人简介">
            <el-input v-model="infoForm.bio" type="textarea" :rows="3" />
          </el-form-item>
          <el-form-item label="头像">
            <div class="avatar-upload">
              <el-avatar :size="64" :src="infoForm.avatar" v-if="infoForm.avatar" />
              <el-upload
                :show-file-list="false"
                :http-request="uploadAvatar"
                accept="image/*"
              >
                <el-button size="small">选择图片</el-button>
              </el-upload>
            </div>
            <el-input v-model="infoForm.avatar" placeholder="或输入图片 URL" style="margin-top:8px" />
          </el-form-item>
          <el-form-item label="站点名称">
            <el-input v-model="infoForm.siteName" />
          </el-form-item>
          <el-form-item label="站点简介">
            <el-input v-model="infoForm.siteIntro" type="textarea" :rows="2" />
          </el-form-item>
          <el-form-item label="建站时间">
            <el-date-picker v-model="infoForm.siteCreateTime" type="date" value-format="YYYY-MM-DD" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="saveInfo" :loading="saving">保存</el-button>
          </el-form-item>
        </el-form>
      </el-tab-pane>
      <el-tab-pane label="修改密码" name="password">
        <el-form :model="pwdForm" label-width="100px" style="max-width:400px">
          <el-form-item label="原密码">
            <el-input v-model="pwdForm.oldPwd" type="password" show-password />
          </el-form-item>
          <el-form-item label="新密码">
            <el-input v-model="pwdForm.newPwd" type="password" show-password />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="savePassword" :loading="saving">修改</el-button>
          </el-form-item>
        </el-form>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '../../stores/user'
import { updatePassword, uploadImage } from '../../api/article'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()
const loading = ref(false)
const saving = ref(false)
const activeTab = ref('info')

const infoForm = reactive({
  nickname: '',
  bio: '',
  avatar: '',
  siteName: '',
  siteIntro: '',
  siteCreateTime: ''
})

const pwdForm = reactive({
  oldPwd: '',
  newPwd: ''
})

onMounted(async () => {
  loading.value = true
  try {
    await userStore.fetchUserInfo()
    const info = userStore.userInfo
    if (info) {
      Object.assign(infoForm, {
        nickname: info.nickname || '',
        bio: info.bio || '',
        avatar: info.avatar || '',
        siteName: info.siteName || '',
        siteIntro: info.siteIntro || '',
        siteCreateTime: info.siteCreateTime || ''
      })
    }
  } finally {
    loading.value = false
  }
})

async function saveInfo() {
  saving.value = true
  try {
    await userStore.updateUserInfo(infoForm)
  } finally {
    saving.value = false
  }
}

async function uploadAvatar(options) {
  try {
    const res = await uploadImage(options.file)
    infoForm.avatar = res.data
    ElMessage.success('头像已上传')
  } catch {
    // handled by interceptor
  }
}

async function savePassword() {
  if (!pwdForm.oldPwd || !pwdForm.newPwd) {
    ElMessage.warning('请填写完整')
    return
  }
  saving.value = true
  try {
    await updatePassword(pwdForm)
    ElMessage.success('密码已修改')
    pwdForm.oldPwd = ''
    pwdForm.newPwd = ''
  } finally {
    saving.value = false
  }
}
</script>

<style scoped>
.avatar-upload {
  display: flex;
  align-items: center;
  gap: 12px;
}
</style>
