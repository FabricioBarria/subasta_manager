package cl.tuxpan.pruebaingreso.dtos;

import java.util.Map;

public record ErrorResponseDto(
        String error,
        Integer status,
        Map<String, String> validationErrors
) {}