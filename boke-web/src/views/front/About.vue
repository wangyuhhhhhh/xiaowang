<template>
  <div class="about-page">
    <div class="about-card">
      <el-avatar :size="80" :src="siteInfo?.avatar" style="display: block; margin: 0 auto 16px;">
        {{ siteInfo?.nickname?.charAt(0) || '博' }}
      </el-avatar>
      <h2>{{ siteInfo?.nickname || '博主' }}</h2>
      <p class="about-bio">{{ siteInfo?.bio || '记录技术与生活' }}</p>
      <div class="about-desc">
        <p>这是一个使用 SpringBoot + Vue3 构建的个人博客系统。</p>
        <p>专注于技术分享和生活记录，追求简约优雅的阅读体验。</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getSiteInfo } from '../../api/article'

const siteInfo = ref(null)

onMounted(async () => {
  try {
    const res = await getSiteInfo()
    siteInfo.value = res.data
  } catch {}
})
</script>

<style scoped>
.about-card {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: 40px var(--card-padding);
  text-align: center;
}
.about-card h2 {
  font-size: 22px;
  margin-bottom: 8px;
}
.about-bio {
  color: var(--text-secondary);
  margin-bottom: 24px;
}
.about-desc {
  max-width: 500px;
  margin: 0 auto;
  color: var(--text-secondary);
  font-size: 14px;
  line-height: 2;
}
</style>
