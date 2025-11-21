package com.github.kvtlabs.aquarius.aquarius_eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class AquariusApplication {
    public static void main(String[] args) {
        SpringApplication.run(AquariusApplication.class, args);
    }
}
