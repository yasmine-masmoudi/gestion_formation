package com.example.formation;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.formation"})
public class FormationApplication {

	public static void main(String[] args) {

		SpringApplication.run(FormationApplication.class, args);
	}


}
