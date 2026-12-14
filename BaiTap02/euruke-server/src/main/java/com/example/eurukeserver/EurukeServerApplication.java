package com.example.eurukeserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class EurukeServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurukeServerApplication.class, args);
    }

}
