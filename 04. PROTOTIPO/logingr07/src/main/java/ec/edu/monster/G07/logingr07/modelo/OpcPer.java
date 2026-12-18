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
 * Entidad OpcPer - tabla XEOXP_OPCPE.
 * Asignación de opciones (permisos) a perfiles (relación N:M).
 */
@Document(collection = "XEOXP_OPCPE")
public class OpcPer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private OpcPerId id;

    @DocumentReference
    @Field("XEPER_CODIGO")
    @JsonIgnore
    private Perfil perfil;

    @DocumentReference
    @Field("XEOPC_CODIGO")
    private Opcion opcion;

    @Field("XEOXP_FECASI")
    private LocalDateTime fechaAsignacion;

    @Field("XEOXP_FECRET")
    private LocalDateTime fechaRetiro;

    public OpcPer() {
    }

    public OpcPerId getId() {
        return id;
    }

    public void setId(OpcPerId id) {
        this.id = id;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Opcion getOpcion() {
        return opcion;
    }

    public void setOpcion(Opcion opcion) {
        this.opcion = opcion;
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
