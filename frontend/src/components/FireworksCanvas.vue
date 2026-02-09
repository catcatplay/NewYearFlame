<template>
  <canvas ref="canvasRef" class="fireworks-canvas"></canvas>
</template>

<script setup>
import { onMounted, onBeforeUnmount, ref } from 'vue';
import { createFireworks } from '../utils/fireworks';

const canvasRef = ref(null);
let cleanup = null;

onMounted(() => {
  if (canvasRef.value) {
    cleanup = createFireworks(canvasRef.value);
  }
});

onBeforeUnmount(() => {
  if (cleanup) {
    cleanup();
  }
});
</script>

<style scoped>
.fireworks-canvas {
  position: absolute;
  inset: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
}
</style>
