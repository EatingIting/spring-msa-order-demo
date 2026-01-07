package com.example.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer //추가
public class MsaEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsaEurekaServerApplication.class, args);
	}

}
