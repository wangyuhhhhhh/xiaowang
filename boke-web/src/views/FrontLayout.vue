<template>
  <div class="front-layout">
    <FrontNavBar />
    <div class="main-wrap">
      <main class="content">
        <router-view />
      </main>
      <Sidebar />
    </div>
  </div>
</template>

<script setup>
import FrontNavBar from '../components/FrontNavBar.vue'
import Sidebar from '../components/Sidebar.vue'
</script>

<style scoped>
.front-layout {
  min-height: 100vh;
}
.main-wrap {
  max-width: 1200px;
  margin: 20px auto;
  padding: 0 var(--page-padding);
  display: flex;
  gap: 20px;
  align-items: flex-start;
}
.content {
  flex: 1;
  min-width: 0;
}
@media (max-width: 768px) {
  .main-wrap {
    flex-direction: column;
  }
}
</style>
