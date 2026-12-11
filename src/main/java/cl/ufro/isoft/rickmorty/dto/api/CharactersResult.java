package cl.ufro.isoft.rickmorty.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CharactersResult(
        @JsonProperty("info")
        CharactersResultInfo info,
        @JsonProperty("results")
        Character[] results
) {
}
