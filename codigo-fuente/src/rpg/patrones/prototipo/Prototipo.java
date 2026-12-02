package rpg.patrones.prototipo;

/**
 * PATRÓN PROTOTYPE — <b>Prototipo</b> (interfaz).
 *
 * <p>Todo objeto que la implemente sabe crear una copia de sí mismo. Se usa
 * una interfaz propia en lugar de {@link Cloneable} porque es más clara,
 * tipada y no depende del mecanismo {@code Object.clone()}.</p>
 *
 * @param <T> tipo del objeto que se clona
 */
public interface Prototipo<T> {

    /**
     * Crea una copia <b>profunda</b> e independiente del objeto.
     *
     * @return el nuevo objeto clonado
     */
    T clonar();
}
