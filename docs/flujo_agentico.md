# 🤖 Flujo agéntico · Patrón Prototype

Este documento describe el **flujo de trabajo asistido por IA** con el que se
construyó el caso de uso **Plantillas de misiones** del patrón Prototype en el
videojuego de rol «Reino de Patrones». También explica qué parte validó el equipo.

![Diagrama del flujo agéntico](flujo_agentico/diagrama-flujo-agentico.png)

---

## 1. Objetivo

Construir, con apoyo de agentes de IA y bajo supervisión del equipo, un caso de
uso en Java del patrón **Prototype** que:

- Cree objetos nuevos **copiando un prototipo ya configurado** en lugar de
  repetir una configuración costosa.
- Permita **modificar la copia sin cambiar el original** (copia profunda).
- Quede **probado, documentado** (README, UML en SVG, infografía) y **revisado**
  contra los criterios de aceptación de la tarea.

## 2. Entradas

| Entrada | Descripción |
|---|---|
| Enunciado de la tarea | Caso de uso, criterios de aceptación del patrón Prototype y lista de entregables obligatorios. |
| Patrón y temática | Patrón **Prototype** · temática **videojuego de rol (RPG)** (argumento del comando: `rpg`). |
| Reglas del proyecto | [`CLAUDE.md`](../CLAUDE.md): todo en español, Javadoc, rutas de cada entregable y definición de «terminado». |
| Plantilla de especificación | [`flujo_agentico/plantillas/especificacion-caso-de-uso.md`](flujo_agentico/plantillas/especificacion-caso-de-uso.md) |
| Definición de los agentes | [`.claude/agents/`](../.claude/agents/) y el orquestador [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) |

## 3. Pasos

| # | Etapa | Responsable | Entrada | Salida | Si falla… |
|---|---|---|---|---|---|
| 1 | Análisis | agente `analista-de-patrones` | patrón + temática | especificación del caso de uso | — |
| 2 | Desarrollo | agente `desarrollador-java` | especificación | código en `codigo-fuente/` | — |
| 3 | Pruebas | agente `probador-java` | código | pruebas + informe | vuelve al paso 2 (máx. 3 veces) |
| 4 | Documentación | agente `documentador-tecnico` | código aprobado | UML (SVG), infografía, documentos, README | — |
| 5 | Revisión automática | agente `revisor-de-calidad` | todo lo anterior | APROBADO / cambios | vuelve al agente responsable (máx. 2 veces) |
| 6 | **Validación humana** | **equipo** | todos los entregables | aprobación final y commit | se pide la corrección y se repite el paso correspondiente |

Para ejecutar el flujo, abre la carpeta del proyecto en VS Code con la extensión
**Claude Code** (o en la terminal con `claude`) y escribe:

```text
/construir-caso-de-uso rpg
```

## 4. Agentes y herramientas utilizadas

| Agente / herramienta | Archivo | Uso |
|---|---|---|
| 🧭 Orquestador | [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) | Comando `/construir-caso-de-uso`: coordina a los agentes en orden |
| 🔍 Analista | [`.claude/agents/analista-de-patrones.md`](../.claude/agents/analista-de-patrones.md) | Diseña el caso de uso, las clases y las pruebas |
| 👨‍💻 Desarrollador | [`.claude/agents/desarrollador-java.md`](../.claude/agents/desarrollador-java.md) | Escribe el código Java comentado en español |
| 🧪 Probador | [`.claude/agents/probador-java.md`](../.claude/agents/probador-java.md) | Escribe y ejecuta las pruebas |
| 📝 Documentador | [`.claude/agents/documentador-tecnico.md`](../.claude/agents/documentador-tecnico.md) | Diagramas UML en SVG, infografía y documentos |
| ✅ Revisor | [`.claude/agents/revisor-de-calidad.md`](../.claude/agents/revisor-de-calidad.md) | Verifica la lista de control de la tarea |
| Claude Code (modelo Claude) | — | Asistente de IA que ejecuta los agentes |
| JDK 17+ (`javac`, `java`) | [`scripts/`](../scripts/) | Compilar, ejecutar la demo y correr las pruebas |
| Microsoft Edge / Chrome sin ventana | [`scripts/generar-imagenes.ps1`](../scripts/generar-imagenes.ps1) | Exportar la infografía SVG a PNG |
| Git y GitHub | — | Control de versiones y entrega del repositorio |

## 5. Archivos generados

| Tipo | Archivos |
|---|---|
| Especificación | [`docs/flujo_agentico/especificaciones/prototype.md`](flujo_agentico/especificaciones/prototype.md) |
| Código Java | [`Prototipo.java`](../codigo-fuente/src/rpg/patrones/prototipo/Prototipo.java), [`Mision.java`](../codigo-fuente/src/rpg/patrones/prototipo/Mision.java), [`RegistroDeMisiones.java`](../codigo-fuente/src/rpg/patrones/prototipo/RegistroDeMisiones.java), [`DemostracionPrototipo.java`](../codigo-fuente/src/rpg/patrones/prototipo/DemostracionPrototipo.java), [`Principal.java`](../codigo-fuente/src/rpg/Principal.java), [`Consola.java`](../codigo-fuente/src/rpg/utilidades/Consola.java) |
| Pruebas | [`pruebas/src/rpg/pruebas/`](../pruebas/src/rpg/pruebas/) (`PruebasPrototipo`, `Verificador`, `EjecutorDePruebas`) |
| UML (solo SVG) | [`docs/uml/diagrama-clases.svg`](uml/diagrama-clases.svg), [`docs/uml/diagrama-secuencia.svg`](uml/diagrama-secuencia.svg) |
| Infografía | [`docs/infografia_patron.png`](infografia_patron.png) (fuente editable: [`docs/fuentes/infografia_patron.svg`](fuentes/infografia_patron.svg)) |
| Documentación | [`README.md`](../README.md), [`docs/prototype.md`](prototype.md), [`docs/guia-de-ejecucion.md`](guia-de-ejecucion.md), [`docs/pruebas.md`](pruebas.md), [`docs/diagramas-uml.md`](diagramas-uml.md) |
| Registro | [`docs/flujo_agentico/bitacora.md`](flujo_agentico/bitacora.md) |
| Scripts | [`scripts/`](../scripts/) (compilar, ejecutar, probar, generar imágenes) |

## 6. Validación humana

La IA propone y el **equipo decide**. Nada se entregó sin que una persona lo
revisara:

| Qué se validó | Cómo se validó | Resultado |
|---|---|---|
| Elección del caso de uso | El equipo revisó la especificación del analista y **cambió la temática** de «cafetería» a «RPG» porque otros compañeros ya la usaban (ver [bitácora](flujo_agentico/bitacora.md)). | ✅ Aprobado (versión 2) |
| Correcto uso del patrón | Revisión manual de `Mision.clonar()` y del constructor de copia: la lista `objetivos` se duplica y los campos inmutables se copian. | ✅ Copia profunda confirmada |
| Ejecución del programa | El equipo ejecutó `scripts/ejecutar.ps1` y comprobó en la salida que la copia es distinta del original, conserva sus valores y que modificarla no cambia el original. | ✅ Correcto |
| Pruebas | El equipo ejecutó `scripts/probar.ps1`: 8 pruebas superadas, 0 fallidas, sin avisos de compilación. | ✅ Correcto |
| Avisos del compilador | Se detectó un aviso `this-escape` en la versión 1 y se pidió corregirlo con un método estático privado de validación. | ✅ Corregido |
| Diagramas UML | Se comparó cada nombre de clase y método de los SVG con el código. | ✅ Coinciden |
| Infografía | El equipo revisó y ajustó el contenido (definición, funcionamiento, cuándo usarlo, ventajas y limitaciones) y aprobó la versión final. | ✅ Aprobada |
| Cumplimiento de entregables | Se revisó la lista de entregables del enunciado (rutas `docs/`, UML solo en SVG, README con estrategia de copia) y se reorganizó el repositorio para cumplirla. | ✅ Cumple |

> **Criterio del equipo:** todo lo que generan los agentes se trata como un
> borrador. Solo se hace commit después de compilar, ejecutar, probar y leer
> el resultado.
