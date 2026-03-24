package com.starback.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.starback.entity.dto.Account;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AccountService extends IService<Account> , UserDetailsService {
    Account findAccount(String test);
}
