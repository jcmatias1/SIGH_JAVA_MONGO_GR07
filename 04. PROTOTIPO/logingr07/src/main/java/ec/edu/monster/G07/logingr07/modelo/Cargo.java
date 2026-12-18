/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import java.io.Serializable;

/**
 * Cargo del personal dentro de un departamento (tabla PECAR_CARGO).
 */
@Document(collection = "PECAR_CARGO")
public class Cargo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private CargoId id;

    @DocumentReference
    @Field("PEDEP_CODIGO")
    private Departamento departamento;

    @Field("PECAR_DESCRI")
    private String descripcion;

    public Cargo() {
    }

    public CargoId getId() {
        return id;
    }

    public void setId(CargoId id) {
        this.id = id;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
