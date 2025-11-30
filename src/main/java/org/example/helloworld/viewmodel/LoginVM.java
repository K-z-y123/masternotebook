package org.example.helloworld.viewmodel;

import lombok.Data;

@Data
public class LoginVM {
    private String account;     // 手机号/用户名
    private String password;    // 密码
}
