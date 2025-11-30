package org.example.helloworld.viewmodel;

import lombok.Data;

@Data
public class UserVM {
    private String account;
    private String username;
    private String password;

    private String passwordCheck;
}
