# Bitácora del flujo agéntico · Patrón Prototype

Registro de cada ejecución del flujo `/construir-caso-de-uso`. El orquestador
agrega una fila al terminar.

> **Nota:** este caso de uso lo construyó Claude Code en sesiones de trabajo
> directas, siguiendo las mismas fases del flujo (análisis → desarrollo →
> pruebas → documentación → revisión), no mediante el comando. Las correcciones
> registradas abajo son las que realmente se hicieron. Las siguientes
> ejecuciones del comando agregarán sus propias filas.

| Fecha | Versión | Caso de uso | Vueltas desarrollo ↔ pruebas | Vueltas de revisión | Pruebas | Resultado |
|---|---|---|---|---|---|---|
| 30/11/2026 | 1 · cafetería | Combos promocionales | 1 (aviso `this-escape` del compilador) | 0 | 8 / 8 | ✅ Aprobado (temática reemplazada) |
| 30/11/2026 | 2 · RPG | Plantillas de misiones | 0 | 0 | 8 / 8 | ✅ Aprobado |
| 04/12/2026 | 3 · RPG | Plantillas de misiones | 0 | 1 (validación humana: rutas `docs/`, UML solo SVG, estrategia de copia, demo de independencia) | 8 / 8 | ✅ Aprobado |

## Observaciones
- La versión 1 usaba la temática «cafetería»; se cambió a «videojuego de rol
  (RPG)» porque otros compañeros ya la habían usado.
- **Scripts**: en Windows PowerShell 5.1 el argumento `-Dstdout.encoding=UTF-8`
  debe ir entre comillas (ya corregido en `ejecutar.ps1` y `probar.ps1`).
- **Versión 1**: el compilador avisó de una posible fuga de `this` en el
  constructor (llamaba a un método que se puede sobrescribir). Se corrigió con
  un método estático privado de validación; en la versión 2 se aplicó desde el
  inicio en `Mision` con `validarBonus`.
- Este proyecto se separó del proyecto combinado de los 5 patrones para
  entregarse como repositorio independiente (01/12/2026). Se conservaron el
  código, las pruebas, los diagramas, la infografía y la documentación del patrón.
- **Total actual**: 8 pruebas, 0 fallidas; compilación con `-Xlint:all` sin avisos.
