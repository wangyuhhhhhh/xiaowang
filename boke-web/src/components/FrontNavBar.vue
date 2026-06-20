<template>
  <nav class="navbar">
    <div class="nav-inner">
      <router-link to="/" class="logo">{{ siteInfo?.siteName || '简约博客' }}</router-link>
      <div class="nav-links">
        <router-link to="/">首页</router-link>
        <router-link to="/category">分类</router-link>
        <router-link to="/tag">标签</router-link>
        <router-link to="/about">关于</router-link>
      </div>
      <router-link to="/admin/login" class="login-btn" v-if="!hasToken">
        <el-icon><User /></el-icon> 登录
      </router-link>
      <router-link to="/admin/dashboard" class="login-btn" v-else>
        <el-icon><Setting /></el-icon> 管理
      </router-link>
      <div class="nav-search">
        <el-input
          v-model="keyword"
          placeholder="搜索文章..."
          size="small"
          clearable
          @keyup.enter="doSearch"
        >
          <template #suffix>
            <el-icon @click="doSearch"><Search /></el-icon>
          </template>
        </el-input>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAppStore } from '../stores/app'

const router = useRouter()
const appStore = useAppStore()
const keyword = ref('')
const siteInfo = ref(null)
const hasToken = computed(() => !!localStorage.getItem('token'))

onMounted(async () => {
  if (!appStore.siteInfo) {
    await appStore.fetchSiteInfo()
  }
  siteInfo.value = appStore.siteInfo
})

function doSearch() {
  if (keyword.value.trim()) {
    router.push({ path: '/search', query: { q: keyword.value.trim() } })
  }
}
</script>

<style scoped>
.navbar {
  background: var(--card-bg);
  border-bottom: 1px solid var(--border-color);
  position: sticky;
  top: 0;
  z-index: 100;
}
.nav-inner {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 var(--page-padding);
  height: 60px;
  display: flex;
  align-items: center;
  gap: 32px;
}
.logo {
  font-size: 20px;
  font-weight: 700;
  color: var(--text-primary);
  white-space: nowrap;
}
.nav-links {
  display: flex;
  gap: 24px;
  flex: 1;
}
.nav-links a {
  color: var(--text-secondary);
  font-size: 15px;
  transition: color 0.2s;
}
.nav-links a:hover,
.nav-links a.router-link-active {
  color: var(--theme-color);
}
.nav-search {
  width: 200px;
}
.login-btn {
  color: var(--text-secondary);
  font-size: 14px;
  display: flex;
  align-items: center;
  gap: 4px;
  white-space: nowrap;
}
.login-btn:hover {
  color: var(--theme-color);
}
</style>
