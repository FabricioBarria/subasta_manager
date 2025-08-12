package cl.tuxpan.pruebaingreso.dtos;

//public record ReqAddApuestaDto(Integer itemId, String usuarioNombre, Integer montoApuesta) {}

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ReqAddApuestaDto(
        Integer itemId,

        @NotBlank(message = "El nombre de usuario no puede estar vacío")
        @Size(min = 5, max = 50, message = "El nombre de usuario debe tener entre 5 y 50 caracteres")
        String usuarioNombre,

        @Min(value = 1000, message = "El monto mínimo de apuesta es 1000")
        @Max(value = 999999999, message = "El monto máximo de apuesta es 999999999")
        Integer montoApuesta
) {}
