/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 * Subsistema de Seguridad
 */
package ec.edu.monster.G07.logingr07.config;

import ec.edu.monster.G07.logingr07.modelo.TokenRecuperacion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.data.mongodb.core.MongoTemplate;

/**
 * En la versión MySQL esta clase creaba la tabla XEREC_RECUP con CREATE TABLE.
 * En MongoDB la colección se crea sola; aquí solo se verifica el índice único del token
 * (equivale a UNIQUE KEY AK_XEREC_TOKEN). Los empleados sin cuenta para probar
 * «Nuevo usuario» ahora se cargan en DatosInicialesConfig.
 */
@Configuration
public class EsquemaRecuperacionConfig {

    private static final Logger LOG = LoggerFactory.getLogger(EsquemaRecuperacionConfig.class);

    @Bean
    @Order(2)
    CommandLineRunner prepararEsquemaLogin(MongoTemplate mongo) {
        return args -> {
            // El índice único lo crea Spring Data a partir de @Indexed (spring.data.mongodb.auto-index-creation=true)
            boolean existe = mongo.indexOps(TokenRecuperacion.class).getIndexInfo().stream()
                    .anyMatch(i -> "AK_XEREC_TOKEN".equals(i.getName()));
            LOG.info("[SIGH] Colección XEREC_RECUP lista (índice único AK_XEREC_TOKEN: {})", existe ? "sí" : "pendiente");
        };
    }
}
