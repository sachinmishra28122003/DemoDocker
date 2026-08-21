package com.sachin.mydemoproeject;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyDemoProejectApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyDemoProejectApplication.class, args);
        System.out.println("Running");
    }

}
