# Bitácora

## 2026-12-05 — Icono de CurseForge

- CurseForge acepta el GIF como logo (lo guarda en 400×400, animado), pero solo lo
  anima en la página del mod. En la búsqueda usa una miniatura de un solo cuadro: el
  primero del GIF.
- `art/icon_modrinth.gif` se rotó para que empiece en el cuadro 53, donde los cuatro
  cofres y los ítems se leen mejor a 64 px. Misma animación, 239 KB (bajo 256 KiB).
- Subido a CurseForge como logo. Antes se probó un PNG recortado de
  `icon_static_512.png`; quedó reemplazado por el GIF.
- La página pública tardaba en mostrar el logo nuevo: CurseForge parece aplicar el
  cambio con demora. Falta confirmar que aparezca.

## 2026-12-04 (cierre) — Release 1.2.0

- 21 jars compilados (Forge y NeoForge, 1.20.1 a 26.2); cada uno lleva el tag y el
  icono nuevo. Las ramas 1.20.x a 1.21.5 necesitan Java 21 para Gradle (con Java 25
  fallan), y 1.20.1 guarda el icono en `forge/`, no en `common/`.
- PRs #2 a #11 (una por versión) además del #1 en 26.2. Sin mergear.
- Subido a Modrinth como versión 1.2.0, con el mismo nombre, versiones de juego y
  loaders que 1.1.0, y a CurseForge (proyecto 1711862) con el mismo changelog.
- Se borró `art/sort_preview.png` (vista previa generada). La galería de Modrinth
  quedó igual: son capturas reales que siguen vigentes.
- Proyecto de Modrinth de nuevo en revisión tras responder las notas 6.2a y 6.2b.


## 2026-12-04 (noche) — Gametests y port a todas las versiones

Qué se hizo:
- Gametests de quick stack en 26.2 (`QuickStackGameTests`): cofre vanilla recibe,
  cofre de Iron Chests recibe (si el mod está en el run), y una tolva (Container fuera
  del tag) se ignora. Los 16 gametests pasan. Se confirmaron los 14 IDs de Iron Chests
  en su jar 26.2 (16.8.3).
- El jugador simulado del gametest no tiene el canal del mod, así que el paquete de
  animación falla después de mover los ítems; el test lo tolera. En juego real no
  pasa porque el canal es obligatorio.
- Versión 1.2.0. Port del tag, el icono y `Docs/` a las 10 ramas restantes; el tag
  también incluye `#forge:chests` para Forge 1.20.x (y usa `tags/blocks/` ahí).

No probado: Iron Chests instalado de verdad (correr su jar quedó a la espera del OK
de Facu). Las ramas viejas no tienen gametests de quick stack.


## 2026-12-04 (tarde) — Icono nuevo

Qué se hizo:
- Facu armó en el juego una escena con 4 cofres e ítems girando alrededor
  (datapack temporal con `item_display`, no forma parte del mod), la grabó y de ahí
  salió el icono: `art/icon_modrinth.gif` (160×160, 4,5 s = una vuelta, 218 KB,
  bajo el límite de 256 KiB de Modrinth) y `art/icon_static_512.png`, copiado a
  `common/src/main/resources/icon.png`. Se borró `icon - Copy.png`.
- NeoForge: `logoFile` pasó a `iconFile` (avisaba al cargar) y `pack.mcmeta` declara
  `min_format`/`max_format` (el formato viejo daba error y caía en fallback).

Decisión de Facu: icono hecho con una captura propia del juego, no con una imagen
generada.

Probado: el juego carga sin el aviso de `logoFile` tras el cambio (pendiente de
confirmar en el próximo arranque). Quick stack con Iron Chests sigue sin probar.

Por dónde seguir: responder la nota 6.2b de Modrinth, probar Iron Chests, portar.


## 2026-12-04 — Iron Chests y moderación de Modrinth

Qué se hizo:
- Rama `feat/modded-chests` desde `26.2`. Quick stack ahora acepta cualquier bloque
  del tag `stackstorage:quick_stack_targets` cuyo block entity sea un `Container`.
  El tag trae `#c:chests` y los 14 cofres de Iron Chests (normales y trapped), todos
  `required: false`. Responde al pedido de un usuario de soportar Iron Chests.
- Se creó `Docs/` (el proyecto no la tenía), armada desde el código y el historial.

Probado: compila Forge y NeoForge 26.2; el tag entra en los dos jars.
No probado: en el juego con Iron Chests instalado. Los IDs de Iron Chests salen de
los nombres de las loot tables del repo `progwml6/ironchest`, no del registro.

Modrinth pidió cambios: el icono es imagen IA (6.2a) y el proyecto se considera
contenido generado por IA (6.2b). Pendiente de decisión de Facu.

Por dónde seguir: probar con Iron Chests en 26.2, abrir PR, portar a las otras ramas.

## Antes de esta bitácora

Historial resumido desde git: scaffold Forge 1.20.1 (2026-07-07), quick stack, sort,
update notifier, icono (2026-09-18), alcance por camino y layouts de sort
(2026-09-21), separación `common/` + `forge/` (2026-09-23), ports hasta 26.2
(2026-09-24/25), configs de VS Code para NeoForge (2026-10-02).
