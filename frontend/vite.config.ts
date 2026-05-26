import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    port: 3000,                 // порт для фронта в режиме разработки
    proxy: {
      '/api': {
        target: 'http://localhost:8080',   // адрес вашего Spring Boot приложения
        changeOrigin: true,
      }
    }
  },
  build: {
    outDir: '../src/main/resources/static',   // куда складывать сборку
    emptyOutDir: true,                        // очищать папку перед сборкой
  }
})