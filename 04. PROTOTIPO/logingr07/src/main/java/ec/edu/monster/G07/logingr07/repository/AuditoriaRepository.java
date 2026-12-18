/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Auditoria;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * Repositorio MongoDB de Auditoria (colección XEAUD_AUDIT).
 */
public interface AuditoriaRepository extends MongoRepository<Auditoria, Long> {

    @Query("{ 'XEUSU_CODIGO': ?0 }")
    List<Auditoria> findByUsuarioCodigoUsuario(String codigoUsuario);

    List<Auditoria> findTop300ByOrderByFechaHoraDesc();
}
