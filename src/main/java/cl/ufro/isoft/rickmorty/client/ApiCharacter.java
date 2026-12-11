package cl.ufro.isoft.rickmorty.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiCharacter(
        int id,
        String name,
        String status,
        String species,
        String gender,
        Place location,
        List<String> episode) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Place(String name, String url) {
    }
}
