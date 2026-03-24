
import { createApp } from 'vue'
import App from '../App.vue'
import router from "@/router/index.js";
// 引入 Element Plus 组件库
import ElementPlus from 'element-plus'  // 补充组件库导入
// 引入 Element Plus 样式（关键）
import 'element-plus/dist/index.css'
import { User } from "@element-plus/icons-vue";  // 注意：原代码中错误导入了 ElementPlus 作为图标，这里修正
import axios from "axios";
//
const app=createApp(App)
app.use(router)
app.use(ElementPlus)
axios.defaults.baseURL='http://localhost:8080'
app.mount('#app')

//