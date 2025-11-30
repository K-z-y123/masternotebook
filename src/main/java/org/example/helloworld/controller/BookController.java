package org.example.helloworld.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.helloworld.Service.BookkeepingService;
import org.example.helloworld.query.BookkeepingQuery;
import org.example.helloworld.viewmodel.BookkeepingVM;
import org.example.helloworld.viewmodel.UserVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/book")
public class BookController {

    /**
     * @Autowired 是 Spring 框架中的一个注解，它用于自动装配（依赖注入）Spring 管理的 Bean。
     * 这意味着你不需要手动创建对象实例或者通过工厂方法来获取对象，Spring 容器会自动为你完成这些工作。
      */
    @Autowired
    BookkeepingService bookkeepingService;

    @PostMapping("/create")
    public String createBook(@RequestBody BookkeepingVM bookkeepingVM, HttpServletRequest request) {
        return bookkeepingService.addbook(bookkeepingVM, request);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id, HttpServletRequest request) {
        return bookkeepingService.deletebook(id,request);
    }
    @GetMapping("/get")
    public String getbook(HttpServletRequest request, BookkeepingQuery bookkeepingQuery) {
        return bookkeepingService.getbookByYearAndMonth(request, bookkeepingQuery);
    }

    @PutMapping("/update/{id}")
    public String updateBook(@PathVariable int id, @RequestBody BookkeepingVM bookkeepingVM, HttpServletRequest request) {
        return bookkeepingService.updateBookkeeping(id,bookkeepingVM,request);
    }


}
