package org.example.helloworld.controller;
import jakarta.servlet.http.HttpServletRequest;
import org.example.helloworld.dto.Userdto;
import org.example.helloworld.model.User;
import org.example.helloworld.Service.UserService;
import org.example.helloworld.viewmodel.LoginVM;
import org.example.helloworld.viewmodel.UserVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/get")
    public String getUserById(HttpServletRequest request) {
        return userService.getUserById(request);
    }

//    这是在 Spring MVC 控制器方法中使用的注解，用于将 HTTP 请求体（Body）中的 JSON 数据自动映射到 Java 对象上。
    @PostMapping("/create")
    public String addUser(@RequestBody UserVM userVM) {
        return userService.createUser(userVM);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginVM loginVM) {
        return userService.login(loginVM);
    }

    @PostMapping("/delete/{id}")
    public String Delete(@PathVariable int id){
        return userService.deleteUser(id);
    }

    @PostMapping("/update/")
    public String updateUser(@RequestBody UserVM userVM) {
        return userService.updateUser(userVM);

    }
}
