# 📐 Diagramas UML · Patrón Prototype

Diagramas necesarios para entender el caso de uso **Plantillas de misiones**. Están en
formato **SVG** (vectorial, editable) y **PNG** (imagen).

| Archivo | Qué muestra |
|---|---|
| [diagrama-clases](diagrama-clases.png) ([SVG](diagrama-clases.svg)) | Clases, su **rol en el patrón**, atributos, métodos y relaciones |
| [diagrama-secuencia](diagrama-secuencia.png) ([SVG](diagrama-secuencia.svg)) | El **flujo** del caso de uso, con los pasos numerados en orden |

## Notación usada
| Símbolo | Significado |
|---|---|
| `«interface»`, `«abstract»`, `«enum»`… | Estereotipo: tipo de elemento o rol en el patrón |
| `+` / `−` / `#` / `~` | Público / privado / protegido / de paquete |
| Texto subrayado | Miembro `static` |
| Línea continua con triángulo hueco ─▷ | Herencia (`extends`) |
| Línea punteada con triángulo hueco ┄▷ | Realización (`implements`) |
| Línea punteada con flecha abierta ┄> | Dependencia («usa», «crea») |
| Rombo relleno ◆ / hueco ◇ | Composición / agregación |
| Flecha con punta rellena → (secuencia) | Llamada a un método |
| Flecha punteada ┄> (secuencia) | Retorno o creación («create») |
| Círculos numerados | Orden de los pasos del flujo |

## Diagrama de clases
![Diagrama de clases](diagrama-clases.png)

## Diagrama de secuencia
![Diagrama de secuencia](diagrama-secuencia.png)
