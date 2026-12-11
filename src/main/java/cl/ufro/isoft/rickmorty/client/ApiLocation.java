package cl.ufro.isoft.rickmorty.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiLocation(
        int id,
        String name,
        String type,
        String dimension,
        List<String> residents,
        String url) {
}
