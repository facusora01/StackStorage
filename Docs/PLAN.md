# Plan

## Done

- Quick stack to nearby containers, with path-based reach and item animation.
- Container sort (two layouts, one per mouse button) for chests and shulker boxes.
- Slot locks, update notifier.
- Ports to 1.20.1 through 26.2, Forge and NeoForge.
- Quick stack into modded chests through the `stackstorage:quick_stack_targets`
  block tag, including Iron Chests (branch `feat/modded-chests`, 26.2 only so far).
- New mod icon from an in-game recording of four chests with items orbiting them
  (`art/icon_modrinth.gif` for Modrinth, `art/icon_static_512.png` as `icon.png`).
  Replaces the icon Modrinth rejected as AI-generated (rule 6.2a).
- NeoForge metadata: `iconFile` instead of the deprecated `logoFile`, and
  `min_format`/`max_format` in `pack.mcmeta`.

## In progress

- Release 1.2.0 (modded chests + new icon) on every version branch: one
  `feat/modded-chests-<version>` branch and PR per version. Upload to Modrinth once
  the moderation review is resolved.
- Run the `iron_chest_receives_items` gametest with the Iron Chests jar in the dev
  run. Without it the test passes without checking anything.

## Pending

- Medium: gametests for quick stack exist only on 26.2; older branches have none.

- High: port the new icon and the metadata fixes to the other version branches.

- High: answer the Modrinth moderation note about AI-generated content (rule 6.2b).
  Facu decides how.
- Medium: sort button for modded chest screens (Iron Chests uses its own menu and
  screen, so `ContainerSortHandler` and `ClientHooks` skip it).
- Low: double modded chests are treated as separate containers (none known yet).
