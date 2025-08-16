package forohub.api.controller;

import forohub.api.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

//***DTO
@RestController  //Escuchar: Identifique el Controller
@RequestMapping("/topicos")  //localhost:8080
public class TopicoController {

    //--> *3* LOMBOK
    //Crear una Instancia heredado de esa Interface.
    @Autowired
    private TopicoRepository repository;

    @Transactional  //springboot  -->Agregando datos y modificaciones en la BD
    @PostMapping  //POST:GRABARs Para Registrar TOPICOS  //DTO Datos Recibiendo
    public void registrar(@RequestBody @Valid DatosRegistroTopico datos){
        //--> *1* DTO
        System.out.println(datos);
        //--> *2* JPA
        repository.save(new TopicoJPA(datos));
    }

    //Get/LISTAR Lectura:  Devolviendo una lista de Topicos
    @GetMapping                     //org.springframework.data.domain
    public Page<DatosListaTopicoJPA> listar(@PageableDefault(size=10, sort={"curso"}) Pageable paginacion){
        //llamar al Repository              //Busca Constructor
        //return repository.findAll(paginacion).map(DatosListaTopicoJPA::new);
        return repository.findAllByActivoTrue (paginacion).map(DatosListaTopicoJPA::new);
    }

    //DatosActualizacion Topico
    @Transactional
    @PutMapping //MODIFICAR
    public void actualizartopico(@RequestBody @Valid DatosActualizaTopico datos){
        var topicoJPA = repository.getReferenceById(datos.id());
        topicoJPA.DatosActualizacionTopico(datos);
    }

    //Borrar de manera LOgica.
    @Transactional
    @DeleteMapping("/{id}")
    //Borrado Fisico
    public void eliminar(@PathVariable Long id){
        //repository.deleteById(id);  //Elimina-Fisico
        var topicoJPA = repository.getReferenceById(id);  //Elimina-LOGICO
        topicoJPA.eliminar();
    }
}

