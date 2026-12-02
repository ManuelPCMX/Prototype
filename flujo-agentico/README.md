# 🤖 Flujo agéntico

Este proyecto incluye un **flujo agéntico** para Claude Code: varios agentes de IA
especializados que, coordinados por un orquestador, construyen un caso de uso
completo del patrón de diseño creacional **Prototype**. El caso de uso queda **analizado,
programado, probado, documentado y revisado**.

![Diagrama del flujo agéntico](diagrama-flujo-agentico.png)

## ¿Qué es un flujo agéntico?
Un **agente** es un modelo de IA que puede usar herramientas (leer y escribir
archivos, ejecutar comandos) para cumplir un objetivo. En un **flujo agéntico**
el trabajo se divide entre varios agentes, cada uno con un rol y unas reglas, y
un **orquestador** decide el orden, revisa los resultados y repite pasos cuando
algo falla. Es parecido a un equipo de desarrollo real.

## Componentes

| Componente | Archivo | Rol |
|---|---|---|
| 🧭 Orquestador | [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) | Comando `/construir-caso-de-uso` que coordina a los agentes |
| 🔍 Analista | [`.claude/agents/analista-de-patrones.md`](../.claude/agents/analista-de-patrones.md) | Diseña el caso de uso y sus pruebas |
| 👨‍💻 Desarrollador | [`.claude/agents/desarrollador-java.md`](../.claude/agents/desarrollador-java.md) | Escribe el código Java comentado |
| 🧪 Probador | [`.claude/agents/probador-java.md`](../.claude/agents/probador-java.md) | Escribe y ejecuta las pruebas |
| 📝 Documentador | [`.claude/agents/documentador-tecnico.md`](../.claude/agents/documentador-tecnico.md) | Crea los diagramas UML, la infografía y los documentos |
| ✅ Revisor | [`.claude/agents/revisor-de-calidad.md`](../.claude/agents/revisor-de-calidad.md) | Verifica la lista de control de la tarea |
| 📏 Reglas comunes | [`CLAUDE.md`](../CLAUDE.md) | Convenciones que todos los agentes respetan |
| 📋 Plantilla | [`plantillas/especificacion-caso-de-uso.md`](plantillas/especificacion-caso-de-uso.md) | Formato de la especificación del analista |
| 📂 Especificaciones | [`especificaciones/`](especificaciones/) | La especificación del caso de uso del patrón Prototype |
| 📓 Bitácora | [`bitacora.md`](bitacora.md) | Registro de ejecuciones y correcciones |

## Etapas del flujo

| # | Etapa | Agente | Entrada | Salida | Si falla… |
|---|---|---|---|---|---|
| 1 | Análisis | analista-de-patrones | patrón + temática | especificación `.md` | — |
| 2 | Desarrollo | desarrollador-java | especificación | código en `codigo-fuente/` | — |
| 3 | Pruebas | probador-java | código | pruebas + informe | vuelve a la etapa 2 (máx. 3 veces) |
| 4 | Documentación | documentador-tecnico | código aprobado | UML, infografía, `.md`, README | — |
| 5 | Revisión | revisor-de-calidad | todo lo anterior | APROBADO / cambios | vuelve al agente responsable |

## Cómo usarlo

1. Abre la carpeta del proyecto en **VS Code** con la extensión **Claude Code**
   (o en la terminal con `claude`).
2. Escribe el comando (la temática es opcional):
   ```text
   /construir-caso-de-uso rpg
   ```
3. El orquestador llamará a cada agente en orden. Al final verás la tabla de
   archivos creados y el resultado de las pruebas.

> 💡 Para adaptar el proyecto a **otra temática** (por ejemplo, una biblioteca o
> un gimnasio) basta con indicar otra temática en el comando: los agentes
> generan casos de uso nuevos con las mismas reglas.

## Ventajas de trabajar así
- **Especialización**: cada agente recibe instrucciones cortas y precisas.
- **Calidad**: nada avanza sin pruebas aprobadas ni lista de control cumplida.
- **Trazabilidad**: especificaciones y bitácora documentan cada decisión.
- **Repetible**: el mismo comando sirve para regenerar el caso de uso con otra temática.
