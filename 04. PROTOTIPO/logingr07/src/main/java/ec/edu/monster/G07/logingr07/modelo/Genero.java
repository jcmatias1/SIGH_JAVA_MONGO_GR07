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

/** Género del empleado (tabla PEGEN_GENER). */
@Document(collection = "PEGEN_GENER")
public class Genero implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEGEN_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoGenero;

    @Field("PEGEN_DESCRI")
    private String descripcion;

    public Genero() {
    }

    public String getCodigoGenero() {
        return codigoGenero;
    }

    public void setCodigoGenero(String codigoGenero) {
        this.codigoGenero = codigoGenero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
