# AlDía ECA: alcance y requisitos del MVP

Versión 1.0 (aprobada). 14 de diciembre de 2026.

## 1. Propósito

Registrar una responsabilidad en segundos y recibir el aviso a tiempo, sin cuenta ni internet.

## 2. Usuario principal

Persona que administra sus pagos y actividades del hogar desde un teléfono Android, sin conocimientos técnicos.

## 3. Glosario

- **Recordatorio:** la regla (qué, cuándo y cada cuánto).
- **Ocurrencia:** cada vez concreta que toca cumplirlo.
- **Aviso:** notificación programada antes o a la hora de una ocurrencia.
- **Pago:** registro histórico de una ocurrencia pagada.
- **Tipo:** recibo, actividad o fecha importante. Define las palabras y botones que ve el usuario.

| Tipo | Ejemplos | Botones del aviso | Estados visibles |
| --- | --- | --- | --- |
| Recibo | Claro, energía, agua, arriendo | Ya pagué / Aún no | Sin pagar, Vencido, Pagado |
| Actividad | Regar plantas, sacar basura | Hecho / Más tarde | Pendiente, Hecho, Omitido |
| Fecha importante | Cumpleaños, cita médica | Entendido / Recordar luego | Próximo, Visto |

## 4. Requisitos funcionales

| ID | Requisito | Se cumple cuando |
| --- | --- | --- |
| RF-01 | Crear un recordatorio | Con título, fecha y hora queda guardado y visible |
| RF-02 | Editar y eliminar | Los cambios actualizan sus avisos; eliminar pide confirmación |
| RF-03 | Repetir | Una vez, diaria, cada N días, días de la semana, mensual, anual |
| RF-04 | Completar | Se completa solo la ocurrencia actual y queda la siguiente |
| RF-05 | Volver a avisar | "Más tarde" y "Recordar luego" ofrecen 10 minutos, 1 hora o mañana a las 9:00; "Aún no" avisa mañana a las 9:00 |
| RF-06 | Avisos | Uno o varios por recordatorio, a la hora o con anticipación |
| RF-07 | Actuar desde el aviso | Los botones según el tipo funcionan con la app cerrada |
| RF-08 | Registrar un servicio de pago | Nombre, proveedor, valor (exacto o aproximado), vencimiento y periodicidad |
| RF-09 | Marcar como pagado | Guarda fecha y valor pagado |
| RF-10 | Historial de pagos | Se conserva aunque se edite o archive el servicio |
| RF-11 | Categorías | Vienen las iniciales y se pueden crear, editar y eliminar |
| RF-12 | Pantalla Hoy | Muestra vencidos, hoy y próximos 7 días |
| RF-13 | Tema | Claro, oscuro o según el sistema |
| RF-14 | Registrar "Llegó el recibo" | Se elige el servicio, se pone la fecha límite (y el valor, si se quiere) y queda como Sin pagar |
| RF-15 | Elegir el tipo al crear | La primera opción es Recibo, Actividad o Fecha, y el formulario solo pide lo de ese tipo |

## 5. Requisitos no funcionales

| ID | Requisito | Medida |
| --- | --- | --- |
| RNF-01 | Rapidez al crear | Menos de 10 segundos para un recordatorio común |
| RNF-02 | Confiabilidad | 14 días de uso sin avisos perdidos ni duplicados |
| RNF-03 | Recuperación | Los avisos se reprograman tras reiniciar o actualizar |
| RNF-04 | Sin conexión | La app no pide permiso de internet |
| RNF-05 | Compatibilidad | Android 8 o superior |
| RNF-06 | Accesibilidad | Contraste AA, botones de 48 dp, compatible con TalkBack |
| RNF-07 | Fluidez | Sin bloqueos visibles en un teléfono de gama básica |

## 6. Reglas de negocio

- RN-01: un pago no hecho sigue como vencido aunque llegue el siguiente.
- RN-02: en actividades que no son pagos, al llegar la siguiente ocurrencia, la anterior queda como omitida.
- RN-03: un recordatorio de pago trae por defecto avisos 3 días antes y el mismo día.
- RN-04: los demás traen por defecto un aviso a la hora programada.
- RN-05: en un mensual del día 31, los meses cortos usan su último día.
- RN-06: los valores están en pesos colombianos (COP).
- RN-07: se puede pagar antes del vencimiento; los avisos de esa ocurrencia se cancelan.
- RN-08: cada recibo tiene su propia fecha límite y valor, que pueden cambiar de un mes a otro.
- RN-09: si se acerca la fecha habitual y no se ha registrado el recibo, la app pregunta si ya llegó.

## 7. Fuera del MVP

Calendario, búsqueda y filtros, copia de seguridad manual, plantillas, estadísticas, widgets, repetición por horas, adjuntos, lenguaje natural, sincronización, ubicación e iOS.

## 8. Permisos

- Notificaciones: necesario para avisar.
- Alarmas exactas: para avisar a la hora precisa.
- Inicio del teléfono: para reprogramar los avisos.
