package com.sachin.mydemoproeject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @GetMapping("/hello")
    String hello() {
        return  "Hello";
    }

    @GetMapping("/get")
    String getString(@RequestParam String text) {
        return  text;
    }
}
