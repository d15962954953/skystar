package com.starback.entity.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
@TableName("user")
public class Account {
    @TableId(type = IdType.AUTO)
    Integer user_id;
    String username;
    String password;
    String roles;
    Date createTime;
}
