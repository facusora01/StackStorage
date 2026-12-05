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

- Release 1.2.0 published on Modrinth (21 versions) and CurseForge (21 files,
  project 1711862) on 2026-12-04.
- CurseForge logo set to the animated GIF, reordered so its first frame (the one
  CurseForge shows in search results) is the most legible.

## In progress

- Merge the 1.2.0 PRs (#1 to #11), one per version branch. Merging is Facu's call.
- Run the `iron_chest_receives_items` gametest with the Iron Chests jar in the dev
  run. Without it the test passes without checking anything.

## Pending

- Low: confirm the new CurseForge logo shows on the public page (it lagged on
  2026-12-05). Modrinth still has the GIF's old frame order; re-upload only if wanted.

- Low: `CF_PROJECT_ID` in Facu's environment points to Mob Level (1697677), not
  StackStorage (1711862). Use the right ID when uploading to CurseForge.

- Medium: gametests for quick stack exist only on 26.2; older branches have none.

- High: port the new icon and the metadata fixes to the other version branches.

- High: answer the Modrinth moderation note about AI-generated content (rule 6.2b).
  Facu decides how.
- Medium: sort button for modded chest screens (Iron Chests uses its own menu and
  screen, so `ContainerSortHandler` and `ClientHooks` skip it).
- Low: double modded chests are treated as separate containers (none known yet).
