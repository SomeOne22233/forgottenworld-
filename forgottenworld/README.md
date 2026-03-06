# 🕯️ Forgotten World — Fabric 1.21.x Horror Mod

> *"There are worlds that were loved once. You can tell."*

A deep-lore horror mod inspired by ARG Minecraft videos and the Wonder.Jar mod.
Every abandoned house tells a story. Not all of them want to be found.

---

## 🗂️ Project Structure

```
forgottenworld/
├── build.gradle
├── gradle.properties
└── src/main/
    ├── java/com/forgottenworld/mod/
    │   ├── ForgottenWorldMod.java          ← Main entrypoint
    │   ├── ForgottenWorldClient.java       ← Client entrypoint
    │   ├── block/
    │   │   ├── ForgottenBlocks.java        ← Block registry
    │   │   ├── ThresholdFrameBlock.java    ← Portal frame block
    │   │   └── ThresholdPortalBlock.java   ← Portal teleport block
    │   ├── item/
    │   │   ├── ForgottenItems.java         ← Item registry + creative tab
    │   │   ├── LoreBookItem.java           ← Readable lore tomes
    │   │   ├── JournalPageItem.java        ← Scattered lore scraps
    │   │   ├── WatchersEyeItem.java        ← Cursed artifact (see entities)
    │   │   ├── LostCompassItem.java        ← Points to forgotten structures
    │   │   ├── EchoFragmentItem.java       ← Plays ambient horror sounds
    │   │   └── VoidLighterItem.java        ← Activates the Threshold portal
    │   ├── entity/
    │   │   ├── ForgottenEntities.java      ← Entity registry
    │   │   ├── WatcherEntity.java          ← Freezes when looked at
    │   │   ├── WatcherStareGoal.java       ← AI goal for staring
    │   │   └── RemnantEntity.java          ← Ghost of the forgotten player
    │   ├── lore/
    │   │   └── LoreBooks.java             ← All 5 chapters of lore text
    │   ├── dimension/
    │   │   └── ForgottenDimension.java    ← Dimension key registration
    │   ├── world/
    │   │   └── ForgottenFeatures.java     ← Structure spawning in overworld
    │   ├── events/
    │   │   └── AmbientSoundEvent.java     ← Random horror sound playback
    │   ├── sound/
    │   │   └── ForgottenSounds.java       ← Sound event registry
    │   └── mixin/
    │       └── ClientMixin.java           ← Nausea effect near Watcher
    └── resources/
        ├── fabric.mod.json
        ├── forgottenworld.mixins.json
        ├── assets/forgottenworld/
        │   ├── lang/en_us.json            ← All display text
        │   ├── sounds.json                ← Sound event definitions
        │   └── textures/                  ← ADD YOUR TEXTURES HERE
        └── data/forgottenworld/
            ├── dimension_type/forgotten_world.json
            └── dimension/forgotten_world.json
```

---

## 🎮 Content Overview

### 🧱 Blocks
| Block | Description |
|-------|-------------|
| Forgotten Stone | Aged, corrupted stone used in abandoned structures |
| Forgotten Wood | Rotting wood planks from old builds |
| Void Moss | Dark moss that spreads in forgotten places |
| Echo Glass | Translucent glass that seems to show reflections of the past |
| Etched Stone | Glowing stone with writing carved into it |
| Threshold Frame | The frame of the portal to the Forgotten dimension |
| Threshold Portal | The active portal — light with a Void Lighter |

### ⚗️ Items & Artifacts
| Item | Description |
|------|-------------|
| Void Shard | Core crafting material, dropped by Remnants |
| Void Lighter | Activates the Threshold portal (8 uses) |
| **The Watcher's Eye** | Cursed artifact — reveals all nearby entities through walls. Also reveals *you*. |
| **Lost Compass** | Points toward the nearest abandoned structure |
| **Echo Fragment** | Plays back a random ambient horror sound when used |
| Lore Tomes I-V | Five readable books containing the full story |
| Journal Pages | Scattered scraps found in structures, each with a fragment of story |

### 👁️ Entities
#### The Watcher
- Tall, dark figure that **freezes completely when you look directly at it**
- Moves only when outside your field of view
- After 3 seconds of being stared at, it **attacks**
- Drops: Echo Fragments, rarely The Watcher's Eye
- Causes nausea when within 10 blocks

#### The Remnant
- Translucent figure that **wanders the paths of the old player**
- Passive unless you attack it or open chests near it
- When provoked, alerts all nearby Remnants simultaneously
- Drops: Void Shards, rarely a random Lore Tome

### 📖 The Lore (5 Chapters)
The story of **THE REMAINDER** — not a monster, not a god. It's everything a dead world
becomes when its player never returns. Grief, rot, and memory given shape.

| Book | Author | Summary |
|------|--------|---------|
| Chapter I: On Forgotten Places | Unknown | A researcher's first observations of abandoned worlds |
| Chapter II: The First Cartographer | A.W. | The account of someone who mapped a forgotten world and returned |
| Chapter III: Notes on The Remainder | Dr. E. Holt | Scientific classification of the entity — ending with their final entry |
| Chapter IV: The Last Session | [corrupted] | A player's own notes, damaged, describing their return to their world |
| Chapter V: What Remains | The Remainder | Written **by the entity itself** — the final, devastating lore reveal |

### 🌑 The Forgotten Dimension
- Permanently dark, fixed time of night
- Flat terrain of Forgotten Stone and Void Moss
- No beds work. No anchors work.
- The Watcher spawns frequently here
- Entered via the **Threshold** — a 4x5 frame of Threshold Frame blocks, lit with a Void Lighter

---

## 🔧 Setup Instructions

### Prerequisites
- Java JDK 21
- IntelliJ IDEA (recommended) or Eclipse
- Fabric MDK for 1.21.1: https://fabricmc.net/develop/

### Steps
1. Download the Fabric MDK and extract it
2. Copy all files from this project into the MDK folder (overwrite)
3. Open the folder in IntelliJ IDEA as a Gradle project
4. Run `./gradlew genSources` to generate Minecraft sources
5. Run `./gradlew runClient` to test

### What You Still Need to Add
- **Textures** for all blocks, items, and entities (in `assets/forgottenworld/textures/`)
- **Models** for blocks and items (in `assets/forgottenworld/models/`)
- **Sound files** (OGG format) matching the paths in `sounds.json`
- **Structure NBT files** for the forgotten houses
- **Loot tables** for structure chests

---

## 🎨 Recommended Art Direction
- **Color palette**: Desaturated grays, dark teals, faded browns, pale purple for void effects
- **The Watcher**: Tall, featureless black humanoid. No face. Just depth.
- **The Remnant**: Semi-transparent player model with inverted colors and a soft glow
- **Forgotten structures**: Ordinary Minecraft houses but *slightly wrong* — doors facing odd directions, 
  windows too small, chests placed where you wouldn't

---

## 📜 Lore Quick Reference

> *"It wore the shape of the world itself. The shape of everything Mira had ever built, 
> compressed into a form that moved. And it looked at me the way a dog looks at a 
> stranger in its owner's house."* — A.W., The First Cartographer

> *"Don't let it see your face. Don't build anything. It will think you're me."*
> — Chapter IV, The Last Session

> *"I do not understand where they went. I cannot follow."*
> — Chapter V, The Remainder

---

## 🎭 NeonGamin's Secret Troll Commands

These commands are **locked to the username `NeonGamin`** only. Anyone else who tries them gets denied.

All commands use the `/fw` prefix:

| Command | What it does |
|---------|-------------|
| `/fw list` | Shows all available troll commands |
| `/fw watcher <msg>` | Broadcasts a message in chat as **THE WATCHER** in black/dark text |
| `/fw remnant <msg>` | Broadcasts a message in chat as a **REMNANT** in purple/italic |
| `/fw remainder <msg>` | Speaks as **THE REMAINDER** — the true entity. Most unnerving. |
| `/fw system <msg>` | Sends a red `[SYSTEM]` message that looks like a game error |
| `/fw broadcast <msg>` | Sends a completely anonymous raw message to everyone |
| `/fw whisper <player> <msg>` | Sends a private `[something whispers]` message only that player sees |
| `/fw scare <player>` | Gives them Darkness + Nausea + plays a distant scream sound + sends `[something noticed you]` |
| `/fw spawnwatcher <player>` | Spawns a Watcher **directly on** a player and sets it to target them |
| `/fw spawnremnant <player>` | Spawns a Remnant right behind a player |
| `/fw blackout <player>` | 10 seconds of max Blindness + Darkness + Slowness + static sound |
| `/fw freeze <player> <seconds>` | Freezes a player completely in place (1-30 seconds) + sends `[you cannot move]` |

### Example Troll Scenario
1. Wait until a friend is exploring alone at night
2. `/fw whisper Steve "I remember when you used to come here every day."`
3. Wait 10 seconds
4. `/fw watcher I have been watching you, Steve.`
5. `/fw spawnwatcher Steve`
6. `/fw blackout Steve`
7. Sit back and enjoy

---


- [ ] Structure generation with custom NBT houses (Wonder.Jar style)
- [ ] The Remainder as a true boss encounter — the final form
- [ ] Corrupted biome that spreads around forgotten structures over time
- [ ] Advancement tree with secret lore unlocks
- [ ] Config file for spawn rates and horror intensity
- [ ] A secret 6th book, only obtainable by completing specific lore steps in order
