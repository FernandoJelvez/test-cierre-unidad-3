package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SpeciesDominanceDto(
        @JsonProperty("especie")
        String especie,
        @JsonProperty("total_personajes")
        int total_personajes,
        @JsonProperty("personaje_mas_frecuente")
        CharacterDto personaje_mas_frecuente
) {}
