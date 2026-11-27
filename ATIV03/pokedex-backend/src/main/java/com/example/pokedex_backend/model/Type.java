package com.example.pokedex_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Types")
public record Type(
        @Id String id,
        String name
) {

    @PersistenceCreator
    public Type {
    }

    public Type(String name) {
        this(null, name);
    }
}
