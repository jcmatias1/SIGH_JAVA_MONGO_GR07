/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.TipoSangre;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Repositorio MongoDB de TipoSangre (tabla PETSA_TIPSA). */
public interface TipoSangreRepository extends MongoRepository<TipoSangre, String> {

    List<TipoSangre> findAllByOrderByCodigoTipoSangreAsc();
}
