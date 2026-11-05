package com.jourwon.springcloud.gatewayproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient // 开启注册发现，网关自己也注册进 nacos
public class GatewayProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayProjectApplication.class, args);
    }

}
