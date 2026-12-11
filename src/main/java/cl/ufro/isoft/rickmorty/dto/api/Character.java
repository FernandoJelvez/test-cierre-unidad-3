package cl.ufro.isoft.rickmorty.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Character(
        @JsonProperty("id")
        int id,
        @JsonProperty("name")
        String name,
        @JsonProperty("status")
        String status,
        @JsonProperty("species")
        String species,
        @JsonProperty("type")
        String type,
        @JsonProperty("gender")
        String gender,
        @JsonProperty("episode")
        String[] episode
) {

}
