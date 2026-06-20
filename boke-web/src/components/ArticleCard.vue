<template>
  <article class="article-card">
    <div class="card-body">
      <h2 class="card-title">
        <router-link :to="`/article/${article.id}`">{{ article.title }}</router-link>
      </h2>
      <div class="card-meta">
        <span v-if="article.createTime">{{ formatDate(article.createTime) }}</span>
        <span v-if="article.categoryName">{{ article.categoryName }}</span>
        <span>{{ article.viewCount || 0 }} 阅读</span>
      </div>
      <p class="card-summary">{{ article.summary || '' }}</p>
    </div>
  </article>
</template>

<script setup>
import { formatDate } from '../utils/helpers'

defineProps({
  article: { type: Object, required: true }
})
</script>

<style scoped>
.article-card {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: var(--card-padding);
  transition: box-shadow 0.2s;
}
.article-card:hover {
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}
.card-title {
  font-size: 20px;
  margin-bottom: 8px;
}
.card-title a {
  color: var(--text-primary);
}
.card-title a:hover {
  color: var(--theme-color);
}
.card-meta {
  color: var(--text-secondary);
  font-size: 13px;
  display: flex;
  gap: 16px;
  margin-bottom: 12px;
}
.card-summary {
  color: var(--text-secondary);
  font-size: 14px;
  line-height: 1.7;
}
</style>
