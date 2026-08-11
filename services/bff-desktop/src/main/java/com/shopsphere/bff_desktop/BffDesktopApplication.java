package com.shopsphere.bff_desktop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BffDesktopApplication {

	public static void main(String[] args) {
		SpringApplication.run(BffDesktopApplication.class, args);
	}

}
