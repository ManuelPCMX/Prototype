package rpg.patrones.prototipo;

import java.util.ArrayList;
import java.util.List;

/**
 * PATRÓN PROTOTYPE — <b>Prototipo concreto</b>: misión del juego.
 *
 * <p><b>Problema:</b> el juego tiene muchas misiones parecidas ("Rescatar al
 * aldeano", "Rescate nocturno", "Rescate heroico"...). Crearlas desde cero
 * repite mucha configuración: nombre, objetivos, recompensa y bonificación.</p>
 *
 * <p><b>Solución:</b> se configura una vez una misión base (el prototipo) y
 * se <b>clona</b> para crear variantes, cambiando solo lo necesario.</p>
 *
 * <p>La copia es <b>profunda</b>: la lista de objetivos se duplica, por lo
 * que modificar el clon no afecta al original.</p>
 */
public class Mision implements Prototipo<Mision> {

    private String nombre;
    private final List<String> objetivos;
    private int recompensaBase;
    private int porcentajeBonus;

    /**
     * Crea una misión nueva desde cero.
     *
     * @param nombre          nombre de la misión
     * @param objetivos       objetivos que el jugador debe cumplir
     * @param recompensaBase  monedas de oro que se ganan sin bonificación
     * @param porcentajeBonus bonificación entre 0 y 100
     */
    public Mision(String nombre, List<String> objetivos, int recompensaBase, int porcentajeBonus) {
        this.nombre = nombre;
        this.objetivos = new ArrayList<>(objetivos);
        this.recompensaBase = recompensaBase;
        this.porcentajeBonus = validarBonus(porcentajeBonus);
    }

    /**
     * Constructor de copia (privado): es el que realmente hace la clonación
     * profunda a partir de otra misión.
     *
     * @param original misión que se va a copiar
     */
    private Mision(Mision original) {
        this.nombre = original.nombre;
        this.objetivos = new ArrayList<>(original.objetivos); // nueva lista = copia profunda
        this.recompensaBase = original.recompensaBase;
        this.porcentajeBonus = original.porcentajeBonus;
    }

    /**
     * Comprueba que la bonificación esté entre 0 y 100.
     *
     * @param porcentaje bonificación a validar
     * @return el mismo porcentaje, si es válido
     * @throws IllegalArgumentException si está fuera de rango
     */
    private static int validarBonus(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("La bonificación debe estar entre 0 y 100.");
        }
        return porcentaje;
    }

    /** {@inheritDoc} */
    @Override
    public Mision clonar() {
        return new Mision(this);
    }

    /** @param nuevoNombre nombre para la variante de la misión */
    public void cambiarNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    /** @param objetivo objetivo adicional para la misión */
    public void agregarObjetivo(String objetivo) {
        objetivos.add(objetivo);
    }

    /** @param nuevaRecompensa nueva recompensa base en monedas de oro */
    public void cambiarRecompensaBase(int nuevaRecompensa) {
        this.recompensaBase = nuevaRecompensa;
    }

    /**
     * @param porcentaje bonificación entre 0 y 100
     * @throws IllegalArgumentException si el porcentaje está fuera de rango
     */
    public void cambiarBonus(int porcentaje) {
        this.porcentajeBonus = validarBonus(porcentaje);
    }

    /** @return nombre de la misión */
    public String obtenerNombre() {
        return nombre;
    }

    /** @return copia de solo lectura de los objetivos */
    public List<String> obtenerObjetivos() {
        return List.copyOf(objetivos);
    }

    /** @return porcentaje de bonificación */
    public int obtenerPorcentajeBonus() {
        return porcentajeBonus;
    }

    /** @return recompensa final en monedas de oro (base + bonificación) */
    public int calcularRecompensaFinal() {
        return recompensaBase * (100 + porcentajeBonus) / 100;
    }

    /** @return descripción legible de la misión */
    @Override
    public String toString() {
        return nombre + " " + objetivos + " +" + porcentajeBonus + "% = " + calcularRecompensaFinal() + " oro";
    }
}
