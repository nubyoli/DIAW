package com.example.pokedex_backend.repository;

import com.example.pokedex_backend.model.Trainer;
import com.example.pokedex_backend.model.Type;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TypeRepository extends MongoRepository<Type, String> {
}
