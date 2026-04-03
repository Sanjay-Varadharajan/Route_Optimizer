package com.ambulance.route_optimizer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;


@SpringBootApplication
@EnableAsync
public class RouteOptimizerApplication {
	public static void main(String[] args) {
		SpringApplication.run(RouteOptimizerApplication.class, args);
	}
}