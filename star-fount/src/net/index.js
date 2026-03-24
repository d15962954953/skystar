import axios from 'axios'
import {ElMessage} from 'element-plus'

const authItemName = "authorize"
const role="authRole"

const accessHeader = () => {
    const token=takeToken();
    return token ? {
        'Authorization': `Bearer ${takeToken()}` // 构建 Bearer 令牌格式的请求头
    } : {}
};
const defaultFailure=(message,code,url)=>{
    console.warn(`请求地址:${url},状态码:${code},错误信息:${message}`)
    ElMessage.warning(message)
}
const defaultError=(error)=>{
    console.error( error)
    ElMessage.warning("发生了一些错误")
}
//保存token
function saveToken(token,remember,exp){
     const authObj={token:token,exp:exp}
    const str=JSON.stringify(authObj)
    if (remember){localStorage.setItem(authItemName,str)}
    else{sessionStorage.setItem(authItemName,str)}
}
//保存角色
function saveRoles(roles,remember){
    const authRole={roles:roles}
    const str = JSON.stringify(authRole)
    if (remember){localStorage.setItem(role,str)}
    else{sessionStorage.setItem(role,str)}

}
function takeRole(){
    const str=localStorage.getItem(role)||sessionStorage.getItem(role)
    if (!str){return null}
    const authRole=JSON.parse(str)
    return  authRole.roles
}
//拿到token
function takeToken(){
    const str =localStorage.getItem(authItemName)||sessionStorage.getItem(authItemName)
    if (!str){return null}
    const authObj=JSON.parse(str)

    if (authObj.exp<=new Date()){
        deleteToken()
        ElMessage.warning("登录状态已过期，请重新登陆")
        return null;
    }return authObj.token;
}
//删除token
function deleteToken(){
    localStorage.removeItem(authItemName);
    sessionStorage.removeItem(authItemName);
    localStorage.removeItem(role);
    sessionStorage.removeItem(role);
}
//内部使用的post请求
function internalPost(url,data,header,success,failure,error =defaultError){
    axios.post(url,data,{headers:header}).then(({data})=>{
        if(data.code===200){
            success(data.data)
        }else {failure(data.message,data.code,url)}
    }).catch(err=>error(err))
}
function internalGet(url,header,success,failure,error =defaultError){
    axios.get(url,{headers:header}).then(({data})=>{
        if(data.code===200){
            success(data.data)
        }else {failure(data.message,data.code,url)}
    }).catch(err=>error(err))
}
//登录传递数据
function login(username,password,remember,success,failure=defaultFailure){
    internalPost("/api/auth/login",{
        username:username,
        password:password
    },{
        //转成表单的形式
        'Content-Type':'application/x-www-form-urlencoded'
    },(data)=>{
        saveToken(data.token,remember,data.exp)
        saveRoles(data.role,remember)
        ElMessage.success(`欢迎${data.username},来到天星管理`)
        success(data)
    },failure)

}
function logout(callback){
    get("/api/auth/logout",()=>{
        deleteToken()
        ElMessage.success("退出登录成功")
        if(callback) callback();
    }, () => {
        // 即使API请求失败，也清除本地token信息
        deleteToken();
        ElMessage.success("退出登录成功");
        if(callback) callback();
    }, (err) => {
        // 即使发生网络错误，也清除本地token信息并执行回调
        deleteToken();
        ElMessage.success("退出登录成功");
        if(callback) callback();
    })
}
//带认证的get请求
function get(url, success, failure = defaultFailure) {
    internalGet(url, accessHeader(), success, failure)
}
function post(url,data,success,failure=defaultFailure){
    internalPost(url,data,accessHeader(),success,failure)
}
//判断是否认证
function unauthorized() {
    return !takeToken()
}

export {login,logout,get,post,unauthorized,takeRole}
