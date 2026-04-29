package com.soims.SOIMS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.soims.SOIMS.entity")  
public class SoimsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoimsApplication.class, args);
	}

}
