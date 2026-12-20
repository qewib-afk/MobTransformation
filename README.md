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
A client-side disguise renderer now draws a distinct geometric silhouette for each of the nine forms, hides the normal player mesh, and applies basic head tracking and gait/wing/leg motion. These are custom approximation meshes, not exact vanilla model copies: per-mob UV layouts, full vanilla animation rigs, first-person arm replacement, accurate hitboxes/eye height, and full vanilla mob AI are still outstanding. The disguise selection is currently local-client state, so other players do not yet see synchronized transformations. This project is still under development and the JAR must be validated by a successful Minecraft 26.2 build before it should be installed.

## Build
Pushes trigger the GitHub Actions build workflow. The JAR is uploaded as a workflow artifact if compilation succeeds.


## Client-side disguise models (work in progress)

The client renderer now registers nine separate geometric disguise meshes (zombie, skeleton, spider, wolf, cow, creeper, enderman, bat, and Warden) and switches the visible mesh when a form is selected. The player base model is hidden while the disguise is active. The meshes currently use Minecraft's built-in mob texture resources with a shared provisional UV layout; they are custom silhouettes, not yet pixel-perfect copies of each vanilla mob model, and do not yet reproduce each mob's complete animation rig. The selected form is currently tracked locally for rendering, so remote-player disguise synchronization is still pending.

**Build status:** this rendering integration has not yet been confirmed by a successful Minecraft 26.2 build or in-game test. Do not treat the repository as a verified release until the GitHub Actions build passes and the models are tested in-game.


## Validation notes
The model renderer and animation changes have been committed, but GitHub Actions has not reported a run for these commits. Compilation and in-game behavior therefore remain unverified; this repository is not yet a tested release.
