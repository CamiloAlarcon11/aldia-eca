# Guía de contribución

Este es un proyecto personal con fines de portafolio. Las sugerencias son bienvenidas por *issues*. Las siguientes reglas son las que sigue el propio proyecto.

## Flujo de trabajo

- `main` siempre debe compilar y pasar las pruebas.
- Cada cambio va en una rama propia y entra por *pull request*:
  - `feat/nombre-corto` para funcionalidades.
  - `fix/nombre-corto` para correcciones.
  - `docs/nombre-corto` para documentación.
  - `refactor/nombre-corto` para reorganizar código sin cambiar su comportamiento.
- Los cambios de versión se marcan con etiquetas `v0.1.0`.

## Commits

Se usa [Conventional Commits](https://www.conventionalcommits.org/) en inglés:

```text
feat: implement reminder creation
fix: correct monthly reminder scheduling
refactor: improve reminder architecture
test: cover leap-year recurrence
docs: update project documentation
chore: update dependencies
```

Un commit por idea. Mensajes en imperativo y en una línea.

## Código

- Código e identificadores en inglés; textos de la interfaz en español, en recursos de strings.
- Clases en `PascalCase`, funciones y variables en `camelCase`, tablas en `snake_case`.
- Pantallas `XxxScreen`, lógica de pantalla `XxxViewModel`, casos de uso `VerbNounUseCase`.
- El módulo `:core:domain` no depende de Android.
- Todo cambio de reglas de fechas o recurrencias lleva pruebas.

## Antes de abrir un pull request

```bash
./gradlew test
./gradlew assembleDebug
```

En Windows: `.\gradlew.bat`.

## Qué no se sube

Claves de firma (`*.jks`, `*.keystore`), `keystore.properties`, `local.properties`, archivos `.env`, copias de seguridad reales y capturas con datos personales.
