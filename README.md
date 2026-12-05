# 🐑 Patrón Prototype · Reino de Patrones

### Prototipo — Plantillas de misiones

> Proyecto de **Ingeniería de Software** que implementa en Java el patrón de
> diseño creacional **Prototype** mediante un caso de uso de **«Reino de
> Patrones»**, un videojuego de rol (RPG) original. Se crean misiones nuevas
> **copiando una misión prototipo ya configurada**, en lugar de reconstruir a
> mano su configuración. El trabajo se hizo con un **flujo agéntico** de 5
> agentes de IA y con validación humana del equipo.

☕ Java 17+ (probado con OpenJDK 26) · 🧪 8 pruebas, 0 fallidas · 📐 2 diagramas UML (SVG) · 🖼️ 1 infografía · 🤖 5 agentes · 🇪🇸 100 % en español

![Infografía del patrón Prototype](docs/infografia_patron.png)

---

## 📑 Contenido
1. [Problema y caso de uso](#-problema-y-caso-de-uso)
2. [Patrón aplicado](#-patrón-aplicado)
3. [Estrategia de copia: profunda](#-estrategia-de-copia-profunda)
4. [Estructura de carpetas](#-estructura-de-carpetas)
5. [Requisitos](#-requisitos)
6. [Instrucciones para ejecutar](#-instrucciones-para-ejecutar)
7. [Diagramas UML](#-diagramas-uml)
8. [Pruebas](#-pruebas)
9. [Flujo agéntico](#-flujo-agéntico)
10. [Documentación](#-documentación)
11. [Cumplimiento de la tarea](#-cumplimiento-de-la-tarea)
12. [Tecnologías y referencias](#️-tecnologías-y-referencias)

---

## 🎮 Problema y caso de uso

| | |
|---|---|
| **Problema** | El juego tiene muchas misiones parecidas («Rescatar al aldeano», «Rescate nocturno», «Rescate heroico»). Cada misión necesita nombre, lista de objetivos, recompensa y bonificación validada. Configurar cada una desde cero **repite trabajo costoso** y facilita errores. |
| **Caso de uso** | **Crear variantes de una misión clonando una misión base.** Se configura una sola vez la misión «Rescatar al aldeano» y se registra en `RegistroDeMisiones`. Cada variante se obtiene como **copia** del prototipo y solo se cambia lo necesario. El prototipo original nunca se modifica. |
| **Actor** | El diseñador de niveles del juego (representado por la clase cliente `DemostracionPrototipo`). |

---

## 💡 Patrón aplicado

> El patrón **Prototype** (patrón **creacional**, *Gang of Four*, 1994) crea
> objetos nuevos **copiando (clonando) un objeto modelo** ya configurado, en
> lugar de crearlos desde cero.

| Rol del patrón | Clase | Archivo |
|---|---|---|
| **Prototipo** (interfaz) | `Prototipo<T>` con el método `clonar()` | [Prototipo.java](codigo-fuente/src/rpg/patrones/prototipo/Prototipo.java) |
| **Prototipo concreto** | `Mision` (implementa `clonar()` con un constructor de copia) | [Mision.java](codigo-fuente/src/rpg/patrones/prototipo/Mision.java) |
| **Registro de prototipos** | `RegistroDeMisiones` (guarda prototipos y entrega siempre copias) | [RegistroDeMisiones.java](codigo-fuente/src/rpg/patrones/prototipo/RegistroDeMisiones.java) |
| **Cliente** | `DemostracionPrototipo` (pide copias y las personaliza) | [DemostracionPrototipo.java](codigo-fuente/src/rpg/patrones/prototipo/DemostracionPrototipo.java) |

```java
// Uso: pedir una copia al registro y personalizarla.
Mision nocturna = registro.obtenerCopia("rescate");
nocturna.cambiarNombre("Rescate nocturno");
nocturna.cambiarBonus(50);   // 100 oro + 50 % = 150 oro
```

**¿Por qué una interfaz propia y no `Cloneable`?** `Object.clone()` hace una copia
superficial, lanza una excepción comprobada y no tiene tipo genérico. Con
`Prototipo<T>` la copia es explícita, tipada y fácil de leer.

---

## 🧬 Estrategia de copia: profunda

**Decisión:** `Mision.clonar()` hace una **copia profunda**. El caso de uso
exige que cada variante sea **independiente** del prototipo: si el diseñador
agrega un objetivo a «Rescate heroico», la misión base no debe recibirlo.

`Mision` tiene un **objeto mutable anidado**: la lista `objetivos`. Con una
copia superficial, el original y la copia **compartirían la misma lista**, y
agregar un objetivo a la copia también lo agregaría al original. Por eso el
constructor de copia crea una lista nueva:

```java
private Mision(Mision original) {
    this.nombre = original.nombre;                          // String: inmutable, se puede compartir
    this.objetivos = new ArrayList<>(original.objetivos);   // lista mutable: SE DUPLICA
    this.recompensaBase = original.recompensaBase;          // int: se copia por valor
    this.porcentajeBonus = original.porcentajeBonus;        // int: se copia por valor
}

@Override
public Mision clonar() {
    return new Mision(this);
}
```

| Campo | Tipo | ¿Mutable? | Cómo se copia |
|---|---|:-:|---|
| `nombre` | `String` | No | Se comparte la referencia (es seguro porque un `String` no puede cambiar) |
| `objetivos` | `List<String>` | **Sí** | **Se crea una lista nueva** con los mismos elementos (los `String` de dentro son inmutables) |
| `recompensaBase` | `int` | — | Copia por valor |
| `porcentajeBonus` | `int` | — | Copia por valor |

**Protecciones adicionales:**
- `RegistroDeMisiones.registrar()` guarda **una copia** del objeto recibido, así
  quien lo registró no puede alterar el prototipo guardado.
- `RegistroDeMisiones.obtenerCopia()` **nunca entrega el original**, solo copias.
- `obtenerObjetivos()` devuelve una lista de solo lectura (`List.copyOf`), así
  nadie puede modificar la lista interna desde fuera.

La copia y la independencia se **demuestran en ejecución** (ver la salida más
abajo) y se comprueban en las pruebas automáticas.

---

## 📁 Estructura de carpetas

```text
📦 Prototype/
│
├── 📘 README.md                          ← este documento
├── 📏 CLAUDE.md                          ← reglas comunes para los agentes de IA
├── 🙈 .gitignore / .gitattributes
│
├── 🤖 .claude/                           ← implementación del flujo agéntico
│   ├── agents/                           ← los 5 agentes especializados
│   │   ├── analista-de-patrones.md
│   │   ├── desarrollador-java.md
│   │   ├── probador-java.md
│   │   ├── documentador-tecnico.md
│   │   └── revisor-de-calidad.md
│   └── commands/
│       └── construir-caso-de-uso.md      ← orquestador: /construir-caso-de-uso
│
├── ☕ codigo-fuente/                      ← CÓDIGO JAVA
│   └── src/rpg/
│       ├── Principal.java                ← punto de entrada (main)
│       ├── utilidades/
│       │   └── Consola.java              ← formato de la salida por consola
│       └── patrones/prototipo/           ← CLASES DEL PATRÓN
│           ├── Prototipo.java            ← «Prototipo» (interfaz genérica)
│           ├── Mision.java               ← «Prototipo concreto» con copia profunda
│           ├── RegistroDeMisiones.java   ← «Registro de prototipos»
│           └── DemostracionPrototipo.java ← «Cliente»: ejecuta el caso de uso
│
├── 🧪 pruebas/                           ← PRUEBAS AUTOMÁTICAS
│   └── src/rpg/pruebas/
│       ├── Verificador.java              ← mini marco de pruebas (sin dependencias)
│       ├── PruebasPrototipo.java         ← 8 pruebas del patrón
│       └── EjecutorDePruebas.java        ← ejecuta las pruebas
│
├── 📚 docs/                              ← DOCUMENTACIÓN Y ENTREGABLES
│   ├── flujo_agentico.md                 ← flujo de trabajo asistido (entregable 4)
│   ├── infografia_patron.png             ← infografía del patrón (entregable 6)
│   ├── uml/                              ← diagramas UML, solo SVG (entregable 5)
│   │   ├── diagrama-clases.svg
│   │   └── diagrama-secuencia.svg
│   ├── README.md                         ← índice de la documentación
│   ├── prototype.md                      ← el patrón explicado a fondo
│   ├── diagramas-uml.md                  ← notación de los diagramas
│   ├── guia-de-ejecucion.md              ← requisitos y solución de problemas
│   ├── pruebas.md                        ← estrategia y resultados
│   ├── fuentes/
│   │   └── infografia_patron.svg         ← fuente editable de la infografía
│   └── flujo_agentico/                   ← material de apoyo del flujo agéntico
│       ├── bitacora.md                   ← registro de ejecuciones y correcciones
│       ├── diagrama-flujo-agentico.svg / .png
│       ├── especificaciones/prototype.md ← especificación del caso de uso
│       └── plantillas/especificacion-caso-de-uso.md
│
└── ⚙️ scripts/                            ← AUTOMATIZACIÓN
    ├── compilar.ps1 / compilar.sh
    ├── ejecutar.ps1 / ejecutar.sh
    ├── probar.ps1   / probar.sh
    └── generar-imagenes.ps1              ← exporta la infografía SVG a PNG
```

> La carpeta `bin/` se crea al compilar y no se sube al repositorio.

---

## 🧰 Requisitos

- **JDK 17 o superior** (`java -version` y `javac -version` deben funcionar).
- No se necesita Maven, Gradle, ninguna librería externa ni conexión a internet.
- Opcional: PowerShell (Windows) o Bash (Linux, macOS o Git Bash) para los scripts.

---

## 🚀 Instrucciones para ejecutar

Desde la carpeta raíz del proyecto:

**Windows (PowerShell)**
```powershell
.\scripts\ejecutar.ps1     # compila y ejecuta el caso de uso
.\scripts\probar.ps1       # compila y ejecuta las pruebas
```

**Linux / macOS / Git Bash**
```bash
./scripts/ejecutar.sh
./scripts/probar.sh
```

**Manual (sin scripts)**
```bash
javac -encoding UTF-8 -d bin/app $(find codigo-fuente/src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp bin/app rpg.Principal
```

Si PowerShell bloquea los scripts: `powershell -ExecutionPolicy Bypass -File .\scripts\ejecutar.ps1`.
Más detalles en la [guía de ejecución](docs/guia-de-ejecucion.md).

### Salida del programa

La sección **«Verificación: copia e independencia»** demuestra en ejecución que
la copia conserva los valores del original, que es otro objeto y que
modificarla (incluida su lista de objetivos) no cambia el original.

```text
======================================================================
  PATRÓN PROTOTYPE  -  PLANTILLAS DE MISIONES
======================================================================

  Flujo del caso de uso
----------------------------------------------------------------------
   [1] Se configura y registra el prototipo: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
   [2] Copia + cambios: Rescate nocturno [Llegar a la cueva, Derrotar al jefe] +50% = 150 oro
   [3] Copia + cambios: Rescate heroico [Llegar a la cueva, Derrotar al jefe, Proteger al aldeano] +10% = 220 oro
   [4] Prototipo original intacto: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro

  Verificación: copia e independencia
----------------------------------------------------------------------
   * Original: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
   * Copia:    Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
   * ¿La copia es un objeto distinto del original? SÍ
   * ¿La copia conserva los valores configurados?   SÍ
   * Copia modificada:            Rescate de prueba [Llegar a la cueva, Derrotar al jefe, Escapar del dragón] +90% = 190 oro
   * Original tras modificarla:   Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
   * ¿El original quedó sin cambios? SÍ  (objetivos del original: 2, de la copia: 3)
   * Estrategia: COPIA PROFUNDA (la lista de objetivos se duplica en cada clon).

Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!
```

---

## 📐 Diagramas UML

Se entregan **únicamente en formato SVG** dentro de [`docs/uml/`](docs/uml/).

| Diagrama de clases (roles del patrón) | Diagrama de secuencia (caso de uso) |
|:-:|:-:|
| [<img src="docs/uml/diagrama-clases.svg" width="420">](docs/uml/diagrama-clases.svg) | [<img src="docs/uml/diagrama-secuencia.svg" width="420">](docs/uml/diagrama-secuencia.svg) |

Notación explicada en [docs/diagramas-uml.md](docs/diagramas-uml.md).

---

## 🧪 Pruebas

**8 pruebas superadas · 0 fallidas** · compilación con `javac -Xlint:all` sin avisos.

- ✅ `clonar()` devuelve un objeto distinto con los mismos datos.
- ✅ **Copia profunda**: agregar objetivos al clon no cambia el original.
- ✅ La recompensa final aplica la bonificación; un bonus fuera de 0-100 se rechaza.
- ✅ El registro entrega clones y protege el prototipo guardado.
- ✅ Modificar la misión después de registrarla no altera el registro.
- ✅ Una clave inexistente lanza `IllegalArgumentException`.

Detalle y resultado completo en [docs/pruebas.md](docs/pruebas.md).

---

## 🤖 Flujo agéntico

El caso de uso se construyó con un **flujo agéntico para Claude Code**: un
orquestador (`/construir-caso-de-uso`) coordina a **5 agentes especializados**
(analista, desarrollador, probador, documentador y revisor), y el **equipo
valida** cada resultado antes de entregarlo.

![Flujo agéntico](docs/flujo_agentico/diagrama-flujo-agentico.png)

Objetivo, entradas, pasos, agentes y herramientas, archivos generados y
validación humana: **[docs/flujo_agentico.md](docs/flujo_agentico.md)**.

---

## 📚 Documentación

| Documento | Contenido |
|---|---|
| [docs/flujo_agentico.md](docs/flujo_agentico.md) | Flujo de trabajo asistido por IA y validación humana |
| [docs/uml/](docs/uml/) | Diagrama de clases y diagrama de secuencia (SVG) |
| [docs/infografia_patron.png](docs/infografia_patron.png) | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| [docs/prototype.md](docs/prototype.md) | Definición, caso de uso, participantes, código, ventajas y desventajas |
| [docs/guia-de-ejecucion.md](docs/guia-de-ejecucion.md) | Requisitos, ejecución y solución de problemas |
| [docs/pruebas.md](docs/pruebas.md) | Estrategia de pruebas y resultados |
| [CLAUDE.md](CLAUDE.md) | Reglas comunes que respetan todos los agentes |

---

## ✅ Cumplimiento de la tarea

**Criterios de aceptación del patrón Prototype**

| Criterio | Dónde se cumple |
|---|---|
| Copia un prototipo conservando sus valores y permite modificar la copia sin cambiar el original | `Mision.clonar()` y `RegistroDeMisiones.obtenerCopia()`; pasos 2 a 4 de la demo |
| Evita compartir objetos mutables anidados y define si la copia es profunda o superficial | Copia **profunda**: la lista `objetivos` se duplica ([estrategia](#-estrategia-de-copia-profunda)) |
| Demuestra en ejecución la copia y la independencia; estrategia documentada en el README | Sección «Verificación: copia e independencia» de la [salida](#salida-del-programa) y este README |

**Entregables obligatorios**

| # | Entregable | Dónde |
|:-:|---|---|
| 1 | URL del repositorio Git | `https://github.com/ManuelPCMX/Prototype` |
| 2 | Código Java ejecutable, organizado en carpetas y en español | [`codigo-fuente/`](codigo-fuente/), [`pruebas/`](pruebas/), [`scripts/`](scripts/) |
| 3 | README con problema, caso de uso, patrón, estructura, requisitos y ejecución | Este archivo |
| 4 | `docs/flujo_agentico.md` | [docs/flujo_agentico.md](docs/flujo_agentico.md) |
| 5 | UML de clases y de secuencia, solo SVG, en `docs/uml/` | [docs/uml/](docs/uml/) |
| 6 | `docs/infografia_patron.png` | [docs/infografia_patron.png](docs/infografia_patron.png) |

---

## 🛠️ Tecnologías y referencias

**Tecnologías:** Java 17+ (OpenJDK 26) · PowerShell / Bash · SVG · Git · Claude Code (agentes y comandos).

**Referencias**
- Gamma, E., Helm, R., Johnson, R. y Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.
- Freeman, E. y Robson, E. (2020). *Head First Design Patterns* (2.ª ed.). O'Reilly.
- Nystrom, R. (2014). *Game Programming Patterns*. https://gameprogrammingpatterns.com
- Refactoring.Guru — *Prototype*: https://refactoring.guru/es/design-patterns/prototype

---

<p align="center">⚔️ Reino de Patrones · Patrón Prototype · Ingeniería de Software</p>
