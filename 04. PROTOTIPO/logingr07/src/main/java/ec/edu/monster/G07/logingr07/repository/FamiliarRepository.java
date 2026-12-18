/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Familiar;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * Repositorio MongoDB de Familiar (colección PEFAM_FAMIL).
 */
public interface FamiliarRepository extends MongoRepository<Familiar, Integer> {

    List<Familiar> findAllByOrderByCodigoAsc();

    /** Borra todos los registros del empleado: db.PEFAM_FAMIL.deleteMany({ PEEMP_CODIGO: codigo }). */
    @Query(value = "{ 'PEEMP_CODIGO': ?0 }", delete = true)
    void borrarDeEmpleado(String codigoEmpleado);
}
