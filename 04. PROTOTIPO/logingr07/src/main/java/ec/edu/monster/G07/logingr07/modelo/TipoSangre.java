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

/** Tipo de sangre (tabla PETSA_TIPSA). */
@Document(collection = "PETSA_TIPSA")
public class TipoSangre implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PETSA_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoTipoSangre;

    @Field("PETSA_DESCRI")
    private String descripcion;

    public TipoSangre() {
    }

    public String getCodigoTipoSangre() {
        return codigoTipoSangre;
    }

    public void setCodigoTipoSangre(String codigoTipoSangre) {
        this.codigoTipoSangre = codigoTipoSangre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
