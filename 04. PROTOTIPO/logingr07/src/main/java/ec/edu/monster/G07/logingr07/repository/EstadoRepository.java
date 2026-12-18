/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Seguridad
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Estado;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Repositorio MongoDB de Estado: hereda listar, buscar, guardar y eliminar de MongoRepository.
 */
public interface EstadoRepository extends MongoRepository<Estado, String> {

    /** Equivale al getReferenceById de JPA: devuelve el documento por su _id. */
    default Estado getReferenceById(String id) {
        return findById(id).orElseThrow(() -> new java.util.NoSuchElementException("No existe Estado con _id " + id));
    }
}
