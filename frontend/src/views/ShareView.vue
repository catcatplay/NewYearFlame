<template>
  <div class="page">
    <FireworksCanvas />
    <main class="card">
      <p class="tag">你的专属祝福</p>
      <h1>新年祝福</h1>
      <p class="content">{{ content }}</p>
      <div class="actions">
        <router-link to="/">我也要制作一条</router-link>
      </div>
    </main>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import FireworksCanvas from '../components/FireworksCanvas.vue';

const route = useRoute();
const content = ref('祝福加载中...');

onMounted(async () => {
  const res = await fetch(`/api/blessing/${route.params.id}`);
  if (!res.ok) {
    content.value = '祝福不存在或已失效。';
    return;
  }
  const data = await res.json();
  content.value = data.content;
});
</script>

<style scoped>
.page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 48px 24px;
  position: relative;
}

.card {
  position: relative;
  z-index: 1;
  max-width: 640px;
  width: 100%;
  padding: 40px 48px;
  background: rgba(255, 246, 224, 0.92);
  border-radius: 28px;
  border: 1px solid rgba(255, 224, 138, 0.6);
  box-shadow: 0 30px 80px rgba(80, 10, 10, 0.35);
  text-align: center;
}

.tag {
  display: inline-block;
  padding: 6px 14px;
  background: linear-gradient(90deg, #ffd98b, #f5c64b);
  color: #6a0b0b;
  border-radius: 999px;
  font-size: 14px;
  margin: 0 0 16px;
}

h1 {
  margin: 0 0 16px;
  font-size: 32px;
  color: #800000;
}

.content {
  font-size: 20px;
  color: #6a0b0b;
  line-height: 1.7;
  margin: 0 0 24px;
}

.actions a {
  display: inline-block;
  padding: 10px 20px;
  border-radius: 999px;
  background: #c41e3a;
  color: #fff;
  text-decoration: none;
}
</style>
