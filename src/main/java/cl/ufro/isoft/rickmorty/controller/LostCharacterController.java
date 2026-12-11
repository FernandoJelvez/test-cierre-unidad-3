package cl.ufro.isoft.rickmorty.controller;

import cl.ufro.isoft.rickmorty.dto.LostCharacterResponse;
import cl.ufro.isoft.rickmorty.service.LostCharacterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LostCharacterController {

    private final LostCharacterService lostCharacterService;

    public LostCharacterController(LostCharacterService lostCharacterService) {
        this.lostCharacterService = lostCharacterService;
    }

    @GetMapping("/characters/lost")
    public List<LostCharacterResponse> getLostCharacters() {
        return lostCharacterService.findLostCharacters();
    }
}
