<template>
  <div class="empty-state">
    <el-icon :size="48" color="#dcdfe6"><FolderDelete /></el-icon>
    <p>{{ text || '暂无内容' }}</p>
  </div>
</template>

<script setup>
defineProps({
  text: { type: String, default: '' }
})
</script>

<style scoped>
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: var(--text-secondary);
}
.empty-state p {
  margin-top: 12px;
  font-size: 14px;
}
</style>
