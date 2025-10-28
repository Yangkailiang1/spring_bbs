package com.kailiang.spring_bbs.controller;

/**
 * @author zhuyuan
 * @create 2025--10--28--13:43
 */
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// 指定测试根路径映射地址前缀
@RequestMapping("/test")
// Controller注解，返回的对象⽤JSON形式表⽰
@RestController
public class TestController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot...";
    }
}
