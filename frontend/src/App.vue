<template>
  <div class="app-shell">
    <div class="golden-ring"></div>
    <router-view />
  </div>
</template>

<style scoped>
.app-shell {
  min-height: 100vh;
  position: relative;
  overflow: hidden;
}

.golden-ring {
  position: absolute;
  width: 520px;
  height: 520px;
  border-radius: 50%;
  border: 2px solid rgba(255, 224, 138, 0.4);
  top: -140px;
  right: -160px;
  box-shadow: 0 0 80px rgba(255, 224, 138, 0.25);
}
</style>
