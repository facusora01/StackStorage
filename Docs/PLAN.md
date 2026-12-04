# Plan

## Done

- Quick stack to nearby containers, with path-based reach and item animation.
- Container sort (two layouts, one per mouse button) for chests and shulker boxes.
- Slot locks, update notifier.
- Ports to 1.20.1 through 26.2, Forge and NeoForge.
- Quick stack into modded chests through the `stackstorage:quick_stack_targets`
  block tag, including Iron Chests (branch `feat/modded-chests`, 26.2 only so far).

## In progress

- Modded chest support: test in game with Iron Chests on 26.2, then port the tag and
  the check to the other version branches. On 1.21 and older the tag folder is
  `tags/blocks/` and the common tag is `forge:chests` on Forge 1.20.x.

## Pending

- High: replace the mod icon (`common/src/main/resources/icon.png` and the Modrinth
  project icon). Modrinth rejected it as AI-generated (rule 6.2a). Also delete
  `common/src/main/resources/icon - Copy.png`.
- High: answer the Modrinth moderation note about AI-generated content (rule 6.2b).
  Facu decides how.
- Medium: sort button for modded chest screens (Iron Chests uses its own menu and
  screen, so `ContainerSortHandler` and `ClientHooks` skip it).
- Low: double modded chests are treated as separate containers (none known yet).
