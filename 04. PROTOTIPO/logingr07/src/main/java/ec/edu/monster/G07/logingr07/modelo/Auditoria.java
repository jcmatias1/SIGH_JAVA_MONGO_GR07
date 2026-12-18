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
 * Entidad Auditoria - tabla XEAUD_AUDIT.
 * Evento de auditoría registrado por el sistema.
 */
@Document(collection = "XEAUD_AUDIT")
public class Auditoria implements Serializable, Secuencial {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XEAUD_CODIGO: en MongoDB la clave primaria se guarda en _id
    private Long codigoEvento;

    @Field("XEAUD_FECHOR")
    private LocalDateTime fechaHora;

    @Field("XEAUD_MODULO")
    private String modulo;

    @Field("XEAUD_OPERAC")
    private String operacion;

    @Field("XEAUD_RESULT")
    private String resultado;

    @Field("XEAUD_DETALL")
    private String detalle;

    @Field("XEAUD_DIRIP")
    private String direccionIp;

    @DocumentReference
    @Field("XEUSU_CODIGO")
    @JsonIgnoreProperties({"perfiles", "hibernateLazyInitializer", "handler"})
    private Usuario usuario;

    public Auditoria() {
    }

    public Long getCodigoEvento() {
        return codigoEvento;
    }

    public void setCodigoEvento(Long codigoEvento) {
        this.codigoEvento = codigoEvento;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public void setDireccionIp(String direccionIp) {
        this.direccionIp = direccionIp;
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
        return codigoEvento;
    }

    @Override
    public void asignarIdSecuencial(Long valor) {
        this.codigoEvento = valor;
    }
}
