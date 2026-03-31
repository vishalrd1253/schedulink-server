package com.schedulink;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SchedulinkRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(SchedulinkRegistryApplication.class, args);
	}

}
