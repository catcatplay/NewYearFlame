<template>
  <div class="page">
    <FireworksCanvas />
    <main class="card">
      <p class="tag">新春限定 · 红金祝福</p>
      <h1>新年祝福生成</h1>
      <p class="subtitle">输入你的名字和祝福对象，生成独一无二的春节祝福语。</p>

      <form class="form" @submit.prevent="handleCreate">
        <label>
          你的名字
          <input v-model="name" type="text" placeholder="例如：张三" />
        </label>
        <label>
          祝福对象
          <input v-model="target" type="text" placeholder="例如：朋友" />
        </label>
        <div class="mode">
          <label class="radio">
            <input v-model="mode" type="radio" value="template" />
            使用模板生成
          </label>
          <label class="radio">
            <input v-model="mode" type="radio" value="custom" />
            自定义祝福
          </label>
        </div>
        <label v-if="mode === 'custom'">
          自定义祝福内容
          <textarea v-model="custom" rows="4" placeholder="写下你的祝福语"></textarea>
        </label>
        <button :disabled="loading" type="submit">
          {{ loading ? '生成中...' : '生成祝福' }}
        </button>
      </form>

      <div v-if="content" class="result">
        <p class="content">{{ content }}</p>
        <div class="share-row">
          <input :value="shareUrl" readonly />
          <button type="button" @click="copyLink">复制链接</button>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import FireworksCanvas from '../components/FireworksCanvas.vue';

const name = ref('');
const target = ref('');
const content = ref('');
const shareUrl = ref('');
const loading = ref(false);
const mode = ref('template');
const custom = ref('');

const handleCreate = async () => {
  loading.value = true;
  try {
    const res = await fetch('/api/blessing', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        name: name.value,
        target: target.value,
        custom: mode.value === 'custom' ? custom.value : ''
      })
    });
    if (!res.ok) {
      throw new Error('请求失败');
    }
    const data = await res.json();
    content.value = data.content;
    shareUrl.value = `${window.location.origin}/b/${data.id}`;
  } catch (err) {
    content.value = '生成失败，请稍后再试。';
    shareUrl.value = '';
  } finally {
    loading.value = false;
  }
};

const copyLink = async () => {
  if (!shareUrl.value) return;
  if (navigator.share) {
    try {
      await navigator.share({
        title: '新年祝福',
        text: content.value || '新年祝福链接',
        url: shareUrl.value
      });
      return;
    } catch (err) {
      // user cancelled or not supported; fall through to copy
    }
  }

  if (navigator.clipboard && window.isSecureContext) {
    await navigator.clipboard.writeText(shareUrl.value);
    return;
  }

  const input = document.createElement('input');
  input.value = shareUrl.value;
  input.setAttribute('readonly', 'readonly');
  input.style.position = 'fixed';
  input.style.left = '-9999px';
  document.body.appendChild(input);
  input.select();
  document.execCommand('copy');
  document.body.removeChild(input);
};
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
  max-width: 680px;
  width: 100%;
  padding: 40px 48px;
  background: rgba(255, 246, 224, 0.92);
  border-radius: 28px;
  border: 1px solid rgba(255, 224, 138, 0.6);
  box-shadow: 0 30px 80px rgba(80, 10, 10, 0.35);
  backdrop-filter: blur(6px);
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
  margin: 0 0 12px;
  font-size: 36px;
  color: #800000;
}

.subtitle {
  margin: 0 0 28px;
  color: #4e0b0b;
}

.form {
  display: grid;
  gap: 18px;
}

.mode {
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}

.radio {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 15px;
  color: #5b0b0b;
}

textarea {
  border: 1px solid rgba(155, 17, 30, 0.35);
  border-radius: 14px;
  padding: 12px 14px;
  font-size: 16px;
  background: #fff;
  resize: vertical;
  font-family: inherit;
}

label {
  display: grid;
  gap: 8px;
  font-size: 15px;
  color: #5b0b0b;
}

input {
  border: 1px solid rgba(155, 17, 30, 0.35);
  border-radius: 14px;
  padding: 12px 14px;
  font-size: 16px;
  background: #fff;
}

button {
  padding: 12px 18px;
  border: none;
  border-radius: 999px;
  background: linear-gradient(90deg, #c41e3a, #f5c64b);
  color: #fff;
  font-size: 16px;
  cursor: pointer;
  box-shadow: 0 12px 24px rgba(196, 30, 58, 0.3);
}

button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.result {
  margin-top: 28px;
  padding-top: 24px;
  border-top: 1px dashed rgba(155, 17, 30, 0.3);
}

.content {
  font-size: 18px;
  color: #6a0b0b;
  margin: 0 0 16px;
  line-height: 1.6;
}

.share-row {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 10px;
}

.share-row input {
  background: #fff9e8;
}

@media (max-width: 640px) {
  .card {
    padding: 28px 24px;
  }

  .share-row {
    grid-template-columns: 1fr;
  }
}
</style>
