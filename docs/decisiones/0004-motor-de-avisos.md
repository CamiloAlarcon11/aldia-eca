# 0004. Motor de avisos con AlarmManager

Fecha: 2026-12-14. Estado: aceptada.

## Contexto
Android borra las alarmas al apagar el teléfono y limita las alarmas exactas.

## Decisión
- La base de datos es la única fuente de verdad.
- AlarmManager programa el siguiente aviso de cada ocurrencia abierta.
- Cada alarma tiene un identificador fijo, así que reprogramar no duplica.
- Se reprograma al reiniciar, actualizar, cambiar hora o zona y conceder el permiso.
- WorkManager revisa una vez al día que no falte nada.
- Se usa SCHEDULE_EXACT_ALARM. Si el usuario lo niega, se usan alarmas aproximadas y se le informa.

## Alternativas
- **Solo WorkManager:** no garantiza la hora exacta.
- **Servicio permanente:** gasta batería.
- **Notificaciones desde un servidor:** requieren internet.

## Consecuencias
Algunos fabricantes pueden retrasar avisos por ahorro de batería. Se necesitan pruebas en equipos reales y una pantalla de diagnóstico.
