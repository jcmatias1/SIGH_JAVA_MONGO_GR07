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
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Usuario - tabla XEUSU_USUAR.
 * Cuenta de acceso de un empleado al SIGH.
 */
@Document(collection = "XEUSU_USUAR")
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XEUSU_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoUsuario;

    @Field("XEUSU_PASSWO")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Field("XEUSU_INTFAL")
    private Short intentosFallidos;

    @Field("XEUSU_FECCRE")
    private LocalDateTime fechaCreacion;

    @Field("XEUSU_FECMOD")
    private LocalDateTime fechaModificacion;

    @Field("XEUSU_ULTACC")
    private LocalDateTime ultimoAcceso;

    @Field("XEUSU_PIEFIR")
    private String pieFirma;

    @DocumentReference
    @Field("PEEMP_CODIGO")
    private Empleado empleado;

    @DocumentReference
    @Field("XEEST_CODIGO")
    private Estado estado;

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private List<UsuPer> perfiles = new ArrayList<>();

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonIgnore
    private List<Sesion> sesiones = new ArrayList<>();

    @Transient   // relación inversa: en MongoDB se consulta con su repositorio
    @JsonIgnore
    private List<Auditoria> auditorias = new ArrayList<>();

    public Usuario() {
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Short getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(Short intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public LocalDateTime getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(LocalDateTime ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    public String getPieFirma() {
        return pieFirma;
    }

    public void setPieFirma(String pieFirma) {
        this.pieFirma = pieFirma;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public List<UsuPer> getPerfiles() {
        return perfiles;
    }

    public void setPerfiles(List<UsuPer> perfiles) {
        this.perfiles = perfiles;
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

    public void setSesiones(List<Sesion> sesiones) {
        this.sesiones = sesiones;
    }

    public List<Auditoria> getAuditorias() {
        return auditorias;
    }

    public void setAuditorias(List<Auditoria> auditorias) {
        this.auditorias = auditorias;
    }
}
