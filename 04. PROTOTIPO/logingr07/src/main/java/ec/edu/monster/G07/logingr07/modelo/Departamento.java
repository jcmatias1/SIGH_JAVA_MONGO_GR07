/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Personal
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import java.io.Serializable;

/**
 * Departamento o servicio hospitalario (tabla PEDEP_DEPAR).
 */
@Document(collection = "PEDEP_DEPAR")
public class Departamento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEDEP_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoDepartamento;

    @Field("PEDEP_DESCRI")
    private String descripcion;

    public Departamento() {
    }

    public String getCodigoDepartamento() {
        return codigoDepartamento;
    }

    public void setCodigoDepartamento(String codigoDepartamento) {
        this.codigoDepartamento = codigoDepartamento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
