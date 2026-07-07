package ar.edu.utn.frba.ddsi.climalert.models.entities;

import java.time.LocalDateTime;

public record LecturaClima (
        Float temp_c,
        Integer humidity,
        String location,
        LocalDateTime last_updated
) {}
