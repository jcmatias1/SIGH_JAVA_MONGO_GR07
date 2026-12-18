/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.TokenRecuperacion;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * Repositorio MongoDB de TokenRecuperacion (colección XEREC_RECUP).
 */
public interface TokenRecuperacionRepository extends MongoRepository<TokenRecuperacion, Long> {

    Optional<TokenRecuperacion> findByToken(String token);

    /** Enlaces pedidos por el usuario después de la fecha indicada. */
    @Query(value = "{ 'XEUSU_CODIGO': ?0, 'XEREC_FECCRE': { '$gt': ?1 } }", count = true)
    long countByUsuarioCodigoUsuarioAndFechaCreacionAfter(String codigoUsuario, LocalDateTime fecha);
}
