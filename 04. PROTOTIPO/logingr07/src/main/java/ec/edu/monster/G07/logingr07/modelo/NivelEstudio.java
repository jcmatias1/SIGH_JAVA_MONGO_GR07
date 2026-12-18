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

/** Nivel de estudio (tabla PENIV_NIVEL). */
@Document(collection = "PENIV_NIVEL")
public class NivelEstudio implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PENIV_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoNivel;

    @Field("PENIV_DESCRI")
    private String descripcion;

    public NivelEstudio() {
    }

    public String getCodigoNivel() {
        return codigoNivel;
    }

    public void setCodigoNivel(String codigoNivel) {
        this.codigoNivel = codigoNivel;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
