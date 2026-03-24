package com.starback.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.starback.entity.dto.Account;
import com.starback.mapper.AccountMapper;
import com.starback.service.AccountService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl extends ServiceImpl<AccountMapper, Account> implements AccountService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account=this.findAccount(username);
        if (account==null){
            throw new UsernameNotFoundException("用户名或密码错误");
        }return User
                .withUsername(username)
                .password(account.getPassword())
                .roles(account.getRoles())
                .build();

    }
    public Account findAccount(String test){
        return this.query()
                .eq("username",test)
                .one();
    }
}
