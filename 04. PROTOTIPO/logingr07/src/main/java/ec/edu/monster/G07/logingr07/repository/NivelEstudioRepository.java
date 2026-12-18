/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.NivelEstudio;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Repositorio MongoDB de NivelEstudio (tabla PENIV_NIVEL). */
public interface NivelEstudioRepository extends MongoRepository<NivelEstudio, String> {

    List<NivelEstudio> findAllByOrderByCodigoNivelAsc();
}
