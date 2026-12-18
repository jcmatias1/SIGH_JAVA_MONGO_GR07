/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Opcion;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * Repositorio MongoDB de Opcion (colección XEOPC_OPCIO).
 * findOpcionesPermitidas está implementado en OpcionRepositoryImpl.
 */
public interface OpcionRepository extends MongoRepository<Opcion, String>, OpcionRepositoryCustom {

    @Query("{ 'XESIS_CODIGO': ?0 }")
    List<Opcion> findBySistemaCodigoSistema(String codigoSistema);
}
