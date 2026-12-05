package rpg.patrones.prototipo;

import rpg.utilidades.Consola;

import java.util.List;

/**
 * Demostración del caso de uso del patrón Prototype:
 * <b>"Crear variantes de una misión clonando una misión base"</b>.
 *
 * <p>Rol en el patrón: <b>Cliente</b>. Pide copias al registro, las
 * personaliza y comprueba en ejecución que la copia es independiente del
 * original (copia profunda).</p>
 */
public final class DemostracionPrototipo {

    /** Clase de demostración: no se instancia. */
    private DemostracionPrototipo() {
    }

    /** Ejecuta paso a paso el caso de uso en la consola. */
    public static void ejecutar() {
        Consola.titulo("Patrón Prototype  -  Plantillas de misiones");

        Consola.subtitulo("Flujo del caso de uso");

        // Paso 1: se configura el prototipo base UNA sola vez (configuración costosa).
        Mision rescate = new Mision(
                "Rescatar al aldeano", List.of("Llegar a la cueva", "Derrotar al jefe"), 100, 10);
        RegistroDeMisiones registro = new RegistroDeMisiones();
        registro.registrar("rescate", rescate);
        Consola.paso(1, "Se configura y registra el prototipo: " + rescate);

        // Paso 2: variante nocturna (más bonificación).
        Mision nocturna = registro.obtenerCopia("rescate");
        nocturna.cambiarNombre("Rescate nocturno");
        nocturna.cambiarBonus(50);
        Consola.paso(2, "Copia + cambios: " + nocturna);

        // Paso 3: variante heroica (objetivo extra y mayor recompensa).
        Mision heroica = registro.obtenerCopia("rescate");
        heroica.cambiarNombre("Rescate heroico");
        heroica.agregarObjetivo("Proteger al aldeano");
        heroica.cambiarRecompensaBase(200);
        Consola.paso(3, "Copia + cambios: " + heroica);

        // Paso 4: el prototipo original sigue intacto (copia profunda).
        Consola.paso(4, "Prototipo original intacto: " + registro.obtenerCopia("rescate"));

        Consola.subtitulo("Verificación: copia e independencia");

        // a) La copia conserva los valores configurados del original.
        Mision copia = rescate.clonar();
        boolean mismosValores = copia.obtenerNombre().equals(rescate.obtenerNombre())
                && copia.obtenerObjetivos().equals(rescate.obtenerObjetivos())
                && copia.calcularRecompensaFinal() == rescate.calcularRecompensaFinal();
        Consola.info("Original: " + rescate);
        Consola.info("Copia:    " + copia);
        Consola.info("¿La copia es un objeto distinto del original? " + siNo(copia != rescate));
        Consola.info("¿La copia conserva los valores configurados?   " + siNo(mismosValores));

        // b) Se modifica la copia, incluida su lista anidada de objetivos.
        copia.cambiarNombre("Rescate de prueba");
        copia.agregarObjetivo("Escapar del dragón");
        copia.cambiarBonus(90);
        Consola.info("Copia modificada:            " + copia);
        Consola.info("Original tras modificarla:   " + rescate);

        // c) El original no cambió: la lista de objetivos NO se comparte.
        boolean originalIntacto = rescate.obtenerNombre().equals("Rescatar al aldeano")
                && rescate.obtenerObjetivos().size() == 2
                && rescate.obtenerPorcentajeBonus() == 10;
        Consola.info("¿El original quedó sin cambios? " + siNo(originalIntacto)
                + "  (objetivos del original: " + rescate.obtenerObjetivos().size()
                + ", de la copia: " + copia.obtenerObjetivos().size() + ")");
        Consola.info("Estrategia: COPIA PROFUNDA (la lista de objetivos se duplica en cada clon).");
    }

    /**
     * Convierte un valor lógico en texto para la consola.
     *
     * @param valor condición comprobada
     * @return "SÍ" o "NO"
     */
    private static String siNo(boolean valor) {
        return valor ? "SÍ" : "NO";
    }
}
