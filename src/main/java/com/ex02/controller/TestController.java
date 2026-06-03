package com.ex02.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public String testJwt() {
        return "Truy cập thành công API được bảo vệ bằng JWT";
    }
}