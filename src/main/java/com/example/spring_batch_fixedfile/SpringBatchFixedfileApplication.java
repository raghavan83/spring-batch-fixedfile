package com.example.spring_batch_fixedfile;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableBatchProcessing
public class SpringBatchFixedfileApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBatchFixedfileApplication.class, args);
	}

}
