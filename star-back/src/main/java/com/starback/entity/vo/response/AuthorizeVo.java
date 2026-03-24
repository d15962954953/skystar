package com.starback.entity.vo.response;

import lombok.Data;

import java.util.Date;

@Data
public class AuthorizeVo {
    String role;
    String token;
    Date exp;
    String username;
}
