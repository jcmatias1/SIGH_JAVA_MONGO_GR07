/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 * Datos iniciales del sistema
 */
package ec.edu.monster.G07.logingr07.config;

import ec.edu.monster.G07.logingr07.modelo.Cargo;
import ec.edu.monster.G07.logingr07.modelo.CargoId;
import ec.edu.monster.G07.logingr07.modelo.Departamento;
import ec.edu.monster.G07.logingr07.modelo.Empleado;
import ec.edu.monster.G07.logingr07.modelo.Estado;
import ec.edu.monster.G07.logingr07.modelo.EstadoCivil;
import ec.edu.monster.G07.logingr07.modelo.Genero;
import ec.edu.monster.G07.logingr07.modelo.NivelEstudio;
import ec.edu.monster.G07.logingr07.modelo.OpcPer;
import ec.edu.monster.G07.logingr07.modelo.OpcPerId;
import ec.edu.monster.G07.logingr07.modelo.Opcion;
import ec.edu.monster.G07.logingr07.modelo.Parentesco;
import ec.edu.monster.G07.logingr07.modelo.Perfil;
import ec.edu.monster.G07.logingr07.modelo.Sistema;
import ec.edu.monster.G07.logingr07.modelo.TipoSangre;
import ec.edu.monster.G07.logingr07.modelo.UsuPer;
import ec.edu.monster.G07.logingr07.modelo.UsuPerId;
import ec.edu.monster.G07.logingr07.modelo.Usuario;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.data.mongodb.core.MongoTemplate;

/**
 * Carga los datos base del SIGH al arrancar. En MongoDB no existe CREATE TABLE: la base
 * bd_monster_gr07 y cada colección (PEDEP_DEPAR, XEUSU_USUAR, ...) se crean solas la primera
 * vez que se guarda un documento en ellas, así que basta con tener MongoDB encendido.
 *
 * Cada documento se inserta solo si su _id no existe (equivale al INSERT IGNORE de MySQL),
 * por eso se puede ejecutar en cada arranque sin duplicar ni sobrescribir datos.
 * Contraseña de los usuarios de prueba: Monster2026 (SHA-256).
 */
@Configuration
public class DatosInicialesConfig {

    private static final Logger LOG = LoggerFactory.getLogger(DatosInicialesConfig.class);

    private static final String HASH_MONSTER2026 = "eae5f19894f1c02d982e2df6434b2dcbf4844a6afa52b96bd2fac1dc6c6ede38";

    private MongoTemplate mongo;
    private int total;

    @Bean
    @Order(1)
    CommandLineRunner cargarDatosIniciales(MongoTemplate mongoTemplate) {
        return args -> {
            this.mongo = mongoTemplate;
            this.total = 0;
            LocalDateTime ahora = LocalDateTime.now();

            // ---------- Catálogos ----------
            estado("A", "ACTIVO");
            estado("I", "INACTIVO");
            estado("B", "BLOQUEADO");
            genero("M", "Masculino");
            genero("F", "Femenino");
            estadoCivil("S", "Soltero/a");
            estadoCivil("C", "Casado/a");
            estadoCivil("D", "Divorciado/a");
            estadoCivil("V", "Viudo/a");
            estadoCivil("U", "Unión de hecho");
            for (String tipo : new String[] {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}) {
                tipoSangre(tipo);
            }
            nivel("1", "Bachillerato");
            nivel("2", "Técnico / Tecnológico");
            nivel("3", "Tercer nivel");
            nivel("4", "Cuarto nivel");
            parentesco("P", "Padre");
            parentesco("M", "Madre");
            parentesco("C", "Cónyuge");
            parentesco("H", "Hijo/a");
            parentesco("E", "Hermano/a");
            parentesco("O", "Otro");

            // ---------- Departamentos y cargos (listbox del Taller 1) ----------
            departamento("ADM", "Administración");
            departamento("CEX", "Consulta externa");
            departamento("EME", "Emergencia");
            departamento("HOS", "Hospitalización");
            departamento("LAB", "Laboratorio");
            departamento("IMA", "Imagenología");
            departamento("FAR", "Farmacia");
            departamento("QUI", "Quirófano");
            departamento("FAC", "Facturación");
            cargo("ADM", "ADS", "Administrador de sistemas");
            cargo("CEX", "MED", "Médico");
            cargo("HOS", "ENF", "Enfermero/a");
            cargo("FAR", "FAR", "Farmacéutico/a");

            // ---------- Empleados ----------
            empleado("EMP0000001", "M", "C", "ADM", "ADS", "1712345678", "PEREZ LOPEZ", "JUAN CARLOS", "1988-04-12",
                    "jperez@monstersalud.ec", "0991234567", "Av. Amazonas N24-15, Quito", null);
            empleado("EMP0000002", "F", "S", "CEX", "MED", "1723456789", "TORRES VACA", "MARIA JOSE", "1990-09-03",
                    "mtorres@monstersalud.ec", "0987654321", "Calle Rio Coca E5-20, Quito", "MSP-17-04521");
            empleado("EMP0000003", "F", "C", "HOS", "ENF", "1734567890", "GUERRERO PAZ", "ANA LUCIA", "1993-01-25",
                    "aguerrero@monstersalud.ec", "0976543210", "Av. 6 de Diciembre, Quito", "MSP-17-08830");
            empleado("EMP0000004", "M", "S", "FAR", "FAR", "1745678901", "ANDRADE SALAZAR", "LUIS FERNANDO", "1985-11-30",
                    "landrade@monstersalud.ec", "0965432109", "Sangolqui, Pichincha", "MSP-17-01177");
            // Dos empleados sin cuenta para probar «Nuevo usuario»
            empleado("EMP0000005", "F", "S", "CEX", "MED", "1756789012", "MORALES CEVALLOS", "DIANA CAROLINA", "1991-06-14",
                    "dmorales@monstersalud.ec", "0954321098", "Cumbaya, Quito", "MSP-17-06612");
            empleado("EMP0000006", "M", "C", "HOS", "ENF", "1767890123", "CHAVEZ ORTIZ", "PABLO ANDRES", "1995-02-08",
                    "pchavez@monstersalud.ec", "0943210987", "Conocoto, Quito", "MSP-17-09105");

            // ---------- Seguridad: perfiles, usuarios, sistemas, opciones y permisos ----------
            perfil("ADM", "ADMINISTRADOR DEL SISTEMA", "Gestiona usuarios, perfiles, opciones y auditoría");
            perfil("MED", "MEDICO", "Atiende consultas, emite recetas y ordena exámenes");
            perfil("ENF", "ENFERMERO", "Registra signos vitales y apoya la atención");
            perfil("FAR", "FARMACEUTICO", "Dispensa recetas y controla inventario");

            usuario("admin", "EMP0000001", "Administrador del SIGH", ahora);
            usuario("mtorres", "EMP0000002", "Dra. María José Torres - Medicina General", ahora);
            usuario("aguerrero", "EMP0000003", "Lcda. Ana Guerrero - Enfermería", ahora);
            usuario("landrade", "EMP0000004", "Q.F. Luis Andrade - Farmacia", ahora);

            usuPer("admin", "ADM", ahora);
            usuPer("mtorres", "MED", ahora);
            usuPer("aguerrero", "ENF", ahora);
            usuPer("landrade", "FAR", ahora);

            sistema("SEG", "SEGURIDAD");
            sistema("PER", "PERSONAL");
            opcion("S001", "SEG", "Administrar usuarios", "/seguridad/usuarios");
            opcion("S002", "SEG", "Administrar perfiles", "/seguridad/perfiles");
            opcion("S003", "SEG", "Consultar auditoría", "/seguridad/auditoria");
            opcion("P001", "PER", "Administrar departamentos", "/personal/departamentos");
            opcion("P002", "PER", "Administrar cargos", "/personal/cargos");
            opcion("P003", "PER", "Mantenimiento de empleados", "/personal/empleados");
            for (String op : new String[] {"S001", "S002", "S003", "P001", "P002", "P003"}) {
                opcPer("ADM", op, ahora);
            }

            if (total > 0) {
                LOG.info("[SIGH] Datos iniciales cargados en MongoDB: {} documentos nuevos", total);
            } else {
                LOG.info("[SIGH] Datos iniciales ya presentes en MongoDB, no se agregó nada");
            }
        };
    }

    /** Inserta el documento solo si no existe otro con el mismo _id (INSERT IGNORE). */
    private void insertarSiNoExiste(Object id, Object documento) {
        if (mongo.findById(id, documento.getClass()) == null) {
            mongo.insert(documento);
            total++;
        }
    }

    private void estado(String codigo, String descripcion) {
        Estado e = new Estado();
        e.setCodigoEstado(codigo);
        e.setDescripcionEstado(descripcion);
        insertarSiNoExiste(codigo, e);
    }

    private void genero(String codigo, String descripcion) {
        Genero g = new Genero();
        g.setCodigoGenero(codigo);
        g.setDescripcion(descripcion);
        insertarSiNoExiste(codigo, g);
    }

    private void estadoCivil(String codigo, String descripcion) {
        EstadoCivil e = new EstadoCivil();
        e.setCodigoEstadoCivil(codigo);
        e.setDescripcion(descripcion);
        insertarSiNoExiste(codigo, e);
    }

    private void tipoSangre(String codigo) {
        TipoSangre t = new TipoSangre();
        t.setCodigoTipoSangre(codigo);
        t.setDescripcion(codigo);
        insertarSiNoExiste(codigo, t);
    }

    private void nivel(String codigo, String descripcion) {
        NivelEstudio n = new NivelEstudio();
        n.setCodigoNivel(codigo);
        n.setDescripcion(descripcion);
        insertarSiNoExiste(codigo, n);
    }

    private void parentesco(String codigo, String descripcion) {
        Parentesco p = new Parentesco();
        p.setCodigoParentesco(codigo);
        p.setDescripcion(descripcion);
        insertarSiNoExiste(codigo, p);
    }

    private void departamento(String codigo, String descripcion) {
        Departamento d = new Departamento();
        d.setCodigoDepartamento(codigo);
        d.setDescripcion(descripcion);
        insertarSiNoExiste(codigo, d);
    }

    private void cargo(String codigoDepartamento, String codigoCargo, String descripcion) {
        CargoId id = new CargoId(codigoDepartamento, codigoCargo);
        Cargo c = new Cargo();
        c.setId(id);
        c.setDepartamento(mongo.findById(codigoDepartamento, Departamento.class));
        c.setDescripcion(descripcion);
        insertarSiNoExiste(id, c);
    }

    private void empleado(String codigo, String genero, String estadoCivil, String departamento, String cargo,
            String cedula, String apellidos, String nombres, String fechaNacimiento, String email, String telefono,
            String direccion, String registroProfesional) {
        Empleado e = new Empleado();
        e.setCodigoEmpleado(codigo);
        e.setCodigoGenero(genero);
        e.setCodigoEstadoCivil(estadoCivil);
        e.setCodigoDepartamento(departamento);
        e.setCodigoCargo(cargo);
        e.setCedula(cedula);
        e.setApellidos(apellidos);
        e.setNombres(nombres);
        e.setFechaNacimiento(LocalDate.parse(fechaNacimiento));
        e.setEmail(email);
        e.setTelefono(telefono);
        e.setDireccion(direccion);
        e.setRegistroProfesional(registroProfesional);
        e.setEstadoEmpleado("A");
        insertarSiNoExiste(codigo, e);
    }

    private void perfil(String codigo, String descripcion, String observaciones) {
        Perfil p = new Perfil();
        p.setCodigoPerfil(codigo);
        p.setDescripcionPerfil(descripcion);
        p.setObservaciones(observaciones);
        insertarSiNoExiste(codigo, p);
    }

    private void usuario(String codigo, String codigoEmpleado, String pieFirma, LocalDateTime ahora) {
        Usuario u = new Usuario();
        u.setCodigoUsuario(codigo);
        u.setEmpleado(mongo.findById(codigoEmpleado, Empleado.class));
        u.setEstado(mongo.findById("A", Estado.class));
        u.setPassword(HASH_MONSTER2026);
        u.setIntentosFallidos((short) 0);
        u.setFechaCreacion(ahora);
        u.setPieFirma(pieFirma);
        insertarSiNoExiste(codigo, u);
    }

    private void usuPer(String codigoUsuario, String codigoPerfil, LocalDateTime ahora) {
        UsuPerId id = new UsuPerId(codigoUsuario, codigoPerfil);
        UsuPer up = new UsuPer();
        up.setId(id);
        up.setUsuario(mongo.findById(codigoUsuario, Usuario.class));
        up.setPerfil(mongo.findById(codigoPerfil, Perfil.class));
        up.setFechaAsignacion(ahora);
        insertarSiNoExiste(id, up);
    }

    private void sistema(String codigo, String descripcion) {
        Sistema s = new Sistema();
        s.setCodigoSistema(codigo);
        s.setDescripcionSistema(descripcion);
        insertarSiNoExiste(codigo, s);
    }

    private void opcion(String codigo, String sistema, String descripcion, String url) {
        Opcion o = new Opcion();
        o.setCodigoOpcion(codigo);
        o.setSistema(mongo.findById(sistema, Sistema.class));
        o.setDescripcionOpcion(descripcion);
        o.setUrlOpcion(url);
        insertarSiNoExiste(codigo, o);
    }

    private void opcPer(String codigoPerfil, String codigoOpcion, LocalDateTime ahora) {
        OpcPerId id = new OpcPerId(codigoPerfil, codigoOpcion);
        OpcPer op = new OpcPer();
        op.setId(id);
        op.setPerfil(mongo.findById(codigoPerfil, Perfil.class));
        op.setOpcion(mongo.findById(codigoOpcion, Opcion.class));
        op.setFechaAsignacion(ahora);
        insertarSiNoExiste(id, op);
    }
}
