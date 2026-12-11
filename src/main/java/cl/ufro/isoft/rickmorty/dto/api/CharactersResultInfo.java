package cl.ufro.isoft.rickmorty.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CharactersResultInfo (
        @JsonProperty("count")
        int count,
        @JsonProperty("pages")
        int pages,
        @JsonProperty("next")
        String next
){}
