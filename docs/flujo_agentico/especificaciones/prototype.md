# Especificación de caso de uso · Prototype

## 1. Datos generales
| Campo | Valor |
|---|---|
| Patrón | Prototype |
| Temática | Videojuego de rol (RPG) «Reino de Patrones» |
| Caso de uso | Crear variantes de una misión clonando una misión base |
| Paquete Java | `rpg.patrones.prototipo` |

## 2. Problema
Las misiones son muy parecidas entre sí. Configurar cada una desde cero
(nombre, objetivos, recompensa, bonificación) repite código y facilita errores.

## 3. Solución con el patrón
Se registra una misión base (prototipo). Para cada variante se obtiene un
**clon profundo** y solo se cambia lo necesario; el prototipo nunca se modifica.

## 4. Clases y roles
| Clase | Tipo | Rol en el patrón | Responsabilidad |
|---|---|---|---|
| `Prototipo<T>` | interfaz | **Prototipo** | Declarar `clonar()` |
| `Mision` | clase | **Prototipo concreto** | Datos de la misión y copia profunda |
| `RegistroDeMisiones` | clase | **Registro de prototipos** | Guardar modelos y entregar clones |

## 5. Flujo del caso de uso
1. Se crea y registra «Rescatar al aldeano» (100 oro + 10 %).
2. Se clona para «Rescate nocturno» (bonificación del 50 %).
3. Se clona para «Rescate heroico» (agrega un objetivo y sube la recompensa).
4. Se comprueba que el prototipo original no cambió.

## 6. Casos de prueba
| # | Descripción | Resultado esperado |
|---|---|---|
| 1 | `clonar()` | Objeto distinto con los mismos datos |
| 2 | Agregar objetivo al clon | El original no cambia (copia profunda) |
| 3 | Recompensa final | 110 oro con 10 % de bonificación |
| 4 | Bonificación 150 % | `IllegalArgumentException` |
| 5 | Modificar una copia del registro | El prototipo guardado no cambia |
| 6 | Modificar la misión después de registrarla | El registro no cambia |
| 7 | Clave inexistente | `IllegalArgumentException` |
| 8 | Claves registradas | Se informan correctamente |
