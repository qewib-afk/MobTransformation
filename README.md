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


## Client-side disguise models (work in progress)

The client renderer now registers nine separate geometric disguise meshes (zombie, skeleton, spider, wolf, cow, creeper, enderman, bat, and Warden) and switches the visible mesh when a form is selected. The player base model is hidden while the disguise is active. The meshes currently use Minecraft's built-in mob texture resources with a shared provisional UV layout; they are custom silhouettes, not yet pixel-perfect copies of each vanilla mob model, and do not yet reproduce each mob's complete animation rig. The selected form is currently tracked locally for rendering, so remote-player disguise synchronization is still pending.

**Build status:** this rendering integration has not yet been confirmed by a successful Minecraft 26.2 build or in-game test. Do not treat the repository as a verified release until the GitHub Actions build passes and the models are tested in-game.
