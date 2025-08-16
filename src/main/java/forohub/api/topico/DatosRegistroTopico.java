package forohub.api.topico;

import jakarta.validation.constraints.NotBlank;

//*** DTO       //Validation
//Incluye los GETS y Getter
public record DatosRegistroTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank String fecha_de_creacion,
        @NotBlank String autor,
        @NotBlank String curso
) {
}
