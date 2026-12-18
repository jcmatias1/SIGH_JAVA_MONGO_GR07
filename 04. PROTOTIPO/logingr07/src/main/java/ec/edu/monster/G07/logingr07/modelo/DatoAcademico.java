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

/** Título o estudio de un empleado (tabla PEACA_ACADE). Un empleado puede tener varios. */
@Document(collection = "PEACA_ACADE")
public class DatoAcademico implements Serializable, Secuencial {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEACA_CODIGO: en MongoDB la clave primaria se guarda en _id
    private Integer codigo;

    @Field("PEEMP_CODIGO")
    private String codigoEmpleado;

    @Field("PENIV_CODIGO")
    private String codigoNivel;

    @Field("PEACA_INSTIT")
    private String institucion;

    @Field("PEACA_TITULO")
    private String titulo;

    public Integer getCodigo() { return codigo; }
    public void setCodigo(Integer codigo) { this.codigo = codigo; }
    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public String getCodigoNivel() { return codigoNivel; }
    public void setCodigoNivel(String codigoNivel) { this.codigoNivel = codigoNivel; }
    public String getInstitucion() { return institucion; }
    public void setInstitucion(String institucion) { this.institucion = institucion; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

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
