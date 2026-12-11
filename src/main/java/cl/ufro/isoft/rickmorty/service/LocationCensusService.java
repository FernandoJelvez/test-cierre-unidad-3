package cl.ufro.isoft.rickmorty.service;

import cl.ufro.isoft.rickmorty.client.ApiCharacter;
import cl.ufro.isoft.rickmorty.client.ApiLocation;
import cl.ufro.isoft.rickmorty.dto.LocationCensusResponse;
import cl.ufro.isoft.rickmorty.exception.LocationNotFoundException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class LocationCensusService {

    private static final List<String> ESTADOS = List.of("Alive", "Dead", "unknown");

    private final RestClient restClient;

    private final Map<Integer, LocationCensusResponse> cache = new ConcurrentHashMap<>();

    public LocationCensusService(RestClient rickMortyRestClient) {
        this.restClient = rickMortyRestClient;
    }

    public LocationCensusResponse getCensus(String id) {
        int locationId = parseId(id);
        LocationCensusResponse censo = cache.get(locationId);
        if (censo == null) {
            censo = buildCensus(locationId, id);
            cache.put(locationId, censo);
        }
        return censo;
    }

    private static int parseId(String id) {
        try {
            int valor = Integer.parseInt(id);
            if (valor > 0) {
                return valor;
            }
        } catch (NumberFormatException ignored) {
        }
        throw new LocationNotFoundException(id);
    }

    private LocationCensusResponse buildCensus(int locationId, String idOriginal) {
        ApiLocation ubicacion = fetchLocation(locationId, idOriginal);

        List<String> urlsResidentes = ubicacion.residents() != null ? ubicacion.residents() : List.of();
        Map<String, Integer> estados = new LinkedHashMap<>();
        ESTADOS.forEach(estado -> estados.put(estado, 0));

        for (ApiCharacter residente : fetchResidents(urlsResidentes)) {
            estados.merge(residente.status(), 1, Integer::sum);
        }

        return new LocationCensusResponse(
                ubicacion.id(),
                ubicacion.name(),
                ubicacion.type(),
                ubicacion.dimension(),
                urlsResidentes.size(),
                estados);
    }

    private ApiLocation fetchLocation(int locationId, String idOriginal) {
        try {
            ApiLocation ubicacion = restClient.get()
                    .uri("/location/{id}", locationId)
                    .retrieve()
                    .body(ApiLocation.class);
            if (ubicacion == null || ubicacion.url() == null || ubicacion.url().isBlank()) {
                throw new LocationNotFoundException(idOriginal);
            }
            return ubicacion;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new LocationNotFoundException(idOriginal);
            }
            throw e;
        }
    }

    private List<ApiCharacter> fetchResidents(List<String> urlsResidentes) {
        if (urlsResidentes.isEmpty()) {
            return List.of();
        }
        String ids = urlsResidentes.stream()
                .map(url -> url.substring(url.lastIndexOf('/') + 1))
                .collect(Collectors.joining(","));
        List<ApiCharacter> residentes = restClient.get()
                .uri("/character/[" + ids + "]")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ApiCharacter>>() { });
        return residentes != null ? residentes : List.of();
    }
}
