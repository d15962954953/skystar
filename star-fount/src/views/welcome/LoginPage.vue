<template>
  <section class="main">
    <div class="logo text-center">
      <h1> <a href="#" @click.prevent>欢迎来到天星教务！</a></h1>
    </div>
    <div class="content-w3ls text-center">
      <img src="../../assets/images/admin1.png" alt="Admin" class="img-responsive">
      <form @submit.prevent="handleSubmit">
        <div class="wthree-field">
          <input
              v-model="formData.username"
              type="text"
              placeholder="Username"
              required
          >
        </div>
        <div class="wthree-field">
          <input
              v-model="formData.password"
              :type="showPassword ? 'text' : 'password'"
              placeholder="Password"
          >
        </div>
        <div class="wthree-field">
          <button type="submit" class="btn">登录</button>
        </div>
        <div>
          <label class="role-option">
            <input
                type="radio"
                name="role"
                value="admin"
                v-model="selectedRole"
                class="role-radio"
            >
            <span class="role-text">管理员登录</span>
          </label>
        </div>
        <div> <label class="role-option">
          <input
              type="radio"
              name="role"
              value="student"
              v-model="selectedRole"
              class="role-radio"
          >
          <span class="role-text">学生登录</span>
        </label>

        </div>


        <div class="login-bottom">
          <a href="#" @click.prevent="goToSignUp" class="">注册</a>
        </div>
      </form>
    </div>
    <div class="copyright">

    </div>
  </section>
</template>

<script>
import { ref } from 'vue'

// 原有变量
const username = ref('')
const password = ref('')
const showPassword = ref(false)

// 新增：存储选中的角色（admin/student，初始为空）
const selectedRole = ref('')

// 登录提交处理（修改：添加角色参数）
const handleSubmit = () => {
  // 构建提交数据，包含角色
  const loginData = {
    username: username.value,
    password: password.value,
    role: selectedRole.value  // 传给后端的角色字段
  }

  console.log('提交给后端的数据：', loginData)
  // 实际项目中调用登录接口：
  // axios.post('/api/login', loginData).then(res => { ... })

  alert(`登录角色：${loginData.role}\n用户名：${loginData.username}`)
}

const goToSignUp = () => {
  console.log('前往注册页面')
  alert('注册页面待实现')
}
export default {
  name: 'SignInForm',
  data() {
    return {
      formData: {
        username: '',
        password: ''
      },
      showPassword: false
    }
  },
  methods: {
    handleSubmit() {
      // 处理登录逻辑
      console.log('登录表单提交:', this.formData)
      // 这里可以添加实际的登录API调用
    },
    goToSignUp() {
      // 跳转到注册页面的逻辑
      console.log('跳转到注册页面')
      // 实际项目中可以使用this.$router.push('/signup')
    }
  }
}
</script>

<style scoped>
/* 单选框组容器：复用原有字段间距样式 */
.role-selection {
  display: flex;
  justify-content: center;
  gap: 30px; /* 两个选项的间距 */
  padding: 0 20px;
}

/* 单选框选项容器 */
.role-option {
  display: flex;
  align-items: center;
  cursor: pointer;
  color: #fff; /* 文字颜色与页面白色主题一致 */
  font-size: 16px; /* 与输入框字体大小匹配 */
}

/* 隐藏原生单选框，自定义样式 */
.role-radio {
  -webkit-appearance: none;
  appearance: none;
  width: 18px;
  height: 18px;
  border: 2px solid #e1e1e1; /* 边框颜色与输入框一致 */
  border-radius: 50%; /* 圆形单选框 */
  margin-right: 10px; /* 与文字的间距 */
  position: relative;
  transition: all 0.3s ease;
}

/* 选中状态样式：与登录按钮红色主题呼应 */
.role-radio:checked {
  border-color: #EA4C89; /* 边框色与按钮一致 */
  background-color: #fff;
}

/* 选中时的内部圆点 */
.role-radio:checked::after {
  content: '';
  position: absolute;
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background-color: #EA4C89; /* 圆点颜色与按钮一致 */
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

/* 文字 hover 效果：与页面链接样式统一 */
.role-text:hover {
  color: #EA4C89;
  transition: color 0.3s;
}

/* 提交按钮禁用状态：保持风格统一 */
.btn:disabled {
  background: #999;
  cursor: not-allowed;
  opacity: 0.8;
}
/* reset code */
html {
  scroll-behavior: smooth;
}

body,
html {
  margin: 0;
  padding: 0;
  color: #585858;
}

* {
  box-sizing: border-box;
  font-family: 'Noto Sans JP', sans-serif;
}

/*  wrapper */
.wrapper {
  width: 100%;
  padding-right: 15px;
  padding-left: 15px;
  margin-right: auto;
  margin-left: auto;
}

@media (min-width: 576px) {
  .wrapper {
    max-width: 540px;
  }
}

@media (min-width: 768px) {
  .wrapper {
    max-width: 720px;
  }
}

@media (min-width: 992px) {
  .wrapper {
    max-width: 960px;
  }
}

@media (min-width: 1200px) {
  .wrapper {
    max-width: 1140px;
  }
}

/*  /wrapper */

.d-grid {
  display: grid;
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

body {
  background: #f1f1f1;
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

/* content */

/*
  Responsive form elements
  Flexbox layout
*/

/*/////////////// GLOBAL STYLES ////////////////////*/

body {
  font-family: 'Noto Sans JP', sans-serif;
}
.main {
  background: url('@/assets/images/admin.png') no-repeat bottom;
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
  content:'';
  top:0;
  left: 0;
  bottom: 0;
  right: 0;
  background: rgba(0, 0, 0, 0.6);
  z-index: -1;
}
.text-center {
  text-align: center;
}

/*/////////////// FONT STYLES ////////////////////*/

.content-w3ls {
  margin: 2em auto;
  padding: 2em 2em;
}
.content-w3ls img{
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
/*/////////////// FORM STYLES ////////////////////*/
.wthree-field {
  margin-bottom:14px;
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

::-webkit-input-placeholder { /* Edge */
  color: #999;
}

:-ms-input-placeholder { /* Internet Explorer 10-11 */
  color:  #999;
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
  width:100%;
  letter-spacing:1px;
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
  background:#de3d7b;
}
.login-bottom {
  margin-top:3em;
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
.copyright p a:hover,.login-bottom a:hover {
  color:#EA4C89;
}
/* -- Responsive code -- */
@media screen and (max-width: 1280px) {
}
@media screen and (max-width: 1080px) {
}
@media screen and (max-width: 900px) {
}
@media screen and (max-width: 800px) {
}
@media screen and (max-width: 768px) {
  .logo h1 a {
    font-size: 30px;
  }
}
@media screen and (max-width: 668px) {

}
@media screen and (max-width: 600px) {
}
@media screen and (max-width: 568px) {
}

@media screen and (max-width: 480px) {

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

@media screen and (max-width: 375px) {

}
@media screen and (max-width: 320px) {

}

/* -- //Responsive code -- */
</style>