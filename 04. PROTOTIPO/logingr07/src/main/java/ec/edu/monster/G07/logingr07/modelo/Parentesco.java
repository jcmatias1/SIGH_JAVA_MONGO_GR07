/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import java.io.Serializable;

/** Parentesco de un familiar (tabla PEPAR_PAREN). */
@Document(collection = "PEPAR_PAREN")
public class Parentesco implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEPAR_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoParentesco;

    @Field("PEPAR_DESCRI")
    private String descripcion;

    public Parentesco() {
    }

    public String getCodigoParentesco() {
        return codigoParentesco;
    }

    public void setCodigoParentesco(String codigoParentesco) {
        this.codigoParentesco = codigoParentesco;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
