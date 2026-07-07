package ar.edu.utn.frba.ddsi.climalert.services.adapters;

import ar.edu.utn.frba.ddsi.climalert.dto.LecturaDTO;
import ar.edu.utn.frba.ddsi.climalert.models.entities.LecturaClima;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherApiAdapter implements WeatherAdapter {
    private final RestTemplate restTemplate;

    @Value("${api.url}")
    private String url;

    @Value("${api.key}")
    private String key;

    public WeatherApiAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public LecturaClima obtenerLectura(String ciudad) {

        LecturaDTO dto = restTemplate.getForObject(
                url + "current.json?key=" + key + "&q=" + ciudad,
                LecturaDTO.class
        );

        return new LecturaClima(
                dto.current().temp_c(),
                dto.current().humidity(),
                dto.location().name() + " " + dto.location().country(),
                dto.current().last_updated()
        );
    }
}
