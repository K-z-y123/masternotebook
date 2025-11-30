package org.example.helloworld.dto;

import lombok.Data;
import org.example.helloworld.model.User;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class Userdto {

    private int id;//用户自增id

    private String account;

    private String username;

//    private String password;

    private LocalDateTime addtime;

    private LocalDateTime updatatime;

    private Integer booknum;
public Userdto(User user) {
    this.id = user.getId();
    this.account = user.getAccount();
    this.addtime = user.getAddtime();
    this.updatatime = user.getUpdatatime();
    this.booknum = user.getBooknum();
    this.username = user.getUsername();
}

}
