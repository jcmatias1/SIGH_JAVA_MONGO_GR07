/*
 * SIGH - Hospital General Monster Salud
 * Talleres Login y CRUD MVC en Java con MongoDB - Grupo GR07
 */
package ec.edu.monster.G07.logingr07.config;

/**
 * Documento cuyo _id es un número consecutivo (equivale al AUTO_INCREMENT de MySQL).
 * GeneradorSecuencias le asigna el siguiente valor antes de guardarlo por primera vez.
 */
public interface Secuencial {

    /** Valor actual del _id (null si el documento todavía no se ha guardado). */
    Number idSecuencial();

    /** Recibe el siguiente número de la secuencia. */
    void asignarIdSecuencial(Long valor);
}
