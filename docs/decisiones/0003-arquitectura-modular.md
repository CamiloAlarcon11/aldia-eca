# 0003. Arquitectura por capas en cuatro módulos

Fecha: 2026-12-14. Estado: aceptada.

## Contexto
Las reglas de fechas y recurrencias deben poder probarse sin un teléfono.

## Decisión
MVVM con flujo de datos en una sola dirección.

| Módulo | Contiene | Depende de |
| --- | --- | --- |
| `:app` | Pantallas, ViewModels, navegación, inyección | Los tres siguientes |
| `:core:domain` | Modelos, recurrencias, casos de uso, interfaces | Nada de Android |
| `:core:data` | Room, DataStore, repositorios | `:core:domain` |
| `:core:notifications` | Alarmas, receptores, canales | `:core:domain` |

## Alternativas
- **Un solo módulo:** más rápido al inicio, pero nada impide mezclar capas.
- **Un módulo por pantalla:** excesivo para este tamaño.

## Consecuencias
Más configuración inicial de Gradle, a cambio de pruebas rápidas y límites claros.
