/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Sesion;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * Repositorio MongoDB de Sesion (colección XESES_SESIO).
 */
public interface SesionRepository extends MongoRepository<Sesion, Long> {

    @Query("{ 'XEUSU_CODIGO': ?0 }")
    List<Sesion> findByUsuarioCodigoUsuario(String codigoUsuario);

    /** Sesiones del usuario de la más reciente a la más antigua. */
    @Query(value = "{ 'XEUSU_CODIGO': ?0 }", sort = "{ 'XESES_FECINI': -1 }")
    List<Sesion> buscarPorUsuarioRecientes(String codigoUsuario);

    /** Las 5 sesiones más recientes del usuario. */
    default List<Sesion> findTop5ByUsuarioCodigoUsuarioOrderByFechaInicioDesc(String codigoUsuario) {
        return buscarPorUsuarioRecientes(codigoUsuario).stream().limit(5).toList();
    }
}
