# 🧪 Pruebas · Patrón Prototype

## Estrategia
- **Pruebas unitarias automáticas** escritas en Java puro.
- Se usa un **mini marco de pruebas propio** ([Verificador.java](../pruebas/src/rpg/pruebas/Verificador.java))
  para no depender de JUnit ni de descargas: el proyecto se prueba solo con el JDK.
- Las pruebas verifican la **propiedad esencial del patrón** (copia profunda; la misión prototipo nunca se altera),
  además del camino feliz y las validaciones de datos.
- [EjecutorDePruebas.java](../pruebas/src/rpg/pruebas/EjecutorDePruebas.java) termina con
  código de salida `0` si todo pasa y `1` si algo falla (útil para integración continua).

## Cómo ejecutarlas
```powershell
.\scripts\probar.ps1      # Windows
./scripts/probar.sh       # Linux / macOS / Git Bash
```

## Casos de prueba ([PruebasPrototipo.java](../pruebas/src/rpg/pruebas/PruebasPrototipo.java))
- ✅ `clonar()` devuelve un objeto distinto con los mismos datos.
- ✅ **Copia profunda**: agregar objetivos al clon no cambia el original.
- ✅ La recompensa final aplica la bonificación; un bonus fuera de 0-100 se rechaza.
- ✅ El registro entrega clones y protege el prototipo guardado.
- ✅ Modificar la misión después de registrarla no altera el registro.
- ✅ Una clave inexistente lanza `IllegalArgumentException`.

## Último resultado
Ejecutado el 01/12/2026 con OpenJDK 26 en Windows 11:
```text
PRUEBAS AUTOMÁTICAS - PATRÓN PROTOTYPE

== Prototype - Mision ==
  [OK]    clonar() devuelve un objeto distinto con los mismos datos
  [OK]    la copia es profunda: agregar objetivos al clon no cambia el original
  [OK]    la recompensa final aplica la bonificación (100 + 10% = 110 oro)
  [OK]    una bonificación fuera de 0-100 es rechazada
  [OK]    el registro entrega clones y protege el prototipo
  [OK]    modificar la misión después de registrarla no altera el registro
  [OK]    pedir una clave inexistente lanza IllegalArgumentException
  [OK]    el registro informa las claves disponibles

------------------------------------------------------------
Pruebas superadas: 8
Pruebas fallidas:  0
RESULTADO: TODAS LAS PRUEBAS PASARON
------------------------------------------------------------
```
Además, el código compila con `javac -Xlint:all` **sin ningún aviso**.
