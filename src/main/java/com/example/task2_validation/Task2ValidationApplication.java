package com.example.task2validation;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Task2ValidationApplication {

	public static void main(String[] args) {
		SpringApplication.run(Task2ValidationApplication.class, args);
	}

	// Görevinizdeki DTO-Entity dönüşümü için ModelMapper bean'i
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}
}