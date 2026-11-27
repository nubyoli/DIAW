package com.example.pokedex_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories 
public class PokedexBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokedexBackendApplication.class, args);
	}

}

