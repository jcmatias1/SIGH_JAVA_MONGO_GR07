/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.Empleado;
import ec.edu.monster.G07.logingr07.modelo.Usuario;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

/**
 * 1. Busca en PEEMP_EMPLE los empleados con ese correo (sin distinguir mayúsculas).
 * 2. Devuelve la primera cuenta de XEUSU_USUAR que apunte a uno de ellos.
 */
public class UsuarioRepositoryImpl implements UsuarioRepositoryCustom {

    private final MongoTemplate mongo;

    public UsuarioRepositoryImpl(MongoTemplate mongo) {
        this.mongo = mongo;
    }

    @Override
    public Optional<Usuario> findFirstByEmpleadoEmailIgnoreCase(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        Pattern exacto = Pattern.compile("^" + Pattern.quote(email.trim()) + "$", Pattern.CASE_INSENSITIVE);
        List<String> empleados = mongo.find(Query.query(Criteria.where("email").regex(exacto)), Empleado.class)
                .stream().map(Empleado::getCodigoEmpleado).toList();
        if (empleados.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(mongo.findOne(Query.query(Criteria.where("PEEMP_CODIGO").in(empleados)), Usuario.class));
    }
}
