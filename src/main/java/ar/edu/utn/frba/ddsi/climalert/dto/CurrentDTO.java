package ar.edu.utn.frba.ddsi.climalert.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record CurrentDTO(
        Float temp_c,
        Integer humidity,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
        LocalDateTime last_updated

) {}
