package com.example.baitap1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class BaiTap1Application {

    public static void main(String[] args) {
        SpringApplication.run(BaiTap1Application.class, args);
    }

}
