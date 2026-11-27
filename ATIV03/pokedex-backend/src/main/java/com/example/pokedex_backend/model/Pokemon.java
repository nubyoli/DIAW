package com.example.pokedex_backend.model;

import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("Pokemon")
public record Pokemon(@Id Integer id, String name, Integer hp, Integer attack, Integer defense,
                      Integer specialAttack, Integer specialDefense, Integer speed, List<String> types) {}
