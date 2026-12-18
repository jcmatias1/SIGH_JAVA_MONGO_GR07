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

/** Estado civil del empleado (tabla PEESC_ESTCI). */
@Document(collection = "PEESC_ESTCI")
public class EstadoCivil implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEESC_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoEstadoCivil;

    @Field("PEESC_DESCRI")
    private String descripcion;

    public EstadoCivil() {
    }

    public String getCodigoEstadoCivil() {
        return codigoEstadoCivil;
    }

    public void setCodigoEstadoCivil(String codigoEstadoCivil) {
        this.codigoEstadoCivil = codigoEstadoCivil;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
