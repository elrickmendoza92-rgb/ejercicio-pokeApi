
package com.pokeapi.com.mx.Service;

import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.pokeapi.com.mx.Model.PokemonResponse;

@Service
public class PokemonService {

    private final RestClient restClient;
    private final Random random = new Random();

    public PokemonService(RestClient pokeApiRestClient) {
        this.restClient = pokeApiRestClient;
    }

    public PokemonResponse obtenerPorNombreOId(String param) {
        if (param == null || param.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre o el ID no puede estar vacío");
        }
        String paramLimpio = param.trim().toLowerCase();

        return restClient.get()
                .uri("/pokemon/{param}", paramLimpio)
                .retrieve()
                .body(PokemonResponse.class);
    }

    public PokemonResponse obtenerAleatorio() {
        int idAleatorio = random.nextInt(150) + 1;
        return obtenerPorNombreOId(String.valueOf(idAleatorio));
    }
}