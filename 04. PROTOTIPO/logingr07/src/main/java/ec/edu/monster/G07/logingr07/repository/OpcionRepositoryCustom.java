/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Opcion;
import java.util.List;

/** Consultas de Opcion que combinan varias colecciones (antes eran JOIN en JPQL). */
public interface OpcionRepositoryCustom {

    /** Opciones vigentes de los perfiles vigentes del usuario, ordenadas por sistema y opción. */
    List<Opcion> findOpcionesPermitidas(String codigoUsuario);
}
