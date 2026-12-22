# 0001. Android primero, con Kotlin y Jetpack Compose

Fecha: 2026-12-14. Estado: aceptada.

## Contexto
La función crítica son los avisos con la app cerrada. El desarrollo lo hace una sola persona.

## Decisión
La versión 1.0 es para Android 8 o superior, en Kotlin con Jetpack Compose y Material 3.

## Alternativas
- **Flutter:** un código para Android e iOS, pero los avisos dependen de plugins y código nativo.
- **React Native:** la misma dependencia de librerías para la parte crítica.

## Consecuencias
- Acceso directo a alarmas, receptores y widgets.
- iOS requerirá trabajo adicional. El dominio se escribe en Kotlin puro para poder compartirlo después.
