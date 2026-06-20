<template>
  <aside class="sidebar">
    <!-- 个人简介 -->
    <div class="sidebar-card">
      <div class="avatar">
        <el-avatar :size="64" :src="appStore.siteInfo?.avatar">
          {{ appStore.siteInfo?.nickname?.charAt(0) || '博' }}
        </el-avatar>
      </div>
      <h3 class="nickname">{{ appStore.siteInfo?.nickname || '博主' }}</h3>
      <p class="bio">{{ appStore.siteInfo?.bio || '记录技术与生活' }}</p>
    </div>

    <!-- 热门文章 -->
    <div class="sidebar-card" v-if="appStore.hotArticles.length">
      <h4 class="sidebar-title">热门文章</h4>
      <div class="hot-list">
        <div v-for="(item, i) in appStore.hotArticles" :key="item.id" class="hot-item">
          <span class="hot-rank" :class="{ top: i < 3 }">{{ i + 1 }}</span>
          <router-link :to="`/article/${item.id}`" class="hot-title">{{ item.title }}</router-link>
        </div>
      </div>
    </div>

    <!-- 分类统计 -->
    <div class="sidebar-card" v-if="appStore.categoryStats.length">
      <h4 class="sidebar-title">分类</h4>
      <div class="cat-list">
        <div v-for="cat in appStore.categoryStats" :key="cat.id" class="cat-item">
          <router-link :to="`/search?categoryId=${cat.id}`">{{ cat.name }}</router-link>
          <span class="cat-count">{{ cat.count }}</span>
        </div>
      </div>
    </div>

    <!-- 标签云 -->
    <div class="sidebar-card" v-if="appStore.tags.length">
      <h4 class="sidebar-title">标签</h4>
      <div class="tag-cloud">
        <router-link
          v-for="tag in appStore.tags"
          :key="tag.id"
          :to="`/search?tagId=${tag.id}`"
          class="tag-item"
          :style="{ fontSize: `${12 + tag.weight * 2}px` }"
        >{{ tag.name }}</router-link>
      </div>
    </div>
  </aside>
</template>

<script setup>
import { onMounted } from 'vue'
import { useAppStore } from '../stores/app'

const appStore = useAppStore()

onMounted(() => {
  if (!appStore.hotArticles.length) {
    appStore.fetchSidebarData()
  }
})
</script>

<style scoped>
.sidebar {
  width: 280px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.sidebar-card {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: var(--card-padding);
}
.avatar {
  text-align: center;
  margin-bottom: 12px;
}
.nickname {
  text-align: center;
  font-size: 16px;
  margin-bottom: 4px;
}
.bio {
  text-align: center;
  color: var(--text-secondary);
  font-size: 13px;
}
.sidebar-title {
  font-size: 14px;
  color: var(--text-secondary);
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid var(--border-color);
}
.hot-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.hot-item {
  display: flex;
  align-items: center;
  gap: 8px;
}
.hot-rank {
  width: 20px;
  height: 20px;
  border-radius: 4px;
  background: var(--bg-color);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  color: var(--text-secondary);
  flex-shrink: 0;
}
.hot-rank.top {
  background: var(--theme-color);
  color: #fff;
}
.hot-title {
  font-size: 13px;
  color: var(--text-primary);
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.cat-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.cat-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.cat-item a {
  color: var(--text-primary);
  font-size: 14px;
}
.cat-count {
  color: var(--text-secondary);
  font-size: 12px;
}
.tag-cloud {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}
.tag-item {
  display: inline-block;
  padding: 2px 10px;
  background: var(--tag-bg);
  color: var(--theme-color);
  border-radius: 4px;
}
</style>
