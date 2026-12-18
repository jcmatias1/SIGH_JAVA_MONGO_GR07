/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Seguridad
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Opcion - tabla XEOPC_OPCIO.
 * Opción (permiso o pantalla) de un sistema.
 */
@Document(collection = "XEOPC_OPCIO")
public class Opcion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XEOPC_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoOpcion;

    @Field("XEOPC_DESCRI")
    private String descripcionOpcion;

    @Field("XEOPC_URL")
    private String urlOpcion;

    @DocumentReference
    @Field("XESIS_CODIGO")
    private Sistema sistema;

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonIgnore
    private List<OpcPer> perfiles = new ArrayList<>();

    public Opcion() {
    }

    public String getCodigoOpcion() {
        return codigoOpcion;
    }

    public void setCodigoOpcion(String codigoOpcion) {
        this.codigoOpcion = codigoOpcion;
    }

    public String getDescripcionOpcion() {
        return descripcionOpcion;
    }

    public void setDescripcionOpcion(String descripcionOpcion) {
        this.descripcionOpcion = descripcionOpcion;
    }

    public String getUrlOpcion() {
        return urlOpcion;
    }

    public void setUrlOpcion(String urlOpcion) {
        this.urlOpcion = urlOpcion;
    }

    public Sistema getSistema() {
        return sistema;
    }

    public void setSistema(Sistema sistema) {
        this.sistema = sistema;
    }

    public List<OpcPer> getPerfiles() {
        return perfiles;
    }

    public void setPerfiles(List<OpcPer> perfiles) {
        this.perfiles = perfiles;
    }
}
