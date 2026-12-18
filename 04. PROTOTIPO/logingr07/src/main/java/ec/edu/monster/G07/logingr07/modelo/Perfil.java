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
 * Entidad Perfil - tabla XEPER_PERFI.
 * Perfil o rol del sistema (Administrador, Médico, Enfermero...).
 */
@Document(collection = "XEPER_PERFI")
public class Perfil implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XEPER_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoPerfil;

    @Field("XEPER_DESCRI")
    private String descripcionPerfil;

    @Field("XEPER_OBSERV")
    private String observaciones;

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonIgnore
    private List<UsuPer> usuarios = new ArrayList<>();

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonIgnore
    private List<OpcPer> opciones = new ArrayList<>();

    public Perfil() {
    }

    public String getCodigoPerfil() {
        return codigoPerfil;
    }

    public void setCodigoPerfil(String codigoPerfil) {
        this.codigoPerfil = codigoPerfil;
    }

    public String getDescripcionPerfil() {
        return descripcionPerfil;
    }

    public void setDescripcionPerfil(String descripcionPerfil) {
        this.descripcionPerfil = descripcionPerfil;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public List<UsuPer> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<UsuPer> usuarios) {
        this.usuarios = usuarios;
    }

    public List<OpcPer> getOpciones() {
        return opciones;
    }

    public void setOpciones(List<OpcPer> opciones) {
        this.opciones = opciones;
    }
}
