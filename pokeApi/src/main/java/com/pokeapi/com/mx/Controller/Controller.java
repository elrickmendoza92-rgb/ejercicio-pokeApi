package com.pokeapi.com.mx.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pokeapi.com.mx.Model.PokemonResponse;
import com.pokeapi.com.mx.Service.PokemonService;

@RestController
@RequestMapping("/api/pokemon")
@CrossOrigin(origins = "*")
public class Controller {
	
	private final PokemonService pokemonService;
	
	public Controller(PokemonService pokemonService) {
		this.pokemonService = pokemonService;
	}
	
	@GetMapping("/{param}")
	public ResponseEntity<PokemonResponse> buscarPokemon(@PathVariable("param") String param) {
		return ResponseEntity.ok(pokemonService.obtenerPorNombreOId(param));
	}
	
	@GetMapping("/random")
	public ResponseEntity<PokemonResponse> buscarAleatorio() {
		return ResponseEntity.ok(pokemonService.obtenerAleatorio());
	}

}
