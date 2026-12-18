/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java - Grupo GR07
 * Subsistema de Seguridad
 */
package ec.edu.monster.G07.logingr07.modelo;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidad Empleado - tabla PEEMP_EMPLE.
 * Personal del hospital que puede tener una cuenta de usuario.
 */
@Document(collection = "PEEMP_EMPLE")
public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    // Columna PEEMP_CODIGO: en MongoDB la clave primaria se guarda en _id
    private String codigoEmpleado;

    @Field("PEGEN_CODIGO")
    private String codigoGenero;

    @Field("PEESC_CODIGO")
    private String codigoEstadoCivil;

    @Field("PETSA_CODIGO")
    private String codigoTipoSangre;

    @Field("PEEMP_PESO")
    private BigDecimal peso;

    @Field("PEEMP_ESTATU")
    private BigDecimal estatura;

    @Field("PEDEP_CODIGO")
    private String codigoDepartamento;

    @Field("PECAR_CODIGO")
    private String codigoCargo;

    @Field("PEEMP_CEDULA")
    private String cedula;

    @Field("PEEMP_APELLI")
    private String apellidos;

    @Field("PEEMP_NOMBRE")
    private String nombres;

    @Field("PEEMP_FECNAC")
    private LocalDate fechaNacimiento;

    @Field("PEEMP_EMAIL")
    private String email;

    @Field("PEEMP_TELEFO")
    private String telefono;

    @Field("PEEMP_DIRECC")
    private String direccion;

    @Field("PEEMP_REGPRO")
    private String registroProfesional;

    @Field("PEEMP_ESTADO")
    private String estadoEmpleado;

    public Empleado() {
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getCodigoGenero() {
        return codigoGenero;
    }

    public void setCodigoGenero(String codigoGenero) {
        this.codigoGenero = codigoGenero;
    }

    public String getCodigoEstadoCivil() {
        return codigoEstadoCivil;
    }

    public void setCodigoEstadoCivil(String codigoEstadoCivil) {
        this.codigoEstadoCivil = codigoEstadoCivil;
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

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getRegistroProfesional() {
        return registroProfesional;
    }

    public void setRegistroProfesional(String registroProfesional) {
        this.registroProfesional = registroProfesional;
    }

    public String getEstadoEmpleado() {
        return estadoEmpleado;
    }

    public void setEstadoEmpleado(String estadoEmpleado) {
        this.estadoEmpleado = estadoEmpleado;
    }

    public String getCodigoTipoSangre() {
        return codigoTipoSangre;
    }

    public void setCodigoTipoSangre(String codigoTipoSangre) {
        this.codigoTipoSangre = codigoTipoSangre;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public BigDecimal getEstatura() {
        return estatura;
    }

    public void setEstatura(BigDecimal estatura) {
        this.estatura = estatura;
    }
}
