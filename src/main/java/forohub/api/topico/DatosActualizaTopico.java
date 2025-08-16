package forohub.api.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosActualizaTopico(
        @NotNull Long id,
        String titulo,
        String mensaje,
        String fecha_de_creacion,
        String status,
        String autor,
        String curso)
{}
