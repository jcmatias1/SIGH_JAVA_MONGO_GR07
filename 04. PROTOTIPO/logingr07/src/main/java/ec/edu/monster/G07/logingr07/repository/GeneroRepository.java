/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Genero;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Repositorio MongoDB de Genero (tabla PEGEN_GENER). */
public interface GeneroRepository extends MongoRepository<Genero, String> {

    List<Genero> findAllByOrderByDescripcionAsc();
}
