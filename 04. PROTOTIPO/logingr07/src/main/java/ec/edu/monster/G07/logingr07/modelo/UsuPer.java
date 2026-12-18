/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Seguridad
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entidad UsuPer - tabla XEUXP_USUPE.
 * Asignación de perfiles a usuarios (relación N:M).
 */
@Document(collection = "XEUXP_USUPE")
public class UsuPer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private UsuPerId id;

    @DocumentReference
    @Field("XEUSU_CODIGO")
    @JsonIgnore
    private Usuario usuario;

    @DocumentReference
    @Field("XEPER_CODIGO")
    private Perfil perfil;

    @Field("XEUXP_FECASI")
    private LocalDateTime fechaAsignacion;

    @Field("XEUXP_FECRET")
    private LocalDateTime fechaRetiro;

    public UsuPer() {
    }

    public UsuPerId getId() {
        return id;
    }

    public void setId(UsuPerId id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public LocalDateTime getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDateTime fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public LocalDateTime getFechaRetiro() {
        return fechaRetiro;
    }

    public void setFechaRetiro(LocalDateTime fechaRetiro) {
        this.fechaRetiro = fechaRetiro;
    }
}
