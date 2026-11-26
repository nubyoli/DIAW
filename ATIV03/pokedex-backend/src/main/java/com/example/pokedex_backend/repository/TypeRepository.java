package com.example.pokedex_backend.repository;

import com.example.pokedex_backend.model.Pokemon;
import com.example.pokedex_backend.model.Trainer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TrainerRepository extends MongoRepository<Trainer, String> {
}
