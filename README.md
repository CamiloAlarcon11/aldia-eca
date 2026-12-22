# AlDía ECA

_[English version](README.en.md)_

Aplicación Android de recordatorios y pagos recurrentes. Funciona sin cuenta y sin conexión: los datos se guardan en el teléfono.

> **Estado: en desarrollo.** El proyecto base compila y corre, pero la app todavía no tiene funciones para el usuario. Lo que aparece como «previsto» abajo es el plan, no algo que ya exista.

## Idea

Registrar una responsabilidad en segundos y recibir el aviso a tiempo. La app adapta sus palabras al tipo de recordatorio:

| Tipo             | Ejemplos                       | Botones del aviso          |
| ---------------- | ------------------------------ | -------------------------- |
| Recibo           | Claro, energía, agua, arriendo | Ya pagué / Aún no          |
| Actividad        | Regar plantas, sacar la basura | Hecho / Más tarde          |
| Fecha importante | Cumpleaños, cita médica        | Entendido / Recordar luego |

## Objetivos

- Crear un recordatorio común en menos de 10 segundos.
- No perder ni duplicar avisos tras reiniciar el teléfono o actualizar la app.
- Conservar el historial de pagos.
- Mantener todos los datos en el dispositivo, sin cuenta ni permiso de internet.

## Funcionalidades previstas para el MVP

- Crear, editar, completar y eliminar recordatorios.
- Repetición: una vez, diaria, cada N días, días de la semana, mensual y anual.
- Avisos locales con acciones desde la notificación, incluso con la app cerrada.
- Recibos con fecha límite, valor, estado e historial de pagos.
- Pantalla «Hoy» con vencidos, pendientes del día y próximos.
- Categorías, tema claro y oscuro.

El detalle está en [docs/requisitos.md](docs/requisitos.md).

## Tecnologías

**En uso:**

- Kotlin
- Jetpack Compose con Material 3
- Gradle con Kotlin DSL y catálogo de versiones

**Previstas, aún no incorporadas:** Room, DataStore, coroutines y Flow, Hilt, WorkManager y AlarmManager.

## Arquitectura

Capas con MVVM y flujo de datos en una sola dirección. El dominio no conoce Android.

| Módulo                | Contenido                           | Depende de              |
| --------------------- | ----------------------------------- | ----------------------- |
| `:app`                | Pantallas, ViewModels, navegación   | Los tres módulos `core` |
| `:core:domain`        | Modelos, recurrencias, casos de uso | Nada de Android         |
| `:core:data`          | Base de datos y repositorios        | `:core:domain`          |
| `:core:notifications` | Alarmas y notificaciones            | `:core:domain`          |

Las decisiones y sus alternativas están en [docs/decisiones](docs/decisiones).

## Cómo ejecutarlo

Requisitos: Android Studio reciente (probado con Rabbit 3 | 2026.2.3). Trae su propio JDK.

```bash
git clone https://github.com/CamiloAlarcon11/aldia-eca.git
```

1. Abre la carpeta `aldia-eca` en Android Studio y espera a que Gradle sincronice.
2. Elige un emulador o un teléfono con Android 8.0 (API 26) o superior.
3. Pulsa **Run**.

Para ejecutar las pruebas del dominio:

```bash
./gradlew :core:domain:test
```

En Windows usa `.\gradlew.bat` en lugar de `./gradlew`.

## Estructura

```text
aldia-eca/
├── app/
├── core/
│   ├── domain/
│   ├── data/
│   └── notifications/
├── docs/
├── gradle/
├── CHANGELOG.md
├── CONTRIBUTING.md
└── LICENSE
```

## Documentación

- [Requisitos del MVP](docs/requisitos.md)
- [Sistema de diseño](docs/diseno.md)
- [Decisiones de arquitectura](docs/decisiones)
- [Prueba de usabilidad](docs/pruebas-usabilidad.md)
- [Entorno de desarrollo](docs/entorno.md)

## Capturas

Pendientes: se agregarán cuando las pantallas estén implementadas.

## Licencia

[Apache 2.0](LICENSE)

## Autor

Edgar Camilo Alarcon Ayala
