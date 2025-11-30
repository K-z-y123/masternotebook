package org.example.helloworld.model;


import jakarta.persistence.*;
import lombok.Data;
import org.example.helloworld.viewmodel.UserVM;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name ="user")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;//用户自增id

    @Column(name = "account")
    private String account;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Temporal(TemporalType.TIMESTAMP)
    @org.hibernate.annotations.CreationTimestamp  // 自动设置创建时间
    @Column(name = "add_time")
    private LocalDateTime addtime;


    @Column(name = "update_time")
    @Temporal(TemporalType.TIMESTAMP)
    @org.hibernate.annotations.UpdateTimestamp  // 自动设置更新时间
    private LocalDateTime updatatime;

    @Column(name = "book_num")
    private Integer booknum;

    public User(UserVM userVM) {
        this.account = userVM.getAccount();
        this.username = userVM.getUsername();
//        this.password = userVM.getPassword();
    }

    public User() {}
}



