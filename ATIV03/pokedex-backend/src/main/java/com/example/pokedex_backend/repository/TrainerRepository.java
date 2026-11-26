package com.example.pokedex_backend.repository;

import com.example.pokedex_backend.model.Pokemon;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PokemonRepository extends MongoRepository<Pokemon, String> {
}
