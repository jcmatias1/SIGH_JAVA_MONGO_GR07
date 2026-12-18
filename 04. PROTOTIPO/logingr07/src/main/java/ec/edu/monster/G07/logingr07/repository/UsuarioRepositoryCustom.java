/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Usuario;
import java.util.Optional;

/** Consultas de Usuario que necesitan datos de otra colección (PEEMP_EMPLE). */
public interface UsuarioRepositoryCustom {

    /** Usuario cuyo empleado tiene ese correo (recuperación de contraseña). */
    Optional<Usuario> findFirstByEmpleadoEmailIgnoreCase(String email);
}
