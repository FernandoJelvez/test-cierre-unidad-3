package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;


public record LocationCensusResponse(
        int id,
        String nombre,
        String tipo,
        String dimension,
        @JsonProperty("total_residentes") int totalResidentes,
        @JsonProperty("estado_residentes") Map<String, Integer> estadoResidentes) {
}
