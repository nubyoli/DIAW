package com.example.pokedex_backend.controller;

import com.example.pokedex_backend.model.Pokemon;
import com.example.pokedex_backend.service.PokemonService;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemons")
public class PokemonController {
    private final PokemonService service;

    public PokemonController(PokemonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pokemon> list() { return service.list(); }

    @GetMapping("/{id}")
    public Pokemon get(@PathVariable int id) { return service.get(id); }

    @PostMapping
    public ResponseEntity<Pokemon> create(@RequestBody Pokemon body) {
        Pokemon created = service.create(body);
        return ResponseEntity.created(URI.create("/api/pokemons/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public Pokemon update(@PathVariable int id, @RequestBody Pokemon body) {
        return service.update(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) { service.delete(id); }
}
