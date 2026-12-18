/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Cargo;
import ec.edu.monster.G07.logingr07.modelo.CargoId;
import java.util.Comparator;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Repositorio MongoDB de Cargo (colección PECAR_CARGO).
 * El _id es compuesto: { PEDEP_CODIGO, PECAR_CODIGO }.
 */
public interface CargoRepository extends MongoRepository<Cargo, CargoId> {

    /**
     * Antes era un JPQL con join fetch. En MongoDB el departamento llega por @DocumentReference,
     * así que basta con leer todos los cargos y ordenarlos por departamento y cargo.
     */
    default List<Cargo> listarConDepartamento() {
        return findAll().stream()
                .sorted(Comparator
                        .comparing((Cargo c) -> c.getDepartamento() == null ? "" : c.getDepartamento().getDescripcion(),
                                String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Cargo::getDescripcion, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    /** Cargos de un departamento (impide eliminar departamentos en uso). Consulta _id.PEDEP_CODIGO. */
    long countByIdCodigoDepartamento(String codigoDepartamento);

    /** Evita dos cargos con el mismo nombre dentro de un departamento. */
    boolean existsByIdCodigoDepartamentoAndDescripcionIgnoreCase(String codigoDepartamento, String descripcion);

    boolean existsByIdCodigoDepartamentoAndDescripcionIgnoreCaseAndIdCodigoCargoNot(String codigoDepartamento,
            String descripcion, String codigoCargo);
}
