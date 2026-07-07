package ar.edu.utn.frba.ddsi.climalert.services.adapters;

import ar.edu.utn.frba.ddsi.climalert.models.entities.LecturaClima;

public interface WeatherAdapter {
    LecturaClima obtenerLectura(String ciudad);
}
