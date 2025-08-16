package forohub.api.topico;

import jakarta.validation.constraints.NotBlank;

public record DatosListaTopicoJPA(
        Long id,
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank String fecha_de_creacion,
        @NotBlank String autor,
        @NotBlank String curso
) {
    public DatosListaTopicoJPA(TopicoJPA topico) {
        this(topico.getId(),
             topico.getTitulo(),
             topico.getMensaje(),
             topico.getFecha_de_creacion(),
             topico.getAutor(),
             topico.getCurso()
        );
    }
}
