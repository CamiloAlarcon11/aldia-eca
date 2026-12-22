# 0002. Datos solo en el teléfono

Fecha: 2026-12-14. Estado: aceptada.

## Contexto
La app guarda pagos y actividades personales. No necesita compartir datos entre personas.

## Decisión
Room para los datos y DataStore para las preferencias. Sin backend, sin cuenta y sin permiso de internet. Se deja activada la copia automática de Android para recuperar datos al cambiar de teléfono.

## Alternativas
- **Servicio en la nube:** permite sincronizar, pero agrega costos, inicio de sesión y manejo de datos personales.
- **Desactivar la copia automática:** más reservado, pero perder el teléfono significa perder todo.

## Consecuencias
- Funciona sin conexión y no hay servidor que mantener.
- La copia automática depende de la configuración del teléfono y de la cuenta del usuario.
- La exportación manual llega en la versión 1.0.
