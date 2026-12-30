# Fun Aether Mod TODO
**Version:** 1.0.0  

---

## Current Development Notes

- None

---

# 1. Bug Fixes & Reworks

## Bug Fixes

- [x] Add return portals in SD1-CA.
- [x] Fix fake player names and rework their behavior.
- [x] Fix Fake so that he floats.

## Entity Reworks

- [x] Rework selected sounds.
- real_ambient
- real_glitch

- [ ] Rework selected entity textures.
- [x] Restore Poorboy's old player skin for his texture.
- [x] Rework Poorboy's behavior:
  - Float while idle.
  - Fly upward when a player gets within 15 blocks.
  - Despawn after ascending.
  - Retain his sounds.

## Gameplay Reworks

- [ ] Restore the old 1.4.2 interface, textures, sounds, and version display in the corner.
- [ ] Give players reasons to revisit dimensions.
- [ ] make back ground music for these dimensions
    - [x] aether
    - [ ] purgatory
    - [ ] haven
    - [x] subsequence
    - [x] sd1-ca
    - [ ] SD2-FALSE — True, but evil.
    - [ ] SD3-HELL — Haven, but evil.
    - [x] SD4-PAST — Wasteland version of Purgatory.
    - [ ] True.
    - [ ] If Only We Were There.
    - [ ] 202020202020202020202020.
    - [x] space.column.
    - [x] space.jupiter.
    - [x] space.EHXR1.
    - [x] Chapel.
    - [ ] Falsesafehouse.
    - [ ] I Wish He Was Here.
    - [ ] Reality.
    - [ ] him_1.
    - [ ] him_2.
    - [ ] him_3.


---

# 2. Structure Generation

## Existing Structures

- [x] Add the house, tower, and spawn structures to the structure-loading system.
  - Exactly one of each structure must generate within 150 chunks of spawn in all directions.
  - No structure may generate within 20 chunks of spawn.
  - Structures must be at least 10 chunks apart.

## New Structures

- [ ] Add new Aether structures to the structure-loading system.
  - Use the same generation rules as the house, tower, and spawn structures.
- [ ] Add a lore structure in the Aether.
- [x] xXkixkerXx.
- [ ] xXcreateXx.
- [ ] xXtrixxXx.
- [x] Xeno1231232.
- [x] xXfakeshadowXx.
- [x] myhome.
- [ ] xXxHO11OWxXx.
- [ ] xXrealizationXx.
- [ ] xXchickeneaterXx.
- [ ] x_xcogntiox_x.
- [ ] logcenter.
- [ ] findmeinhim_1.
- [ ] aether_1. 
- [ ] 20_20.
- [ ] ALTER — Chapel entrance.
- [x] HELL — island for HELL dimension

---

# 3. Dimensions

- [ ] SD2-FALSE — True, but evil.
- [x] SD3-HELL — Haven, but evil.
- [ ] SD4-PAST — Wasteland version of Purgatory.
- [ ] True.
- [ ] If Only We Were There.
- [ ] 202020202020202020202020.
- [ ] space.column.
- [ ] space.ocean.
- [ ] space.fungi.
- [ ] Chapel.
- [ ] Falsesafehouse.
- [ ] I Wish He Was Here.
- [ ] Reality.
- [ ] him_1.
- [ ] him_2.
- [ ] him_3.

---

# 4. Entities

- [ ] Unknown.
- [x] Remember.
- [ ] Realize.
- [x] Hollow.
- [ ] Creator.
- [x] Gluttony.
- [ ] Nova.
- [ ] Cognitive.
- [ ] Real Stalk variant.
- [ ] Entity 2020 — Phases 1, 2, and 3.

---

# 5. Anomalies & Sub-Anomalies

- [ ] ifhewashere.
- [ ] anomaly_222.
- [ ] anomaly_223.
- [ ] anomaly_126.
- [ ] he.
- [ ] false.
- [x] corrupt.
- [x] sub_anomaly_spore.
- [x] Sub-anomaly TheCore.
  - Technically a structure, but considered a sub-anomaly because it acts as Entity 2020's heart.
  - Will have a dedicated dimension where it spawns, most likely space.column.
- [ ] Mourner.
  - [ ] Player approaches Mourner.
  - [ ] Mourner stares at the player.
  - [ ] Randomly select one of three outcomes:
    - [ ] **Outcome 1 — Game Freeze:** 33% chance to freeze Minecraft and crash/close the game.
    - [ ] **Outcome 2 — Despawn:** 33% chance to do nothing and despawn.
    - [ ] **Outcome 3 — Chase:** 33% chance to chase the player, display a hollowed-out Steve face with the text "Beautiful, isn't he?", then crash/close Minecraft.
  - [ ] Implement controlled game freezing and shutdown behavior.
  - [ ] Ensure the face and message display before the game closes.
---

# 6. Lore

## Entities & Anomalies

- [ ] Unknown.
- [ ] Remember.
- [ ] Realize.
- [x] Hollow.
- [ ] Creator.
- [x] Gluttony.
- [ ] Nova.
- [ ] Cognitive.
- [ ] ifhewashere.
- [ ] anomaly_222.
- [ ] anomaly_223.
- [ ] anomaly_126.
- [ ] he.
- [ ] false.
- [ ] corrupt.
- [x] Spore.
- [ ] Sub-anomaly TheCore.

## Dimensions & Locations

- [ ] SD2-FALSE — True, but evil.
- [ ] SD3-HELL — Haven, but evil.
- [ ] SD4-PAST — Wasteland version of Purgatory.
- [ ] True.
- [ ] If Only We Were There.
- [ ] 202020202020202020202020.
- [x] Chapel.
- [ ] Falsesafehouse.
- [ ] I Wish He Was Here.
- [ ] Reality.
- [ ] him_1.
- [ ] him_2.
- [ ] him_3.

---

# 7. Gameplay & Technical Features

## Portals

- [x] Add return portals in SD1-CA.
- [ ] Make return portals generate randomly.
- [ ] make it so that when you jumb into the void in the aether it teleports you to sd1-ca

## Entity Spawner

- [x] Prevent the entity spawner from spawning entities before Day 2.
- [x] Add a config option to slow down or speed up entity spawning.
- [ ] make every entity have their own chance instead of a global 30% aggressive world modes will raise these chances by 15%

## Technical Features

- [ ] Chunk Remover entity.
- [ ] SoundEvent entity.
- [ ] File Creation Event.
  - Creates `.txt` files containing hidden links to ARG episodes, images, and general videos.

  # 8. CONFIG
  - [ ] anti `.txt` file creation
  - [x] slow down or speed up the rate of entity spawner
  - [x] when player starts a new world ask the player if they want "aggressive mode (faster entity spawning and events) good for single video playthroughs" or "ARG mode (intended pace) good for a series or anyone who just wants slow burn" 
  - [ ] each entity has a configurable chance in the config

---

# 9. Events & Sound Events

## Entity Spawn Sound Events

- [x] Random Entity 2020 countdown.
  - If the player does not leave the game, an Entity 2020 attack spawns nearby.
- [x] Random creepy sound.
  - When an entity is about to spawn, one of the following sounds plays:
    - `player.breath`
    - `fake.breath.try`
    - `real.flesh.settling`
    - `2020.glitch`

- [x] Random slowed down minecraft music event
at random a dedicated entity called soundentity (its the same as entity spawner) will play a minecraft song from 1.4.2 but slowed down
- [x]
 • Minecraft (Calm 1)
• Clark (Calm 2)
• Sweden (Calm 3)
• Subwoofer Lullaby (Hal 1)
• Living Mice (Hal 2)
• Haggstrom (Hal 3)
• Danny (Hal 4)
• Key (Nuance 1)
• Oxygène (Nuance 2)
• Dry Hands (Piano 1)
• Wet Hands (Piano 2)
• Mice on Venus (Piano 3)

---

# 10. Entity 2020 Boss Fight

## Phase 1

- [ ] Spawn spores around Entity 2020.
- [ ] Occasionally trap the player in obsidian.

## Phase 2

- [ ] Spawn more spores.
- [ ] Attempt to suffocate the player when they look at Entity 2020 for too long.

## Phase 3

- [ ] Despawn surrounding entities.
- [ ] Attack the player directly.
- [ ] Deal 15 hearts of damage per hit and apply knockback.

---

# 11. Small Features

## Random Kicks

- [ ] `err.kicked.2020`
- [ ] `err.kicked.impure`
- [ ] `err.kicked.youmustnotbehere

# MUSIC DISCS
- [ ] kedo cell log num1 (entity 2020 study 1)
- [ ] kedo cell log num2 ()
- [ ] kedo cell log num3 ()
- [ ] kedo cell log num4 ()

## Honorable Mentions

- [ ] Entity from wl.j — summonable only through commands.
- [ ] Integrity — summonable only through commands.

---

# 12. Easter Eggs

- [ ] Entity 4747 (Trump).
- [ ] That Thing.
- [ ] Giant Alex.

---

# 13. ARG — Act I

## Production

- [ ] Actors for all players.
- [x] Episode 1.
- [x] Episode 2.
- [ ] Episode 3.
- [ ] Episode 4.
- [ ] Episode 5.
- [ ] Episode 6.
- [ ] Episode 7.
- [ ] Episode 8.
- [ ] Episode 9.
- [ ] Episode 10.

---

# 14. ARG — Act II

## Production

- [ ] Actors for all players.
- [ ] Episode 1.
- [ ] Episode 2.
- [ ] Episode 3.
- [ ] Episode 4.
- [ ] Episode 5.
- [ ] Episode 6.
- [ ] Episode 7.
- [ ] Episode 8.
- [ ] Episode 9.
- [ ] Episode 10.

---

# 15. ARG — Act III

## Production

- [ ] Actors for all players.
- [ ] Episode 1.
- [ ] Episode 2.
- [ ] Episode 3.
- [ ] Episode 4.
- [ ] Episode 5.
- [ ] Episode 6.
- [ ] Episode 7.
- [ ] Episode 8.
- [ ] Episode 9.
- [ ] Episode 10.

---

# 16. Log Video Links

- [ ] ARG videos.
- [ ] `nirvana.mp20`

# 17. secrets
- [ ] link to the aether smp world (chest in the aether_1 structure)
- [ ] aether smp world uploaded to curseforge
- [ ] aether smp world.