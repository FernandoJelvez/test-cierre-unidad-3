package cl.ufro.isoft.rickmorty.service;

import cl.ufro.isoft.rickmorty.dto.CharacterDto;
import cl.ufro.isoft.rickmorty.dto.SpeciesDominanceDto;
import cl.ufro.isoft.rickmorty.dto.api.Character;
import cl.ufro.isoft.rickmorty.dto.api.CharactersResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class SpeciesDominanceService {
    public SpeciesDominanceDto getSpeciesDominance(String species, List<CharactersResult> pages){
        int count = pages.getFirst().info().count();
        ArrayList<Character> characters = new ArrayList<>();
        for (CharactersResult result : pages) {
            characters.addAll(Arrays.asList(result.results()));
        }

        List<CharacterDto> characterDtos = characters.stream().map(
                (e)-> new CharacterDto(e.id(),e.name(),Arrays.stream(e.episode()).count())
        ).sorted(Comparator.comparingLong(CharacterDto::episodios).reversed().thenComparing(CharacterDto::id)).toList();

        CharacterDto dominant = characterDtos.getFirst();

        String formatedSpecies = species.substring(0,1).toUpperCase() + species.substring(1).toLowerCase();
        return new SpeciesDominanceDto(formatedSpecies,count,dominant);
    }
}
