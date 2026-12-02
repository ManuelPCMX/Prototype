package rpg.patrones.prototipo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * PATRÓN PROTOTYPE — <b>Registro de prototipos</b>.
 *
 * <p>Guarda las misiones base con una clave. Cuando alguien necesita una
 * misión, el registro <b>no entrega el original</b>, sino un clon. Así los
 * prototipos guardados nunca se modifican por accidente.</p>
 */
public class RegistroDeMisiones {

    /** Prototipos registrados, indexados por clave. */
    private final Map<String, Mision> prototipos = new HashMap<>();

    /**
     * Registra (o reemplaza) un prototipo. Se guarda una copia para que el
     * objeto de quien lo registra tampoco pueda alterar el registro.
     *
     * @param clave  identificador de la misión (por ejemplo, "rescate")
     * @param mision misión base
     */
    public void registrar(String clave, Mision mision) {
        prototipos.put(clave, mision.clonar());
    }

    /**
     * Devuelve un clon nuevo del prototipo registrado.
     *
     * @param clave identificador de la misión
     * @return copia independiente del prototipo
     * @throws IllegalArgumentException si la clave no existe
     */
    public Mision obtenerCopia(String clave) {
        Mision prototipo = prototipos.get(clave);
        if (prototipo == null) {
            throw new IllegalArgumentException("No existe una misión registrada con la clave: " + clave);
        }
        return prototipo.clonar();
    }

    /** @return claves de los prototipos disponibles */
    public Set<String> obtenerClaves() {
        return Set.copyOf(prototipos.keySet());
    }
}
