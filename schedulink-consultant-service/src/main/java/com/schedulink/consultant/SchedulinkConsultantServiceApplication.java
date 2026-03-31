package com.schedulink.consultant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SchedulinkConsultantServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SchedulinkConsultantServiceApplication.class, args);
	}

}
