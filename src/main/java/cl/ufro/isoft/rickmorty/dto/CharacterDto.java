package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CharacterDto(
        @JsonProperty("id")
        int id,
        @JsonProperty("nombre")
        String nombre,
        @JsonProperty("episodios")
        long episodios
) {
}
