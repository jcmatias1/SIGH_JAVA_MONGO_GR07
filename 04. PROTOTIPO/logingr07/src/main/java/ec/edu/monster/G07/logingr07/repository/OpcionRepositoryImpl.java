/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.repository;

import ec.edu.monster.G07.logingr07.modelo.OpcPer;
import ec.edu.monster.G07.logingr07.modelo.Opcion;
import ec.edu.monster.G07.logingr07.modelo.UsuPer;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

/**
 * Reemplaza el JPQL «UsuPer join Perfil join OpcPer join Opcion join Sistema» por tres
 * consultas a MongoDB:
 *   1. XEUXP_USUPE : perfiles vigentes del usuario   { _id.XEUSU_CODIGO, XEUXP_FECRET: null }
 *   2. XEOXP_OPCPE : opciones vigentes de esos perfiles { _id.XEPER_CODIGO: { $in }, XEOXP_FECRET: null }
 *   3. XEOPC_OPCIO : las opciones                    { _id: { $in } }
 */
public class OpcionRepositoryImpl implements OpcionRepositoryCustom {

    private final MongoTemplate mongo;

    public OpcionRepositoryImpl(MongoTemplate mongo) {
        this.mongo = mongo;
    }

    @Override
    public List<Opcion> findOpcionesPermitidas(String codigoUsuario) {
        Set<String> perfiles = mongo.find(Query.query(Criteria.where("id.codigoUsuario").is(codigoUsuario)
                        .and("fechaRetiro").isNull()), UsuPer.class).stream()
                .map(up -> up.getId().getCodigoPerfil())
                .collect(Collectors.toSet());
        if (perfiles.isEmpty()) {
            return List.of();
        }
        Set<String> opciones = mongo.find(Query.query(Criteria.where("id.codigoPerfil").in(perfiles)
                        .and("fechaRetiro").isNull()), OpcPer.class).stream()
                .map(op -> op.getId().getCodigoOpcion())
                .collect(Collectors.toSet());
        if (opciones.isEmpty()) {
            return List.of();
        }
        return mongo.find(Query.query(Criteria.where("codigoOpcion").in(opciones)), Opcion.class).stream()
                .sorted(Comparator.comparing((Opcion o) -> o.getSistema() == null ? "" : o.getSistema().getCodigoSistema())
                        .thenComparing(Opcion::getCodigoOpcion))
                .toList();
    }
}
