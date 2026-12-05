# 🐑 Prototype — Plantillas de misiones

> **Definición:** el patrón Prototype crea objetos nuevos **copiando (clonando)
> un objeto modelo** ya configurado, en lugar de crearlos desde cero.

![Infografía Prototype](infografia/prototype.png)

## 1. Caso de uso en el RPG
| | |
|---|---|
| **Problema** | El juego tiene muchas misiones parecidas («Rescatar al aldeano», «Rescate nocturno», «Rescate heroico»). Configurar cada una desde cero repite trabajo y facilita errores. |
| **Solución** | Se registra una misión base en `RegistroDeMisiones`. Cada variante se obtiene como **clon profundo** y solo se cambia lo necesario. El prototipo guardado nunca se modifica. |

## 2. Estructura UML
### Diagrama de clases
![Diagrama de clases Prototype](../diagramas-uml/diagrama-clases.png)

### Diagrama de secuencia
![Diagrama de secuencia Prototype](../diagramas-uml/diagrama-secuencia.png)

## 3. Participantes
| Clase | Rol | Archivo |
|---|---|---|
| `Prototipo<T>` | **Prototipo** (interfaz) | [Prototipo.java](../codigo-fuente/src/rpg/patrones/prototipo/Prototipo.java) |
| `Mision` | **Prototipo concreto** | [Mision.java](../codigo-fuente/src/rpg/patrones/prototipo/Mision.java) |
| `RegistroDeMisiones` | **Registro de prototipos** | [RegistroDeMisiones.java](../codigo-fuente/src/rpg/patrones/prototipo/RegistroDeMisiones.java) |
| `DemostracionPrototipo` | Cliente | [DemostracionPrototipo.java](../codigo-fuente/src/rpg/patrones/prototipo/DemostracionPrototipo.java) |

## 4. Código clave
```java
public class Mision implements Prototipo<Mision> {

    // Constructor de copia: hace la copia PROFUNDA (nueva lista de objetivos).
    private Mision(Mision original) {
        this.nombre = original.nombre;
        this.objetivos = new ArrayList<>(original.objetivos);
        this.recompensaBase = original.recompensaBase;
        this.porcentajeBonus = original.porcentajeBonus;
    }

    @Override
    public Mision clonar() {
        return new Mision(this);
    }
}

// Uso: pedir una copia al registro y personalizarla.
Mision nocturna = registro.obtenerCopia("rescate");
nocturna.cambiarNombre("Rescate nocturno");
nocturna.cambiarBonus(50);   // 100 oro + 50 % = 150 oro
```
**¿Por qué una interfaz propia y no `Cloneable`?** `Object.clone()` hace una copia
superficial, lanza una excepción comprobada y no tiene tipo genérico. Con
`Prototipo<T>` la copia es explícita, tipada y fácil de leer.

## 5. Salida de la demostración
```text
[1] Se registra el prototipo: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
[2] Clon + cambios: Rescate nocturno [Llegar a la cueva, Derrotar al jefe] +50% = 150 oro
[3] Clon + cambios: Rescate heroico [Llegar a la cueva, Derrotar al jefe, Proteger al aldeano] +10% = 220 oro
[4] Prototipo original intacto: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
```

## 6. Pruebas ([PruebasPrototipo.java](../pruebas/src/rpg/pruebas/PruebasPrototipo.java))
- ✅ `clonar()` devuelve un objeto distinto con los mismos datos.
- ✅ **Copia profunda**: agregar objetivos al clon no cambia el original.
- ✅ La recompensa final aplica la bonificación; un bonus fuera de 0-100 se rechaza.
- ✅ El registro entrega clones y protege el prototipo guardado.
- ✅ Modificar la misión después de registrarla no altera el registro.
- ✅ Una clave inexistente lanza `IllegalArgumentException`.

## 7. Ventajas y desventajas
| 👍 Ventajas | 👎 Desventajas |
|---|---|
| Evita repetir configuraciones | La copia profunda puede ser compleja |
| Copias independientes del original | Las referencias circulares son difíciles de clonar |
| Crea objetos sin conocer su clase concreta | `clonar()` debe actualizarse si cambian los atributos |

## 8. Relación con otros patrones
- El registro de prototipos suele ser un **Singleton**.
- Es una alternativa a **Factory Method** cuando hay muchas variantes parecidas.
