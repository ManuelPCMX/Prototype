package rpg.pruebas;

import rpg.patrones.prototipo.Mision;
import rpg.patrones.prototipo.RegistroDeMisiones;

import java.util.List;
import java.util.Set;

import static rpg.pruebas.Verificador.esVerdadero;
import static rpg.pruebas.Verificador.lanzaExcepcion;
import static rpg.pruebas.Verificador.sonIguales;

/**
 * Pruebas del patrón <b>Prototype</b> ({@link Mision}).
 */
public final class PruebasPrototipo {

    private PruebasPrototipo() {
    }

    /** Crea la misión base que usan varias pruebas. */
    private static Mision misionBase() {
        return new Mision("Rescatar al aldeano", List.of("Llegar a la cueva", "Derrotar al jefe"), 100, 10);
    }

    /**
     * Ejecuta todas las pruebas del patrón.
     *
     * @param v verificador que acumula los resultados
     */
    public static void ejecutar(Verificador v) {
        v.grupo("Prototype - Mision");

        v.prueba("clonar() devuelve un objeto distinto con los mismos datos", () -> {
            Mision original = misionBase();
            Mision clon = original.clonar();
            esVerdadero(original != clon, "el clon debería ser otro objeto");
            sonIguales(original.obtenerNombre(), clon.obtenerNombre());
            sonIguales(original.obtenerObjetivos(), clon.obtenerObjetivos());
            sonIguales(original.calcularRecompensaFinal(), clon.calcularRecompensaFinal());
        });

        v.prueba("la copia es profunda: agregar objetivos al clon no cambia el original", () -> {
            Mision original = misionBase();
            Mision clon = original.clonar();
            clon.agregarObjetivo("Proteger al aldeano");
            sonIguales(2, original.obtenerObjetivos().size());
            sonIguales(3, clon.obtenerObjetivos().size());
        });

        v.prueba("la recompensa final aplica la bonificación (100 + 10% = 110 oro)", () ->
                sonIguales(110, misionBase().calcularRecompensaFinal()));

        v.prueba("una bonificación fuera de 0-100 es rechazada", () ->
                lanzaExcepcion(IllegalArgumentException.class, () -> misionBase().cambiarBonus(150)));

        v.prueba("el registro entrega clones y protege el prototipo", () -> {
            RegistroDeMisiones registro = new RegistroDeMisiones();
            registro.registrar("rescate", misionBase());
            Mision copia1 = registro.obtenerCopia("rescate");
            copia1.cambiarNombre("Modificada");
            copia1.cambiarBonus(50);
            Mision copia2 = registro.obtenerCopia("rescate");
            sonIguales("Rescatar al aldeano", copia2.obtenerNombre());
            sonIguales(10, copia2.obtenerPorcentajeBonus());
            esVerdadero(copia1 != copia2, "cada llamada debería dar un objeto nuevo");
        });

        v.prueba("modificar la misión después de registrarla no altera el registro", () -> {
            RegistroDeMisiones registro = new RegistroDeMisiones();
            Mision mision = misionBase();
            registro.registrar("rescate", mision);
            mision.cambiarNombre("Cambiada fuera");
            sonIguales("Rescatar al aldeano", registro.obtenerCopia("rescate").obtenerNombre());
        });

        v.prueba("pedir una clave inexistente lanza IllegalArgumentException", () ->
                lanzaExcepcion(IllegalArgumentException.class, () -> new RegistroDeMisiones().obtenerCopia("no-existe")));

        v.prueba("el registro informa las claves disponibles", () -> {
            RegistroDeMisiones registro = new RegistroDeMisiones();
            registro.registrar("rescate", misionBase());
            registro.registrar("escolta", misionBase());
            sonIguales(Set.of("rescate", "escolta"), registro.obtenerClaves());
        });
    }
}
