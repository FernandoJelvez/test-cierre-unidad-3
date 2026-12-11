package cl.ufro.isoft.rickmorty.controller;

import cl.ufro.isoft.rickmorty.dto.LocationCensusResponse;
import cl.ufro.isoft.rickmorty.exception.LocationNotFoundException;
import cl.ufro.isoft.rickmorty.service.LocationCensusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class LocationCensusController {

    private final LocationCensusService locationCensusService;

    public LocationCensusController(LocationCensusService locationCensusService) {
        this.locationCensusService = locationCensusService;
    }

    @GetMapping("/locations/{id}/census")
    public LocationCensusResponse getCensus(@PathVariable String id) {
        return locationCensusService.getCensus(id);
    }

    @ExceptionHandler(LocationNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(LocationNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
    }
}
