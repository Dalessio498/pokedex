package br.com.senai.pokemon.Controller;

import br.com.senai.pokemon.Model.Pokemon;
import br.com.senai.pokemon.Repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pokedex")
@CrossOrigin(origins = "http://localhost:3000")
public class PokemonController {

    @Autowired
    private PokemonRepository pokemonRepository;

    @PostMapping
    public Pokemon cadastrarPokemon(@RequestBody Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    @GetMapping
    public List<Pokemon> listarPokemons() {
        return pokemonRepository.findAll();
    }



}
