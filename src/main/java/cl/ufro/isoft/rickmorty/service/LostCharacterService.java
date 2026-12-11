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
public class LostCharacterService {

    static final int PRIMER_ID = 1;
    static final int ULTIMO_ID = 100;

    private final RestClient restClient;

    private volatile List<LostCharacterResponse> cache;

    public LostCharacterService(RestClient rickMortyRestClient) {
        this.restClient = rickMortyRestClient;
    }

    public List<LostCharacterResponse> findLostCharacters() {
        List<LostCharacterResponse> resultado = cache;
        if (resultado == null) {
            resultado = fetchLostCharacters();
            cache = resultado;
        }
        return resultado;
    }

    private List<LostCharacterResponse> fetchLostCharacters() {
        String ids = IntStream.rangeClosed(PRIMER_ID, ULTIMO_ID)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));

        List<ApiCharacter> personajes = restClient.get()
                .uri("/character/[" + ids + "]")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ApiCharacter>>() { });

        if (personajes == null) {
            return List.of();
        }

        return personajes.stream()
                .filter(p -> "unknown".equals(p.status()) && "Alien".equals(p.species()))
                .sorted(Comparator.comparingInt(ApiCharacter::id))
                .map(LostCharacterService::toResponse)
                .toList();
    }

    private static LostCharacterResponse toResponse(ApiCharacter p) {
        String ubicacion = p.location() != null ? p.location().name() : "unknown";
        int episodios = p.episode() != null ? p.episode().size() : 0;
        return new LostCharacterResponse(p.id(), p.name(), p.gender(), ubicacion, episodios);
    }
}
