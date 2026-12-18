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
import org.springframework.data.mongodb.core.index.Indexed;
import ec.edu.monster.G07.logingr07.config.Secuencial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entidad TokenRecuperacion - tabla XEREC_RECUP.
 * Enlace temporal de un solo uso para restablecer la contraseña (RF-SEG-005).
 */
@Document(collection = "XEREC_RECUP")
public class TokenRecuperacion implements Serializable, Secuencial {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna XEREC_CODIGO: en MongoDB la clave primaria se guarda en _id
    private Long codigoToken;

    @Indexed(unique = true, name = "AK_XEREC_TOKEN")
    @Field("XEREC_TOKEN")
    private String token;

    @Field("XEREC_FECCRE")
    private LocalDateTime fechaCreacion;

    @Field("XEREC_FECEXP")
    private LocalDateTime fechaExpiracion;

    @Field("XEREC_USADO")
    private Boolean usado;

    @DocumentReference
    @Field("XEUSU_CODIGO")
    private Usuario usuario;

    public TokenRecuperacion() {
    }

    public Long getCodigoToken() {
        return codigoToken;
    }

    public void setCodigoToken(Long codigoToken) {
        this.codigoToken = codigoToken;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(LocalDateTime fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public Boolean getUsado() {
        return usado;
    }

    public void setUsado(Boolean usado) {
        this.usado = usado;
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
        return codigoToken;
    }

    @Override
    public void asignarIdSecuencial(Long valor) {
        this.codigoToken = valor;
    }
}
