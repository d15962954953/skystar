package com.starback.entity;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;

//返回信息
public record RestBean<T>(int code,T data ,String message) {
    //请求成功返回实体数据
    public static <T> RestBean<T> success(T data){
    return new RestBean<>(200,data,"请求成功");
    }
    //请求成功无数据的情况
    public static <T> RestBean<T> success(){
    return success(null);
    }
    //请求失败调用的方法
    public static <T> RestBean<T> failure(int code,String message){
        return new RestBean<>(code,null,message);
    }
    //将对象转换成Json形式的字符串返回回去
    public String asJsonString(){
       return JSONObject.toJSONString(this, JSONWriter.Feature.WriteNulls);
    }
}
