package com.starback.config;

import com.starback.entity.RestBean;
import com.starback.entity.dto.Account;
import com.starback.entity.vo.response.AuthorizeVo;
import com.starback.filter.JwtAuthFilter;
import com.starback.service.AccountService;
import com.starback.utils.JwtUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;

@Configuration
public class SecurityConfiguration  {
    @Resource
    JwtUtils utils;
    @Resource
    JwtAuthFilter filter;
    @Resource
    AccountService service;
    @Bean
    //过滤器链
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(conf-> conf
                        .requestMatchers("/api/auth/**").permitAll()
                        .anyRequest().authenticated())//所有的验证请求都放行，其他的都必须先登录
                .formLogin(conf->conf
                        .loginProcessingUrl("/api/auth/login")
                        .successHandler(this::onAuthenticationSuccess)
                        .failureHandler(this::onAuthenticationFailure))//配置登录的url，并且验证成功或者失败的返回数据
                .logout(conf->conf
                        .logoutUrl("/api/auth/logout")
                        .logoutSuccessHandler(this::onLogoutSuccess))
                .csrf(AbstractHttpConfigurer::disable)//没啥用给他关了就行

                .sessionManagement(conf->conf
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))//无状态
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
                .build();

    }
    //登录成功
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        //防止乱码
        response.setContentType("application/json;charset=utf-8");
        //获取用户的详细信息
        User user = (User) authentication.getPrincipal();
        Account account=service.findAccount(user.getUsername());
        String token=utils.createJwt(user,account.getUser_id(),account.getUsername());
        AuthorizeVo authorizeVo = new AuthorizeVo();
        authorizeVo.setRole(account.getRoles());
        authorizeVo.setToken(token);
        authorizeVo.setUsername(user.getUsername());
        authorizeVo.setExp(utils.expTime());

        response.getWriter().write(RestBean.success(authorizeVo).asJsonString());
    }
    //登录失败
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(RestBean.failure(401,exception.getMessage()).asJsonString());
    }
    //退出登录成功
    public void onLogoutSuccess(HttpServletRequest request,
                                HttpServletResponse response,
                                Authentication authentication) throws IOException, ServletException {
        response.setContentType("application/json;charset=utf-8");
        PrintWriter writer = response.getWriter();
        String header = request.getHeader("Authorization");
        if (utils.invalidateJwt(header)){
            writer.write(RestBean.success("退出登录成功").asJsonString());
        }else {writer.write(RestBean.failure(400,"退出登录失败").asJsonString());}

    }
}
