package cl.ufro.isoft.rickmorty.service;

import cl.ufro.isoft.rickmorty.client.ApiCharacter;
import cl.ufro.isoft.rickmorty.dto.LostCharacterResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class LoshCharacterService {

    static final int Primer_Id = 1;
    static final int Ultimo_Id = 100;

    private final RestClient restClient;

    private volatile List<LostCharacterResponse> cache;


}
