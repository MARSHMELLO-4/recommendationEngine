package com.FDE.recommendationEngine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RecommendationEngineApplication {

	public static void main(String[] args) {
		SpringApplication.run(RecommendationEngineApplication.class, args);


		System.out.println("Application is running at port 8080");
	}

}
