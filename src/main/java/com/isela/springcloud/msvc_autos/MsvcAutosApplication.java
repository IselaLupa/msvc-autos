package com.isela.springcloud.msvc_autos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class MsvcAutosApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsvcAutosApplication.class, args);
    }
}
