package com.example.pokedex_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "Trainer")
public record Trainer(
        @Id String id,
        String name,
        Integer badges,
        @DBRef List<Pokemon> pokemons
) {

    @PersistenceCreator
    public Trainer {
    }

    public Trainer(String name, Integer badges, List<Pokemon> pokemons) {
        this(null, name, badges, pokemons);
    }
}
