package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.nt")
public class MvcProj5MiniprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(MvcProj5MiniprojectApplication.class, args);
	}

}
