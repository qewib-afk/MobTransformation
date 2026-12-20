# Mob Transformation — NeoForge 26.2

## Controls
- **V** — open the mob selection menu.
- **R** — return to human form.
- **G** — use the selected form's special ability.

## Current implementation
The selection screen offers zombie, skeleton, spider, wolf, cow, creeper, enderman, bat and warden. The selected form is stored server-side.

Implemented ability actions:
- **Creeper:** short-radius explosion which does not destroy blocks; the player also takes recoil damage.
- **Warden:** directional sonic-boom attack with the Warden damage type, sound and sonic-boom particle.
- **Enderman:** short random teleport.
- **Wolf:** temporary speed boost.
- **Zombie:** instant self-heal.
- **Bat:** slow falling.
- **Spider:** slows nearby visible living targets.
- **Cow:** restores hunger and a little health.
- **Skeleton:** short-range piercing hit along the player's aim.

Some passive traits are also present (zombie regeneration, spider wall-climb assist and bat fall control).

## Important status
The actual player-to-mob model replacement, mob-specific animation, accurate hitboxes/eye height, and full vanilla mob AI are **not implemented yet**. The abilities above are gameplay effects, not proof that the player is rendered as that mob. This project is still under development and the JAR must be validated by GitHub Actions before it should be installed.

## Build
Pushes to `main` trigger the GitHub Actions build workflow. The JAR is uploaded as a workflow artifact if compilation succeeds.
