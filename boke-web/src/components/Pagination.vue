<template>
  <div class="pagination-wrap" v-if="total > 0">
    <el-pagination
      background
      layout="prev, pager, next"
      :total="total"
      :page-size="size"
      :current-page="page"
      @current-change="$emit('change', $event)"
    />
  </div>
</template>

<script setup>
defineProps({
  total: { type: Number, default: 0 },
  page: { type: Number, default: 1 },
  size: { type: Number, default: 10 }
})
defineEmits(['change'])
</script>

<style scoped>
.pagination-wrap {
  display: flex;
  justify-content: center;
  padding: 20px 0;
}
</style>
