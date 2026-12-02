# 🐑 Patrón Prototype · Reino de Patrones

### Prototipo — Plantillas de misiones

> Proyecto de **Ingeniería de Software** que implementa en Java el patrón de
> diseño creacional **Prototype** mediante un caso de uso de **«Reino de
> Patrones»**, un videojuego de rol (RPG) original. El caso de uso se construye
> con un **flujo agéntico** de 5 agentes de IA que analizan, programan, prueban,
> documentan y revisan el patrón. Incluye código comentado en español, pruebas
> automáticas, diagramas UML, documentación e infografía.

☕ Java 17+ (probado con OpenJDK 26) · 🧪 8 pruebas, 0 fallidas · 📐 2 diagramas UML · 🖼️ 1 infografía · 🤖 5 agentes · 🇪🇸 100 % en español

![Infografía del patrón Prototype](documentacion/infografia/prototype.png)

---

## 📑 Contenido
1. [¿Qué es el patrón Prototype?](#-qué-es-el-patrón-prototype)
2. [Caso de uso](#-caso-de-uso)
3. [Estructura de carpetas](#-estructura-de-carpetas)
4. [Inicio rápido](#-inicio-rápido)
5. [Diagramas UML](#-diagramas-uml)
6. [Código clave](#-código-clave)
7. [Pruebas](#-pruebas)
8. [Flujo agéntico](#-flujo-agéntico)
9. [Documentación](#-documentación)
10. [Convenciones del código](#-convenciones-del-código)
11. [Cumplimiento de la tarea](#-cumplimiento-de-la-tarea)
12. [Tecnologías y referencias](#️-tecnologías-y-referencias)

---

## 💡 ¿Qué es el patrón Prototype?

> El patrón **Prototype** crea objetos nuevos **copiando (clonando) un objeto modelo** ya configurado, en lugar de crearlos desde cero.

| | |
|---|---|
| **Tipo** | Patrón **creacional** (se ocupa de *cómo se crean los objetos*) |
| **Origen** | *Design Patterns*, Gamma, Helm, Johnson y Vlissides — «Gang of Four» (1994) |
| **Idea clave** | Cada objeto sabe clonarse a sí mismo (`clonar()`), y un registro guarda los modelos y entrega siempre copias. |

La definición conceptual completa, con analogía, ventajas y desventajas, está en
la [infografía](documentacion/infografia/prototype.png) y en
[documentacion/prototype.md](documentacion/prototype.md).

---

## 🎮 Caso de uso
**Plantillas de misiones**

| | |
|---|---|
| **Problema** | El juego tiene muchas misiones parecidas («Rescatar al aldeano», «Rescate nocturno», «Rescate heroico»). Configurar cada una desde cero repite trabajo y facilita errores. |
| **Solución** | Se registra una misión base en `RegistroDeMisiones`. Cada variante se obtiene como **clon profundo** y solo se cambia lo necesario. El prototipo guardado nunca se modifica. |

---

## 📁 Estructura de carpetas

Cada entregable tiene **su propia carpeta**:

```text
📦 Prototype/
│
├── 📘 README.md                          ← este documento
├── 📏 CLAUDE.md                          ← reglas comunes para los agentes de IA
├── 🙈 .gitignore / .gitattributes
│
├── 🤖 .claude/                           ← IMPLEMENTACIÓN DEL FLUJO AGÉNTICO
│   ├── agents/                           ← los 5 agentes especializados
│   │   ├── analista-de-patrones.md
│   │   ├── desarrollador-java.md
│   │   ├── probador-java.md
│   │   ├── documentador-tecnico.md
│   │   └── revisor-de-calidad.md
│   └── commands/
│       └── construir-caso-de-uso.md      ← orquestador: /construir-caso-de-uso
│
├── 🧭 flujo-agentico/                    ← DOCUMENTACIÓN DEL FLUJO AGÉNTICO
│   ├── README.md                         ← qué es, cómo funciona y cómo usarlo
│   ├── diagrama-flujo-agentico.svg / .png
│   ├── bitacora.md                       ← registro de ejecuciones y correcciones
│   ├── plantillas/
│   │   └── especificacion-caso-de-uso.md
│   └── especificaciones/
│       └── prototype.md                   ← especificación del caso de uso (agente analista)
│
├── ☕ codigo-fuente/                      ← CÓDIGO JAVA
│   └── src/rpg/
│       ├── Principal.java                ← punto de entrada (main)
│       ├── utilidades/
│       │   └── Consola.java              ← formato de la salida por consola
│       └── patrones/prototipo/             ← CLASES DEL PATRÓN
│           ├── Prototipo.java                   ← «Prototipo» (interfaz genérica)
│           ├── Mision.java                      ← «Prototipo concreto» con copia profunda
│           ├── RegistroDeMisiones.java          ← «Registro de prototipos»
│           └── DemostracionPrototipo.java       ← cliente: ejecuta el caso de uso
│
├── 🧪 pruebas/                           ← PRUEBAS AUTOMÁTICAS
│   └── src/rpg/pruebas/
│       ├── Verificador.java              ← mini marco de pruebas (sin dependencias)
│       ├── PruebasPrototipo.java          ← 8 pruebas del patrón
│       └── EjecutorDePruebas.java        ← ejecuta las pruebas
│
├── 📐 diagramas-uml/                     ← DIAGRAMAS UML (SVG + PNG)
│   ├── README.md                         ← notación y galería
│   ├── diagrama-clases.svg / .png
│   └── diagrama-secuencia.svg / .png
│
├── 📚 documentacion/                     ← DOCUMENTACIÓN
│   ├── README.md                         ← índice
│   ├── prototype.md                       ← el patrón explicado a fondo
│   ├── guia-de-ejecucion.md              ← requisitos y solución de problemas
│   ├── pruebas.md                        ← estrategia y resultados
│   └── infografia/
│       └── prototype.svg / .png           ← INFOGRAFÍA CONCEPTUAL
│
└── ⚙️ scripts/                            ← AUTOMATIZACIÓN
    ├── compilar.ps1 / compilar.sh
    ├── ejecutar.ps1 / ejecutar.sh
    ├── probar.ps1   / probar.sh
    └── generar-imagenes.ps1              ← convierte los SVG en PNG
```

> La carpeta `bin/` se crea al compilar y no se sube al repositorio.

---

## 🚀 Inicio rápido

**Requisito:** JDK 17 o superior (`java -version`). No se necesita Maven ni internet.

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

Si PowerShell bloquea los scripts: `powershell -ExecutionPolicy Bypass -File .\scripts\probar.ps1`.
Más detalles en la [guía de ejecución](documentacion/guia-de-ejecucion.md).

<details>
<summary><b>Salida del programa (clic para ver)</b></summary>

```text
======================================================================
  PATRÓN PROTOTYPE  -  PLANTILLAS DE MISIONES
======================================================================

  Flujo del caso de uso
----------------------------------------------------------------------
   [1] Se registra el prototipo: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
   [2] Clon + cambios: Rescate nocturno [Llegar a la cueva, Derrotar al jefe] +50% = 150 oro
   [3] Clon + cambios: Rescate heroico [Llegar a la cueva, Derrotar al jefe, Proteger al aldeano] +10% = 220 oro
   [4] Prototipo original intacto: Rescatar al aldeano [Llegar a la cueva, Derrotar al jefe] +10% = 110 oro
   * ¿El clon es otro objeto? SÍ

Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!
```
</details>

---

## 📐 Diagramas UML

| Diagrama de clases | Diagrama de secuencia |
|:-:|:-:|
| Estructura, roles y relaciones | Flujo del caso de uso paso a paso |
| [<img src="diagramas-uml/diagrama-clases.png" width="420">](diagramas-uml/diagrama-clases.png) | [<img src="diagramas-uml/diagrama-secuencia.png" width="420">](diagramas-uml/diagrama-secuencia.png) |

Notación explicada en [diagramas-uml/README.md](diagramas-uml/README.md).

---

## 🧩 Código clave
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

---

## 🧪 Pruebas

**8 pruebas superadas · 0 fallidas** · compilación con `javac -Xlint:all` sin avisos.

- ✅ `clonar()` devuelve un objeto distinto con los mismos datos.
- ✅ **Copia profunda**: agregar objetivos al clon no cambia el original.
- ✅ La recompensa final aplica la bonificación; un bonus fuera de 0-100 se rechaza.
- ✅ El registro entrega clones y protege el prototipo guardado.
- ✅ Modificar la misión después de registrarla no altera el registro.
- ✅ Una clave inexistente lanza `IllegalArgumentException`.

Detalle y resultado completo en [documentacion/pruebas.md](documentacion/pruebas.md).

---

## 🤖 Flujo agéntico

El caso de uso se construye con un **flujo agéntico para Claude Code**: un
orquestador (`/construir-caso-de-uso`) coordina a **5 agentes especializados**.
Ningún paso avanza sin la aprobación del anterior, y hay bucles de corrección
cuando una prueba falla o falta algo de la lista de control.

![Flujo agéntico](flujo-agentico/diagrama-flujo-agentico.png)

| # | Agente | Responsabilidad | Produce |
|:-:|---|---|---|
| 1 | 🔍 [`analista-de-patrones`](.claude/agents/analista-de-patrones.md) | Diseña el caso de uso, sus clases y sus pruebas | [especificación](flujo-agentico/especificaciones/prototype.md) |
| 2 | 👨‍💻 [`desarrollador-java`](.claude/agents/desarrollador-java.md) | Escribe el código comentado y en español | `codigo-fuente/` |
| 3 | 🧪 [`probador-java`](.claude/agents/probador-java.md) | Escribe y ejecuta las pruebas | `pruebas/` |
| 4 | 📝 [`documentador-tecnico`](.claude/agents/documentador-tecnico.md) | Crea los diagramas UML, la infografía y los documentos | `diagramas-uml/`, `documentacion/` |
| 5 | ✅ [`revisor-de-calidad`](.claude/agents/revisor-de-calidad.md) | Verifica la lista de control de la tarea | Aprobado / cambios |

**Uso** (en VS Code con la extensión Claude Code, o en la terminal con `claude`),
desde la carpeta raíz de este proyecto:
```text
/construir-caso-de-uso rpg
```
Documentación completa en [flujo-agentico/README.md](flujo-agentico/README.md) y
registro de la construcción en la [bitácora](flujo-agentico/bitacora.md).

---

## 📚 Documentación

| Documento | Contenido |
|---|---|
| [documentacion/prototype.md](documentacion/prototype.md) | Definición, caso de uso, participantes, código, ventajas y desventajas |
| [documentacion/infografia/](documentacion/infografia/) | Infografía conceptual del patrón (SVG y PNG) |
| [documentacion/guia-de-ejecucion.md](documentacion/guia-de-ejecucion.md) | Requisitos, ejecución y solución de problemas |
| [documentacion/pruebas.md](documentacion/pruebas.md) | Estrategia de pruebas y resultados |
| [diagramas-uml/README.md](diagramas-uml/README.md) | Diagramas UML y su notación |
| [flujo-agentico/README.md](flujo-agentico/README.md) | Flujo agéntico: agentes, etapas y cómo usarlo |
| [CLAUDE.md](CLAUDE.md) | Reglas comunes que respetan todos los agentes |

---

## 📏 Convenciones del código

- **Todo en español**: clases, métodos, variables, comentarios y mensajes.
- **Identificadores sin tildes ni ñ**; los textos y comentarios sí llevan tildes.
- **Javadoc en cada clase y cada método público**, indicando el **rol en el patrón**.
- **Validación de datos** con mensajes de error claros.
- **Sin dependencias externas**: solo el JDK.

---

## ✅ Cumplimiento de la tarea

| Requisito | Dónde se cumple |
|---|---|
| Flujo agéntico para construir el caso de uso | [`.claude/`](.claude/) (5 agentes + orquestador) y [`flujo-agentico/`](flujo-agentico/) |
| Caso de uso en Java del patrón creacional | [`codigo-fuente/src/rpg/patrones/prototipo/`](codigo-fuente/src/rpg/patrones/prototipo/) |
| Caso de uso según la temática del proyecto | Temática **videojuego de rol (RPG)**: Plantillas de misiones |
| Código probado y comprobado | [`pruebas/`](pruebas/): 8 pruebas, 0 fallidas, sin avisos de compilación |
| Código bien comentado | Javadoc en todas las clases y métodos públicos ([`codigo-fuente/`](codigo-fuente/)) |
| Variables y textos en español | Todo el código, la salida del programa y la documentación |
| Organizado correctamente en carpetas | Una carpeta por entregable ([estructura](#-estructura-de-carpetas)) |
| Diagramas UML | [`diagramas-uml/`](diagramas-uml/): diagrama de clases y diagrama de secuencia |
| Documentación `.md` (incluido README) | Este README + [`documentacion/`](documentacion/) + [`diagramas-uml/README.md`](diagramas-uml/README.md) + [`flujo-agentico/`](flujo-agentico/) |
| Estructura de archivos documentada en el README | Sección [Estructura de carpetas](#-estructura-de-carpetas) |
| Infografía conceptual en la carpeta de documentación | [`documentacion/infografia/`](documentacion/infografia/) |
| Cargado en el repositorio | Repositorio Git con historial de commits |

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
