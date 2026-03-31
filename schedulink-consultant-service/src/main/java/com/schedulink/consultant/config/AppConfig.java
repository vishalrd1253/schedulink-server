package com.schedulink.consultant.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	
		@Bean
		ModelMapper getMapper() {
			return new ModelMapper();
		}
	
}
