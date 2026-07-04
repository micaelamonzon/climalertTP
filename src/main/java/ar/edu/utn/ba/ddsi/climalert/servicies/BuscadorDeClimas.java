package ar.edu.utn.ba.ddsi.climalert.servicies;

import ar.edu.utn.ba.ddsi.climalert.config.RestWeatherProperties;
import ar.edu.utn.ba.ddsi.climalert.dto.ClimasActuales;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.lang.reflect.Array;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

@Component
public class BuscadorDeClimas {
    private final RestTemplate restTemplate;
    private final RestWeatherProperties properties;

    public BuscadorDeClimas(RestTemplate restTemplate, RestWeatherProperties properties){
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

   public List<ClimasActuales> buscarPorCiudad(String nombre){
            URI uri = UriComponentsBuilder.fromUriString(properties.getBaseUrl())
                    .path("/current.json") // ENDPOINT
                    .queryParam("key", "3ed5cb01bd31476ab19180738262705")
                    .queryParam("q", nombre)
                    .build()
                    .toUri();

            ClimasActuales[] cuerpo = restTemplate.getForObject(uri, ClimasActuales[].class);
            return cuerpo == null || cuerpo.length == 0 ? List.of() : Arrays.asList(cuerpo);
        }
    }

