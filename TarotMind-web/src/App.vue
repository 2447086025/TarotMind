<template>
  <router-view />
</template>

<script setup>
</script>

<style lang="scss">
#app {
  width: 100%;
  min-height: 100vh;
}

// 全局样式重置
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

html, body {
  width: 100%;
  height: 100%;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}

body {
  background: linear-gradient(135deg, #0a0e27 0%, #1a1f3a 100%);
  color: #e6e6fa;
}

// 全局滚动条样式
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: rgba(15, 10, 40, 0.5);
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: linear-gradient(180deg, #8a2be2, #ba55d3);
  border-radius: 4px;

  &:hover {
    background: linear-gradient(180deg, #9370db, #da70d6);
  }
}

// Element Plus 全局主题覆盖
.el-button--primary {
  background: linear-gradient(135deg, #8a2be2, #ba55d3) !important;
  border-color: transparent !important;

  &:hover,
  &:focus {
    background: linear-gradient(135deg, #9370db, #da70d6) !important;
    box-shadow: 0 4px 20px rgba(138, 43, 226, 0.5) !important;
  }
}

.el-input__wrapper {
  background: rgba(255, 255, 255, 0.05) !important;
  border: 1px solid rgba(138, 43, 226, 0.2) !important;
  box-shadow: none !important;
  transition: all 0.3s ease !important;

  &:hover {
    border-color: rgba(186, 85, 211, 0.4) !important;
    box-shadow: 0 0 10px rgba(138, 43, 226, 0.2) !important;
  }

  &.is-focus {
    border-color: #da70d6 !important;
    box-shadow: 0 0 15px rgba(218, 112, 214, 0.4) !important;
  }
}

.el-tag {
  border-radius: 8px;
  font-weight: 600;
  letter-spacing: 0.5px;
}

// 链接全局样式
a {
  color: #b19cd9;
  text-decoration: none;
  transition: all 0.3s ease;

  &:hover {
    color: #da70d6;
  }
}

// 选择文本颜色
::selection {
  background: rgba(138, 43, 226, 0.3);
  color: #fff;
}
</style>
