package com.example.formation;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.formation"})
@EnableScheduling
public class FormationApplication {

	public static void main(String[] args) {

		SpringApplication.run(FormationApplication.class, args);
	}


}
