# StackStorage

Minecraft mod for Forge and NeoForge that adds quick stack to nearby containers, a
sort button for chests and shulker boxes, and slot locks. It exists to make chest
rooms less tedious without turning storage into an automation system.

Each Minecraft version lives on its own branch (`1.20.1` ... `26.2`); `1.20.1` is the
default. Changes are made on one version branch and ported to the others by hand.

## Design decisions

- `common/` holds all mod logic using vanilla code only; `forge/` and `neoforge/` are
  thin loader adapters (events, networking, config). This keeps ports cheap.
- Quick stack only tops off item types a container already holds. It never fills a
  container with items it did not have before.
- Quick stack reach is measured as a walking path through open space
  (`PathDistance`), not a straight line, so chests behind walls are skipped. Radius
  is capped at 16 because the search visits every open block in range.
- Quick stack never force-loads chunks.
- Modded storage is supported through the block tag
  `stackstorage:quick_stack_targets` (any block whose block entity is a plain
  `Container`). It ships with `#c:chests` and the Iron Chests blocks, all optional,
  so the mod has no hard or soft code dependency on other mods. Players and modpack
  makers add more blocks with a datapack.
