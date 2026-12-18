/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Field;
import java.io.Serializable;
import java.util.Objects;

/**
 * Clave compuesta de PECAR_CARGO: departamento + código del cargo.
 */
public class CargoId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Field("PEDEP_CODIGO")
    private String codigoDepartamento;

    @Field("PECAR_CODIGO")
    private String codigoCargo;

    public CargoId() {
    }

    public CargoId(String codigoDepartamento, String codigoCargo) {
        this.codigoDepartamento = codigoDepartamento;
        this.codigoCargo = codigoCargo;
    }

    public String getCodigoDepartamento() {
        return codigoDepartamento;
    }

    public void setCodigoDepartamento(String codigoDepartamento) {
        this.codigoDepartamento = codigoDepartamento;
    }

    public String getCodigoCargo() {
        return codigoCargo;
    }

    public void setCodigoCargo(String codigoCargo) {
        this.codigoCargo = codigoCargo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoDepartamento, codigoCargo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CargoId)) {
            return false;
        }
        CargoId other = (CargoId) obj;
        return Objects.equals(codigoDepartamento, other.codigoDepartamento)
                && Objects.equals(codigoCargo, other.codigoCargo);
    }
}
