package org.example.helloworld.controller;  // 注意包名层级！

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")  // 确保路径是 /hello
    public String hello() {
        return "Hello World! ";
    }
}
