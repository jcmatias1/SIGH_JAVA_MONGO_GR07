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
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Sistema - tabla XESIS_SISTE.
 * Módulo o subsistema del SIGH al que pertenecen las opciones.
 */
@Document(collection = "XESIS_SISTE")
public class Sistema implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XESIS_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoSistema;

    @Field("XESIS_DESCRI")
    private String descripcionSistema;

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonIgnore
    private List<Opcion> opciones = new ArrayList<>();

    public Sistema() {
    }

    public String getCodigoSistema() {
        return codigoSistema;
    }

    public void setCodigoSistema(String codigoSistema) {
        this.codigoSistema = codigoSistema;
    }

    public String getDescripcionSistema() {
        return descripcionSistema;
    }

    public void setDescripcionSistema(String descripcionSistema) {
        this.descripcionSistema = descripcionSistema;
    }

    public List<Opcion> getOpciones() {
        return opciones;
    }

    public void setOpciones(List<Opcion> opciones) {
        this.opciones = opciones;
    }
}
