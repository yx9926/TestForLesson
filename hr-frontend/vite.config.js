import { defineConfig } from 'vite';
import vue from '@vitejs/plugin-vue';
// 新增：引入 path 模块（用于配置别名）
import path from 'path';

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    open: true
  },
  // 新增：配置路径别名（关键）
  resolve: {
    alias: {
      // 把 @ 指向项目根目录下的 src 文件夹
      '@': path.resolve(__dirname, './src')
    }
  }
});