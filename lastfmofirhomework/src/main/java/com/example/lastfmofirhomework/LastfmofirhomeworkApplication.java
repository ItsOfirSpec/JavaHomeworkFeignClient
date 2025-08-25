package com.example.lastfmofirhomework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class LastfmofirhomeworkApplication {

	public static void main(String[] args) {

		SpringApplication.run(LastfmofirhomeworkApplication.class, args);
	}

}
