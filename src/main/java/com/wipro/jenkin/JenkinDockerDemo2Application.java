package com.wipro.jenkin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/jenkin")
@RestController
@SpringBootApplication
public class JenkinDockerDemo2Application {

	public static void main(String[] args) {
		SpringApplication.run(JenkinDockerDemo2Application.class, args);
	}
	@GetMapping
	public String welcome() {
		
		return "welcome to cicd pipeleine";
	}

}
