# AlDía ECA: sistema de diseño

Versión 1.0. 15 de diciembre de 2026.

## 1. Principios

1. **Una pantalla, una decisión.** Cada pantalla tiene una acción principal, grande y única.
2. **El lenguaje se adapta al tipo.** Recibo: «Ya pagué». Actividad: «Hecho». Fecha importante: «Visto».
3. **Letra grande, poco contenido.** Nada por debajo de 16 sp.
4. **El color informa, no decora.** El rojo solo aparece en lo vencido, y siempre con texto.

## 2. Colores

Contrastes calculados con la fórmula WCAG 2.1. El mínimo exigido es 4,5:1 para texto y 3:1 para bordes de controles.

### Tema claro

| Token | Valor | Uso | Contraste |
| --- | --- | --- | --- |
| `background` | `#F8FAF9` | Fondo de pantalla | |
| `surface` | `#FFFFFF` | Tarjetas | |
| `onBackground` | `#141A19` | Texto principal | 16,8 |
| `onBackgroundMuted` | `#55615F` | Texto de apoyo | 6,1 |
| `primary` | `#0F6E64` | Botón principal, selección | 5,8 sobre el fondo |
| `onPrimary` | `#FFFFFF` | Texto sobre el botón principal | 6,1 |
| `primaryContainer` | `#DDF0EC` | Botones suaves («Hecho») | |
| `onPrimaryContainer` | `#0A4F48` | Texto sobre ellos | 8,0 |
| `errorContainer` | `#FCEDEC` | Tarjeta de vencido | |
| `onErrorContainer` | `#B3261E` | Texto de vencido | 5,7 |
| `warningContainer` | `#FFF4E2` | Tarjeta de próximo vencimiento | |
| `onWarningContainer` | `#7A4A00` | Texto de próximo | 6,9 |
| `outline` | `#8C9694` | Borde de botones secundarios y campos | 3,0 |
| `divider` | `#E1E7E6` | Líneas separadoras | |

### Tema oscuro

| Token | Valor | Contraste |
| --- | --- | --- |
| `background` | `#111514` | |
| `onBackground` | `#E6EDEB` | 15,5 |
| `onBackgroundMuted` | `#A3B0AD` | 8,2 |
| `primary` | `#6FD3C3` | 10,3 |
| `onPrimary` | `#0A2420` | 9,2 |
| `onErrorContainer` | `#F2B8B5` | 10,8 |

Los contenedores y las superficies del tema oscuro se definen al implementar el tema (Objetivo 21) y se verifican con la misma fórmula.

### Reglas de color

- El estado nunca se indica solo con color: «Vencido» siempre lleva la palabra.
- El color del recordatorio lo da su **categoría**, no el recordatorio.
- No más de dos colores de énfasis por pantalla.

## 3. Tipografía

Fuente: **Inter** (licencia abierta). Si falla la carga, se usa la fuente del sistema.

| Estilo | Tamaño | Peso | Uso |
| --- | --- | --- | --- |
| `display` | 44 sp | Bold | Un solo valor destacado (total por pagar) |
| `headline` | 36 sp | Bold | Título de pantalla |
| `title` | 32 sp | Bold | Título de formulario |
| `item` | 20–22 sp | SemiBold | Nombre en una tarjeta |
| `body` | 18–19 sp | Regular o SemiBold | Etiquetas y texto de formulario |
| `support` | 16–17 sp | Regular | Fechas y detalles |
| `button` | 17–21 sp | SemiBold | Texto de botones |

Los tamaños son en `sp`, así que escalan con la configuración de letra del teléfono. Las pantallas deben seguir viéndose bien al 130 %.

## 4. Espaciado, forma y tamaños

| Elemento | Valor |
| --- | --- |
| Escala de espacio | 4, 8, 12, 16, 20, 24, 32 dp |
| Margen lateral de pantalla | 20 dp |
| Separación entre tarjetas | 12 dp |
| Esquinas de tarjeta | 20 dp |
| Esquinas de botón | 14 dp (grande: 18 dp) |
| Botón en tarjeta | 52–56 dp de alto |
| Botón principal de pantalla | 60–64 dp de alto |
| Mínimo táctil | 48 dp |
| Barra inferior | 72 dp |

Sin sombras ni degradados. La jerarquía se da con tamaño, espacio y color de fondo.

## 5. Iconografía

Los bocetos usan solo texto. Si se agregan iconos, serán **Material Symbols redondeados**, siempre acompañados de una etiqueta. Un icono sin texto debe llevar descripción para TalkBack.

## 6. Componentes reutilizables

| Componente | Descripción | Variantes |
| --- | --- | --- |
| `PrimaryButton` | Botón relleno, ancho completo | Grande (pantalla), mediano (tarjeta) |
| `SoftButton` | Fondo `primaryContainer` | «Hecho», «Visto» |
| `OutlineButton` | Borde `outline` | «Aún no», «Más tarde» |
| `ReminderCard` | Título, detalle y acción | Vencido, hoy, próximo |
| `OptionCard` | Tarjeta grande con una sola frase | Destacada, normal |
| `ChoiceChip` | Selector de servicio | Seleccionado, normal, «+ Otro» |
| `DateField` | Campo de fecha | Con foco, normal |
| `AmountField` | Campo de valor en pesos | Con foco, normal |
| `ScreenTitle` | Título de pantalla con fecha opcional | |
| `BottomBar` | Hoy, Pagos y Ajustes | |
| `EmptyState` | Mensaje y acción cuando no hay nada | |

## 7. Estados vacíos y mensajes

| Situación | Mensaje | Acción |
| --- | --- | --- |
| Hoy sin pendientes | «Todo al día» | «+ Agregar» |
| Sin recibos | «Aquí verás tus recibos» | «Llegó un recibo» |
| Pago registrado | «Pagado» con opción «Deshacer» | Deshacer |
| Eliminar un recordatorio | «¿Eliminar este recordatorio?» | Eliminar / Cancelar |
| Permiso de alarmas negado | «Los avisos pueden llegar con retraso» | «Activar» |

Reglas de texto: frases cortas, sin tecnicismos, sin signos de exclamación y sin culpar al usuario.

## 8. Movimiento

- Entre 150 y 250 ms.
- Se usa solo para confirmar (marcar como hecho) y para entrar y salir de pantallas.
- Respeta la opción «Quitar animaciones» de Android.

## 9. Accesibilidad

- Objetivos táctiles de 48 dp como mínimo.
- Contraste AA, verificado en la sección 2.
- Texto escalable al 130 % sin cortarse.
- Etiqueta para TalkBack en todo control sin texto visible.
- Orden de lectura igual al orden visual.
