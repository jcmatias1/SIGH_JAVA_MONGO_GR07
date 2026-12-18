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
import ec.edu.monster.G07.logingr07.config.Secuencial;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entidad Sesion - tabla XESES_SESIO.
 * Sesión iniciada por un usuario.
 */
@Document(collection = "XESES_SESIO")
public class Sesion implements Serializable, Secuencial {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XESES_CODIGO: en MongoDB la clave primaria se guarda en _id
    private Long codigoSesion;

    @Field("XESES_FECINI")
    private LocalDateTime fechaInicio;

    @Field("XESES_FECFIN")
    private LocalDateTime fechaFin;

    @Field("XESES_DIRIP")
    private String direccionIp;

    @Field("XESES_ESTADO")
    private String estadoSesion;

    @DocumentReference
    @Field("XEUSU_CODIGO")
    @JsonIgnoreProperties({"perfiles", "hibernateLazyInitializer", "handler"})
    private Usuario usuario;

    public Sesion() {
    }

    public Long getCodigoSesion() {
        return codigoSesion;
    }

    public void setCodigoSesion(Long codigoSesion) {
        this.codigoSesion = codigoSesion;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public void setDireccionIp(String direccionIp) {
        this.direccionIp = direccionIp;
    }

    public String getEstadoSesion() {
        return estadoSesion;
    }

    public void setEstadoSesion(String estadoSesion) {
        this.estadoSesion = estadoSesion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // ---- Secuencial: MongoDB no tiene AUTO_INCREMENT, el id numérico lo asigna GeneradorSecuencias ----
    @Override
    public Number idSecuencial() {
        return codigoSesion;
    }

    @Override
    public void asignarIdSecuencial(Long valor) {
        this.codigoSesion = valor;
    }
}
