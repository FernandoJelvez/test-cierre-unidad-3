package cl.ufro.isoft.rickmorty.controller;

import cl.ufro.isoft.rickmorty.dto.api.CharactersResult;
import cl.ufro.isoft.rickmorty.service.SpeciesDominanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;

@Controller
public class SpeciesDominanceController {
    private final SpeciesDominanceService speciesDominanceService;

    public SpeciesDominanceController(SpeciesDominanceService speciesDominanceService) {
        this.speciesDominanceService = speciesDominanceService;
    }

    @GetMapping("/characters/species-dominance/{species}")
    public ResponseEntity<?> getSpeciesDominance(@PathVariable("species") String species){
        ArrayList<CharactersResult> results = new ArrayList<>();
        CharactersResult result = RestClient.create("https://rickandmortyapi.com/api/character/?page=1&species="+species).get().retrieve().body(CharactersResult.class);
        assert result != null;
        results.add(result);
        for (int i=2; i <= result.info().pages();i++) {
            results.add(
                    RestClient.create("https://rickandmortyapi.com/api/character/?page=1&species="+species).get()
                            .retrieve().body(CharactersResult.class)
            );
        }
        return new ResponseEntity<>(speciesDominanceService.getSpeciesDominance(species,results) ,HttpStatus.OK);
    }
}
