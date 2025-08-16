package forohub.api.topico;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Table(name = "topicos")
@Entity(name = "Topico")
//Lombok
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")


//@Getter                 //Generar Automatico esos Getter y Setter
//@NoArgsConstructor      //Crear Constructor que no tiene argumento.
//@AllArgsConstructor     //Genera un constructor que tiene todos atributos de MedicoJPA
//@EqualsAndHashCode(of = "id")  //Sistema identifique, 2 objetos son iguales SI ID ES =

public class TopicoJPA {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean activo;
    private String titulo;	 //*Unico	*Obligatorio
    private String mensaje;	 //*Unico	*Obligatorio
    private String fecha_de_creacion;
    private String autor;    //			*Obligatorio
    private String curso;	 //     	*Obligatorio

    //Constructor lo Pide TopicoController
    public TopicoJPA(DatosRegistroTopico datos){
        this.id=null;
        this.activo=true;
        this.titulo=datos.titulo();
        this.mensaje=datos.mensaje();
        this.fecha_de_creacion=datos.fecha_de_creacion();
    //this.activo=true;
        this.autor=datos.autor();
        this.curso=datos.curso();
    }

    public void DatosActualizacionTopico(@Valid DatosActualizaTopico datos) {
        //Chequear si vinieron los Datos o estan NULOS.
        if (datos.titulo() != null){
            this.titulo=datos.titulo();
        }
        if (datos.mensaje() != null){
            this.mensaje=datos.mensaje();
        }
        if (datos.fecha_de_creacion() != null){
            this.fecha_de_creacion=datos.fecha_de_creacion();
        }

        if (datos.autor() != null){
            this.autor=datos.autor();
        }
        if (datos.curso() != null){
            this.curso=datos.curso();
        }
    }

    public void eliminar() {
        this.activo = false;
    }
}
