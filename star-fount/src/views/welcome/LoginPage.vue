
<script setup>
import {Check} from "@element-plus/icons-vue";
import {login, takeRole} from "@/net/index.js";
import {ref} from "vue";
import {useRouter} from "vue-router";
import {ElMessage} from "element-plus";

const route = useRouter()
const formData = ref({
  username:'',
  password:'',
  remember:false,
  role:''

})


const form = ref(false)
const handleLogin = () => {
  login(formData.value.username, formData.value.password, formData.value.remember, (data)=>{
   if(data.role==='1'){ route.push("/admin/index")

   }else {
     ElMessage.info("这个页面还没有写")
   }
  },() => {
    ElMessage.error("用户名或密码错误，请重新输入");

  })
}
</script>
<template>
  <div class="page-container">
    <section class="main">
      <div class="logo text-center">
        <h1><a href="#">天星教务管理</a></h1>
      </div>
      <div class="content-w3ls text-center">
        <img src="@/assets/images/admin1.png" alt="" class="img-responsive">
        <form>
            <div class="wthree-field">
              <input
                  v-model="formData.username"
                  type="text"
                  placeholder="请输入用户名..."
                  required
              >
            </div>
            <div class="wthree-field">
              <input
                  v-model="formData.password"
                  :type="form ? 'text' : 'password'"
                  placeholder="请输入密码..."
                  @mouseenter="form = true"
                  @mouseleave="form = false"
              >
            </div>

            <div class="wthree-field">
              <button @click="handleLogin" class="btn" >登录</button>
            </div>
          <div class="login-options">
            <div class="role-selector">
              <input
                  type="radio"
                  id="role1"
                  name="role"
                  class="role-radio"
                  v-model="formData.role"
                  value="1"
              >
              <label for="role1" class="role-label">教师</label>
              <input
                  type="radio"
                  id="role2"
                  name="role"
                  class="role-radio"
                  v-model="formData.role"
                  value="2"
              >
              <label for="role2" class="role-label">学生</label>
              <input
                  type="radio"
                  id="role3"
                  name="role"
                  class="role-radio"
                  v-model="formData.role"
                  value="3"
              >
              <label for="role3" class="role-label">管理员</label>
            </div>
            <div class="custom-radio">
              <!--
                使用 checkbox 来模拟 radio 的行为，因为它可以被取消选中
                v-model 绑定一个布尔值，控制其选中状态
              -->
              <input
                  type="checkbox"
                  id="customRadio"
                  class="custom-radio__input"
                  v-model="formData.remember"
              >
              <label  for="customRadio" class="custom-radio__label">
                记住我
              </label>
            </div>
          </div>
            <div class="login-bottom">
              <a href="#url" class="">一个神奇的字符串</a>
            </div>
        </form>
      </div>
      <div class="copyright">
        <p>欢迎使用天星教务管理系统!</p>>
      </div>
    </section>
  </div>
</template>


<style scoped>
.remember-me-container {
  color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
/* 整个单选框组件的容器 */
.custom-radio {
  display: flex;
  align-items: center;
  cursor: pointer;
  font-size: 17px;
  color: #ffffff;
}

/*
  隐藏原生的 checkbox，我们将用 label 来模拟它的外观
  但保留它的功能（点击 label 会触发 checkbox 的状态变化）
*/
.custom-radio__input {
  position: absolute;
  opacity: 0;
  width: 0;
  height: 0;
}

/* 模拟的单选框外观 */
.custom-radio__label::before {
  position: relative;
  top: 5px;
  content: '';
  display: inline-block;
  width: 18px;
  height: 18px;
  border: 2px solid #ccc;
  border-radius: 50%; /* 圆形 */
  margin-right: 8px;
  transition: background-color 0.2s, border-color 0.2s;
}

/* 选中状态的样式 */
.custom-radio__input:checked + .custom-radio__label::before {
  background-color: #de3d7b; /* 选中后的填充色 */
  border-color: #ffffff;     /* 选中后的边框色 */
}

/* 为选中状态添加一个中心点 */
.custom-radio__input:checked + .custom-radio__label::after {
  position: relative;
  top: -16px;
  left: 6px;
  content: '';
  display: block;
  width: 11px;
  height: 11px;
  background-color: white;
  border-radius: 50%;
}

/* 引入原CSS样式并适配Vue项目路径 */
.page-container {
  font-family: 'Noto Sans JP', sans-serif;
}

html {
  scroll-behavior: smooth;
}

* {
  box-sizing: border-box;
  font-family: 'Noto Sans JP', sans-serif;
}

@media (min-width: 576px) {
}

@media (min-width: 768px) {
}

@media (min-width: 992px) {
}

@media (min-width: 1200px) {
}

button,
input,
select {
  -webkit-appearance: none;
  outline: none;
}

button,
.btn,
select {
  cursor: pointer;

}

a {
  text-decoration: none;
}

h1,
h2,
h3,
h4,
h5,
h6,
p,
ul,
ol {
  margin: 0;
  padding: 0;
}

form,
fieldset {
  border: 0;
  padding: 0;
  margin: 0;
}

a:hover {
  text-decoration: none;
}

.clearfix {
  clear: both;
}

.main {
  background: url(@/assets/images/admin.png) no-repeat bottom;
  background-size: cover;
  -webkit-background-size: cover;
  -moz-background-size: cover;
  -o-background-size: cover;
  -ms-background-size: cover;
  min-height: 100vh;
  padding: 2em 0;
  position: relative;
  z-index: 1;
  justify-content: center;
  display: grid;
  align-items: center;
}

.main:before {
  position: absolute;
  content: '';
  top: 0;
  left: 0;
  bottom: 0;
  right: 0;
  background: rgba(0, 0, 0, 0.6);
  z-index: -1;
}

.text-center {
  text-align: center;
}

.content-w3ls {
  margin: 2em auto;
  padding: 2em 2em;
  width: 100%;
  max-width: 400px;
}

.content-w3ls img {
  margin-bottom: 2em;
  border-radius: 50%;
  -webkit-border-radius: 50%;
  -moz-border-radius: 50%;
  -ms-border-radius: 50%;
  -o-border-radius: 50%;
  border: 4px solid rgb(255 255 255 / 9%);
  display: inline-block;
  width: 64px;
  height: 64px;
  background: #fff;
  border-radius: 50%;
  padding: 14px;
}

.logo h1 a {
  font-size: 42px;
  color: #fff;
  text-transform: capitalize;
  font-weight: 700;
}

.wthree-field {
  margin-bottom: 14px;
}

.wthree-field input {

  padding: 14px 30px;
  font-size: 16px;
  color: #999;
  letter-spacing: 0.5px;
  border: 1px solid #e1e1e1;
  background: #fff;
  box-sizing: border-box;
  font-family: 'Noto Sans JP', sans-serif;
  width: 100%;
  border-radius: 35px;
  -webkit-border-radius: 35px;
  -moz-border-radius: 35px;
  -ms-border-radius: 35px;
  -o-border-radius: 35px;
}

::-webkit-input-placeholder {
  color: #999;
}

:-ms-input-placeholder {
  color: #999;
}

::placeholder {
  color: #999;
}

.wthree-field button.btn {
  background: #EA4C89;
  border: none;
  color: #fff;
  padding: 14px 14px;
  text-transform: uppercase;
  font-family: 'Noto Sans JP', sans-serif;
  font-size: 16px;
  width: 100%;
  letter-spacing: 1px;
  outline: none;
  cursor: pointer;
  transition: 0.5s all;
  -webkit-transition: 0.5s all;
  -moz-transition: 0.5s all;
  -o-transition: 0.5s all;
  -ms-transition: 0.5s all;
  border-radius: 35px;
  -webkit-border-radius: 35px;
  -moz-border-radius: 35px;
  -ms-border-radius: 35px;
  -o-border-radius: 35px;
}

.wthree-field button.btn:hover {
  background: #de3d7b;
}

.login-options {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-top: 1em;
  color: white;
}

.role-selector {
  display: flex;
  gap: 1em;
  align-items: center;
}

.role-radio {
  position: absolute;
  opacity: 0;
  width: 0;
  height: 0;
}

.role-label {
  display: inline-flex;
  align-items: center;
  cursor: pointer;
  font-size: 16px;
  color: #ffffff;
  position: relative;
  padding-left: 25px;
}

.role-label::before {
  position: absolute;
  content: '';
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 18px;
  height: 18px;
  border: 2px solid #ccc;
  border-radius: 50%;
  transition: background-color 0.2s, border-color 0.2s;
}

.role-radio:checked + .role-label::before {
  background-color: #de3d7b;
  border-color: #ffffff;
}

.role-radio:checked + .role-label::after {
  position: absolute;
  content: '';
  left: 6px;
  top: 50%;
  transform: translateY(-50%);
  width: 11px;
  height: 11px;
  background-color: white;
  border-radius: 50%;
}

.login-bottom {
  margin-top: 3em;
}

.login-bottom a {
  font-size: 16px;
  color: #fff;
  font-weight: normal;
  letter-spacing: 1px;
  padding: 0 5px;
  text-transform: capitalize;
}

.copyright {
  padding: 0 20px;
}

.copyright p {
  color: #fff;
  font-size: 16px;
  line-height: 26px;
  text-align: center;
  letter-spacing: 1px;
}

.copyright p a {
  color: #fff;
}

.copyright p a:hover,
.login-bottom a:hover {
  color: #EA4C89;
}

@media screen and (max-width: 768px) {
  .logo h1 a {
    font-size: 30px;
  }
}

@media screen and (max-width: 415px) {
  .logo {
    margin-bottom: 10px;
  }
  .content-w3ls {
    padding: 2em 2em;
  }
}

@media screen and (max-width: 384px) {
  .content-w3ls {
    padding: 1em 1em;
    margin: 1em auto;
  }
  .copyright p {
    letter-spacing: .5px;
  }
}
</style>