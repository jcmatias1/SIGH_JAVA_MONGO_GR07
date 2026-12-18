/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Usuario;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 * Repositorio MongoDB de Usuario (colección XEUSU_USUAR).
 * empleado y estado se guardan como referencias: PEEMP_CODIGO y XEEST_CODIGO.
 */
public interface UsuarioRepository extends MongoRepository<Usuario, String>, UsuarioRepositoryCustom {

    @Query("{ 'XEEST_CODIGO': ?0 }")
    List<Usuario> findByEstadoCodigoEstado(String codigoEstado);

    /** ¿El empleado ya tiene cuenta? */
    @Query(value = "{ 'PEEMP_CODIGO': ?0 }", exists = true)
    boolean existsByEmpleadoCodigoEmpleado(String codigoEmpleado);

    /** ¿El empleado tiene una cuenta en un estado distinto al indicado? */
    @Query(value = "{ 'PEEMP_CODIGO': ?0, 'XEEST_CODIGO': { '$ne': ?1 } }", exists = true)
    boolean existsByEmpleadoCodigoEmpleadoAndEstadoCodigoEstadoNot(String codigoEmpleado, String codigoEstado);

    /** Equivale al getReferenceById de JPA: devuelve el documento por su _id. */
    default Usuario getReferenceById(String id) {
        return findById(id).orElseThrow(() -> new java.util.NoSuchElementException("No existe Usuario con _id " + id));
    }
}
