package com.example.pokedex_backend.dto;

import org.springframework.data.annotation.Id;

import java.util.List;

public record CreatePokemonRequest(
        String name,
        Integer hp,
        Integer attack,
        Integer defense,
        Integer specialAttack,
        Integer specialDefense,
        Integer speed,
        List<String> typesId
) {
}
