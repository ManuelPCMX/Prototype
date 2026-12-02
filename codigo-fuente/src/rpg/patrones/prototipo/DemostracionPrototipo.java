package rpg.patrones.prototipo;

import rpg.utilidades.Consola;

import java.util.List;

/**
 * Demostración del caso de uso del patrón Prototype:
 * <b>"Crear variantes de una misión clonando una misión base"</b>.
 */
public final class DemostracionPrototipo {

    /** Clase de demostración: no se instancia. */
    private DemostracionPrototipo() {
    }

    /** Ejecuta paso a paso el caso de uso en la consola. */
    public static void ejecutar() {
        Consola.titulo("Patrón Prototype  -  Plantillas de misiones");

        Consola.subtitulo("Flujo del caso de uso");

        // Paso 1: se configura el prototipo base UNA sola vez.
        Mision rescate = new Mision(
                "Rescatar al aldeano", List.of("Llegar a la cueva", "Derrotar al jefe"), 100, 10);
        RegistroDeMisiones registro = new RegistroDeMisiones();
        registro.registrar("rescate", rescate);
        Consola.paso(1, "Se registra el prototipo: " + rescate);

        // Paso 2: variante nocturna (más bonificación).
        Mision nocturna = registro.obtenerCopia("rescate");
        nocturna.cambiarNombre("Rescate nocturno");
        nocturna.cambiarBonus(50);
        Consola.paso(2, "Clon + cambios: " + nocturna);

        // Paso 3: variante heroica (objetivo extra y mayor recompensa).
        Mision heroica = registro.obtenerCopia("rescate");
        heroica.cambiarNombre("Rescate heroico");
        heroica.agregarObjetivo("Proteger al aldeano");
        heroica.cambiarRecompensaBase(200);
        Consola.paso(3, "Clon + cambios: " + heroica);

        // Paso 4: el prototipo original sigue intacto (copia profunda).
        Consola.paso(4, "Prototipo original intacto: " + registro.obtenerCopia("rescate"));
        Consola.info("¿El clon es otro objeto? " + (nocturna != heroica ? "SÍ" : "NO"));
    }
}
