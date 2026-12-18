/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Seguridad
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import java.io.Serializable;

/**
 * Entidad Estado - tabla XEEST_ESTAD.
 * Estado del usuario (Activo, Inactivo, Bloqueado).
 */
@Document(collection = "XEEST_ESTAD")
public class Estado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XEEST_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoEstado;

    @Field("XEEST_DESCRI")
    private String descripcionEstado;

    public Estado() {
    }

    public String getCodigoEstado() {
        return codigoEstado;
    }

    public void setCodigoEstado(String codigoEstado) {
        this.codigoEstado = codigoEstado;
    }

    public String getDescripcionEstado() {
        return descripcionEstado;
    }

    public void setDescripcionEstado(String descripcionEstado) {
        this.descripcionEstado = descripcionEstado;
    }
}
