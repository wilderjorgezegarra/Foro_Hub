package forohub.api.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//*** LOMBOK
//Tipo JPA que vamos a estar enviando a la BD. Para CRUD.
public interface TopicoRepository extends JpaRepository<TopicoJPA, Long> {

    Page<TopicoJPA> findAllByActivoTrue(Pageable paginacion);
}
