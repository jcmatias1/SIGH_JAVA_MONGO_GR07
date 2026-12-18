/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.EstadoCivil;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Repositorio MongoDB de EstadoCivil (tabla PEESC_ESTCI). */
public interface EstadoCivilRepository extends MongoRepository<EstadoCivil, String> {

    List<EstadoCivil> findAllByOrderByDescripcionAsc();
}
