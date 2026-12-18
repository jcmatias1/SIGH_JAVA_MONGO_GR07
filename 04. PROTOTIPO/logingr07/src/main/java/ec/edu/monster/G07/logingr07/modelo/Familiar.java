/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import ec.edu.monster.G07.logingr07.config.Secuencial;
import java.io.Serializable;
import java.time.LocalDate;

/** Familiar de un empleado (tabla PEFAM_FAMIL). Un empleado puede registrar varios. */
@Document(collection = "PEFAM_FAMIL")
public class Familiar implements Serializable, Secuencial {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEFAM_CODIGO: en MongoDB la clave primaria se guarda en _id
    private Integer codigo;

    @Field("PEEMP_CODIGO")
    private String codigoEmpleado;

    @Field("PEPAR_CODIGO")
    private String codigoParentesco;

    @Field("PEFAM_APELLI")
    private String apellidos;

    @Field("PEFAM_NOMBRE")
    private String nombres;

    @Field("PEFAM_FECNAC")
    private LocalDate fechaNacimiento;

    public Integer getCodigo() { return codigo; }
    public void setCodigo(Integer codigo) { this.codigo = codigo; }
    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public String getCodigoParentesco() { return codigoParentesco; }
    public void setCodigoParentesco(String codigoParentesco) { this.codigoParentesco = codigoParentesco; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    // ---- Secuencial: MongoDB no tiene AUTO_INCREMENT, el id numérico lo asigna GeneradorSecuencias ----
    @Override
    public Number idSecuencial() {
        return codigo;
    }

    @Override
    public void asignarIdSecuencial(Long valor) {
        this.codigo = valor.intValue();
    }
}
