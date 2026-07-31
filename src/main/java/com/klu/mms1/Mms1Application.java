package com.klu.mms1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Mms1Application {

    public static void main(String[] args) {
        SpringApplication.run(Mms1Application.class, args);
    }
}