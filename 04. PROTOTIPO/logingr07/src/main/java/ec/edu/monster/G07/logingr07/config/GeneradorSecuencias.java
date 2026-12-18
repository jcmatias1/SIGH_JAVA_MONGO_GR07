/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.config;

import org.bson.Document;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

/**
 * MongoDB no tiene columnas AUTO_INCREMENT. Para las colecciones con código numérico
 * (XEAUD_AUDIT, XESES_SESIO, XEREC_RECUP, PEACA_ACADE, PEFAM_FAMIL) se usa la colección
 * XESEQ_SECUE: un documento por colección con el último número entregado.
 * Ej.: { _id: "XEAUD_AUDIT", XESEQ_VALOR: 15 }
 */
@Component
public class GeneradorSecuencias extends AbstractMongoEventListener<Object> {

    public static final String COLECCION = "XESEQ_SECUE";

    private final MongoOperations mongo;

    public GeneradorSecuencias(@Lazy MongoOperations mongo) {
        this.mongo = mongo;
    }

    @Override
    public void onBeforeConvert(BeforeConvertEvent<Object> event) {
        if (event.getSource() instanceof Secuencial doc && doc.idSecuencial() == null) {
            doc.asignarIdSecuencial(siguiente(event.getCollectionName()));
        }
    }

    /** Incrementa de forma atómica el contador de la colección y devuelve el nuevo valor. */
    public long siguiente(String coleccion) {
        Document contador = mongo.findAndModify(
                Query.query(Criteria.where("_id").is(coleccion)),
                new Update().inc("XESEQ_VALOR", 1L),
                FindAndModifyOptions.options().returnNew(true).upsert(true),
                Document.class, COLECCION);
        Object valor = contador == null ? null : contador.get("XESEQ_VALOR");
        return valor instanceof Number n ? n.longValue() : 1L;
    }
}
