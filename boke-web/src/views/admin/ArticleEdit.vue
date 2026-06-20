<template>
  <div class="article-edit" v-loading="saving">
    <div class="edit-toolbar">
      <el-input v-model="form.title" placeholder="请输入文章标题..." size="large" class="title-input" />
      <div class="edit-actions">
        <el-select v-model="form.categoryId" placeholder="选择分类" clearable style="width:140px">
          <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
        </el-select>
        <el-select v-model="form.tagIds" placeholder="选择标签" multiple collapse-tags style="width:180px">
          <el-option v-for="t in tags" :key="t.id" :label="t.name" :value="t.id" />
        </el-select>
        <el-button :type="form.status === 1 ? 'success' : 'default'" @click="save(1)">
          {{ isEdit ? '更新发布' : '发布' }}
        </el-button>
        <el-button @click="save(0)">保存草稿</el-button>
      </div>
    </div>
    <div class="edit-content">
      <md-editor
        v-model="form.content"
        :theme="'light'"
        language="zh-CN"
        :on-upload-img="handleUploadImg"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getAdminArticleDetail, createArticle, updateArticle, getAdminCategoryList, getAdminTagList, uploadImage } from '../../api/article'
import { ElMessage } from 'element-plus'
import { MdEditor } from 'md-editor-v3'
import 'md-editor-v3/lib/style.css'

const route = useRoute()
const router = useRouter()
const isEdit = !!route.params.id
const saving = ref(false)
const categories = ref([])
const tags = ref([])

const emptyForm = () => ({
  title: '',
  content: '',
  summary: '',
  categoryId: null,
  tagIds: [],
  status: 0
})

const form = reactive(emptyForm())

async function loadDeps() {
  const [catRes, tagRes] = await Promise.all([
    getAdminCategoryList(),
    getAdminTagList()
  ])
  categories.value = catRes.data || []
  tags.value = tagRes.data || []
}

async function loadArticle() {
  if (!isEdit) return
  saving.value = true
  try {
    const res = await getAdminArticleDetail(route.params.id)
    Object.assign(form, res.data)
  } finally {
    saving.value = false
  }
}

async function save(status) {
  form.status = status
  if (!form.title.trim()) {
    ElMessage.warning('请输入标题')
    return
  }
  if (!form.summary && form.content) {
    const plain = form.content.replace(/[#*>`~\[\]()_\-|]/g, '').replace(/\s+/g, ' ').trim()
    form.summary = plain.substring(0, 200)
  }
  saving.value = true
  try {
    if (isEdit) {
      await updateArticle(route.params.id, form)
      ElMessage.success('已更新')
    } else {
      const res = await createArticle(form)
      ElMessage.success('已发布')
      Object.assign(form, emptyForm())
      router.replace(`/admin/article/edit/${res.data}`)
    }
  } finally {
    saving.value = false
  }
}

async function handleUploadImg(files, callback) {
  const res = await Promise.all(
    Array.from(files).map(file => uploadImage(file))
  )
  callback(res.map(r => r.data))
}

onMounted(() => {
  loadDeps()
  loadArticle()
})
</script>

<style scoped>
.edit-toolbar {
  background: var(--card-bg);
  padding: 16px;
  border-radius: var(--card-radius);
  margin-bottom: 16px;
}
.title-input {
  margin-bottom: 12px;
}
.title-input :deep(input) {
  font-size: 20px;
  font-weight: 600;
  border: none;
}
.edit-actions {
  display: flex;
  gap: 12px;
  align-items: center;
}
.edit-content {
  background: var(--card-bg);
  border-radius: var(--card-radius);
}
</style>
