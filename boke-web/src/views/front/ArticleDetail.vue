<template>
  <div class="article-detail" v-loading="loading">
    <template v-if="article">
      <div class="detail-header">
        <h1>{{ article.title }}</h1>
        <div class="detail-meta">
          <span>{{ formatDate(article.createTime) }}</span>
          <span>{{ article.viewCount || 0 }} 阅读</span>
        </div>
      </div>
      <div class="detail-content" v-html="renderedContent"></div>
      <div class="detail-nav">
        <router-link v-if="prev" :to="`/article/${prev.id}`" class="nav-prev">
          ← {{ prev.title }}
        </router-link>
        <router-link v-if="next" :to="`/article/${next.id}`" class="nav-next">
          {{ next.title }} →
        </router-link>
      </div>
    </template>
    <EmptyState v-else-if="!loading" text="文章不存在" />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import MarkdownIt from 'markdown-it'
import { getArticleDetail } from '../../api/article'
import { formatDate } from '../../utils/helpers'
import EmptyState from '../../components/EmptyState.vue'

const md = new MarkdownIt({
  html: true,
  breaks: true,
  linkify: true,
  typographer: true
})

const route = useRoute()
const loading = ref(false)
const article = ref(null)
const prev = ref(null)
const next = ref(null)

const renderedContent = computed(() => {
  if (!article.value?.content) return ''
  return md.render(article.value.content)
})

async function loadDetail() {
  loading.value = true
  try {
    const res = await getArticleDetail(route.params.id)
    article.value = res.data.article
    prev.value = res.data.prev
    next.value = res.data.next
  } catch {
    article.value = null
  } finally {
    loading.value = false
  }
}

onMounted(() => loadDetail())
watch(() => route.params.id, loadDetail)
</script>

<style scoped>
.article-detail {
  background: var(--card-bg);
  border-radius: var(--card-radius);
  padding: var(--card-padding);
}
.detail-header {
  margin-bottom: 24px;
}
.detail-header h1 {
  font-size: 26px;
  margin-bottom: 12px;
}
.detail-meta {
  color: var(--text-secondary);
  font-size: 13px;
  display: flex;
  gap: 16px;
}
.detail-content {
  max-width: 800px;
  line-height: 1.8;
  font-size: 15px;
}
.detail-content img {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  margin: 16px 0;
  display: block;
}
.detail-content h2 { font-size: 22px; margin: 28px 0 12px; }
.detail-content h3 { font-size: 18px; margin: 24px 0 10px; }
.detail-content p { margin-bottom: 16px; }
.detail-content code {
  background: #f6f8fa;
  padding: 2px 6px;
  border-radius: 4px;
  font-size: 14px;
}
.detail-content pre {
  background: #f6f8fa;
  padding: 16px;
  border-radius: 8px;
  overflow-x: auto;
  margin-bottom: 16px;
}
.detail-content pre code {
  background: none;
  padding: 0;
}
.detail-content blockquote {
  border-left: 4px solid var(--theme-color);
  padding-left: 16px;
  color: var(--text-secondary);
  margin-bottom: 16px;
}
.detail-content table {
  width: 100%;
  border-collapse: collapse;
  margin-bottom: 16px;
}
.detail-content th, .detail-content td {
  border: 1px solid var(--border-color);
  padding: 8px 12px;
  text-align: left;
}
.detail-content th {
  background: var(--bg-color);
}
.detail-nav {
  margin-top: 32px;
  padding-top: 20px;
  border-top: 1px solid var(--border-color);
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}
</style>
