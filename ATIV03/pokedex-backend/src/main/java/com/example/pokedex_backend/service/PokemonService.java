package com.example.pokedex_backend.service;

import com.example.pokedex_backend.model.Pokemon;
import com.example.pokedex_backend.repository.PokemonRepository;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PokemonService {
    private final PokemonRepository repository;
    private final MongoTemplate mongo;

    public PokemonService(PokemonRepository repository, MongoTemplate mongo) {
        this.repository = repository;
        this.mongo = mongo;
    }

    public List<Pokemon> list() {
        return repository.findAll();
    }

    public Pokemon get(int id) {
        return repository.findById(id).orElseThrow(this::missing);
    }

    public Pokemon create(Pokemon body) {
        Pokemon pokemon = validated(body.id(), body);
        try {
            return repository.insert(pokemon);
        } catch (DuplicateKeyException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Número já cadastrado.");
        }
    }

    public Pokemon update(int id, Pokemon body) {
        if (body.id() != null && body.id() != id) {
            throw invalid("O número informado deve corresponder ao da rota.");
        }
        Pokemon pokemon = validated(id, body);
        if (mongo.findAndReplace(byId(id), pokemon) == null) throw missing();
        return pokemon;
    }

    public void delete(int id) {
        if (mongo.remove(byId(id), Pokemon.class).getDeletedCount() == 0) throw missing();
    }

    private Query byId(int id) {
        return Query.query(Criteria.where("_id").is(id));
    }

    private Pokemon validated(Integer id, Pokemon p) {
        if (id == null || id < 1 || p.name() == null || p.name().isBlank()) {
            throw invalid("Informe um número positivo e um nome.");
        }
        if (Stream.of(p.hp(), p.attack(), p.defense(), p.specialAttack(), p.specialDefense(), p.speed())
                .anyMatch(value -> value == null || value < 0)) {
            throw invalid("Informe seis atributos inteiros maiores ou iguais a zero.");
        }
        if (p.types() == null ||
                p.types().stream().anyMatch(type -> type == null || type.isBlank())) {
            throw invalid("Informe os tipos como uma lista de nomes.");
        }
        List<String> types = p.types().stream().map(String::trim).distinct().toList();
        return new Pokemon(id, p.name().trim(), p.hp(), p.attack(), p.defense(),
                p.specialAttack(), p.specialDefense(), p.speed(), types);
    }

    private ResponseStatusException invalid(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    private ResponseStatusException missing() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Pokémon não encontrado.");
    }
}
