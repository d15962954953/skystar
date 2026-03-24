package com.starback.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;


@Component
public class JwtUtils {
    @Value("${spring.security.jwt.key}")
    String key;
    @Resource
    StringRedisTemplate template;
    //验证用户是否退出登录
    public boolean invalidateJwt(String head){
        String token=this.getToken(head);
        if (token==null)return true; // 如果没有token，也算退出成功
        Algorithm algorithm=Algorithm.HMAC256(key);
        JWTVerifier jwtVerifier=JWT.require(algorithm).build();
        try {
            DecodedJWT jwt=jwtVerifier.verify(token);
            String id=jwt.getId();
            return deleteToken(id,jwt.getExpiresAt());
        }catch (JWTVerificationException e){
            return true; // 即使token无效，也返回成功，允许用户退出
        }

    }
    //将未过期的令牌加入黑名单
    private boolean deleteToken(String uuid,Date time){
        // 如果token已经在黑名单中，仍然返回true，允许用户退出登录
        if (isInvalid(uuid)) return true;
        Date now=new Date(System.currentTimeMillis());
        long exp=Math.max(time.getTime()-now.getTime(),0);
        template.opsForValue().set(Const.JWT_BlACK+uuid," ",exp, TimeUnit.MILLISECONDS);
        return true;
    }
    //判断是否在黑名单
    private boolean isInvalid(String uuid){
        try {
            return template.hasKey(Const.JWT_BlACK+uuid);
        } catch (Exception e) {
            // 如果Redis连接失败或发生其他异常，返回false，允许用户退出登录
            return false;
        }
    }
    //创建JWT令牌
    public String createJwt(UserDetails userDetails,int id,String username){
        Algorithm algorithm=Algorithm.HMAC256(key);
        return JWT.create()
                //自定义的参数
                .withJWTId(UUID.randomUUID().toString())
                .withClaim("id",id)
                .withClaim("username",username)
                .withClaim("authorities",userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                //设置令牌的颁发时间
                .withIssuedAt(new Date())
                .withExpiresAt(expTime()) // token过期时间 2H
                //加密算法是什么
                .sign(algorithm);
    }
    public Date expTime(){
        return new Date(System.currentTimeMillis() + 7200 * 1000);
    }
    //解析JWT令牌
    public DecodedJWT resolveJwt(String head){
        String token=this.getToken(head);
        if (token==null) return null;
        //
        Algorithm algorithm=Algorithm.HMAC256(key);
        JWTVerifier jwtVerifier=JWT.require(algorithm).build();
        try {
            DecodedJWT verify=jwtVerifier.verify(token);
            if (isInvalid(verify.getId())) return  null ;
            Date exp=verify.getExpiresAt();
            //过期返回空，不过期返回解析后的
            return new Date().after(exp)?null:verify;
        }catch (JWTVerificationException e){
            return null;
        }
    }
    //解析用户的方法
    public UserDetails toUser(DecodedJWT jwt){
        Map<String, Claim> claims = jwt.getClaims();
        return User
                .withUsername(claims.get("username").asString())
                .authorities(claims.get("authorities").asArray(String.class))
                .password("***")
                .build();

    }
    public String getToken(String head){
        if(head==null||!head.startsWith("Bearer ")){
            return null;
        }
        else return head.substring(7);
    }
}
