<script setup >
import {logout} from "@/net/index.js";
import router from "@/router/index.js";
import Sidebar from "@/components/Sidebar.vue";

function userLogout(){
  logout(()=>router.push("/"))
}
</script>

<template>
  <div class="admin-container">
    <!-- 侧边栏部分 -->
    <Sidebar />
    
    <!-- 主内容部分 -->
    <div class="admin-content">
      <div>你登录成功了</div>
      <el-button @click="userLogout">
        退出登录
      </el-button>
    </div>
  </div>
</template>

<style scoped>
.admin-container {
  display: flex;
  width: 100vw;
  height: 100vh;
}

.admin-content {
  width: calc(100% - 220px); /* 减去侧边栏固定宽度 */
  padding: 20px;
  overflow-y: auto;
  margin-left: 220px; /* 左侧留出侧边栏的固定宽度 */
}
</style>