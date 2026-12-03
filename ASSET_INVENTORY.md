# Asset Inventory - Book of Dragons

## Overview
Complete inventory of all assets from the original NeoForge mod (version 1.4.2-1.21.1) that have been migrated to the Fabric port.

## Asset Counts
- **Total Assets**: 851 files
- **Total Data Files**: 272 files
- **Pack Meta**: 1 file

## Assets (assets/bookofdragons/)

### Animation Bindings (13 files)
FaunaEngine animation controller definitions:
- `animation_bindings/default.json` - Base dragon animation controller
- `animation_bindings/templates/dragon.json` - Dragon template
- `animation_bindings/templates/swim.json` - Swimming template
- `animation_bindings/deadly_nadder.json`
- `animation_bindings/gronckle.json`
- `animation_bindings/hideous_zippleback.json`
- `animation_bindings/hobgobbler.json`
- `animation_bindings/monstrous_nightmare.json`
- `animation_bindings/nightfury.json`
- `animation_bindings/skrill.json`
- `animation_bindings/speed_stinger.json`
- `animation_bindings/terrible_terror.json`
- `animation_bindings/whispering_death.json`

### Block States (14 files)
- `blockstates/placeable_gronckle_scales.json`
- `blockstates/placeable_hobgobbler_scales.json`
- `blockstates/placeable_nadder_scales.json`
- `blockstates/placeable_nightfury_scales.json`
- `blockstates/placeable_nightmare_scales.json`
- `blockstates/placeable_skrill_scales.json`
- `blockstates/placeable_speedstinger_scales.json`
- `blockstates/placeable_terribleterror_scales.json`
- `blockstates/placeable_whisperingdeath_scales.json`
- `blockstates/placeable_zippleback_scales.json`
- `blockstates/roost_controller.json`
- `blockstates/viking_anvil.json`

### Models - Blocks (50 files)
Scale blocks (4 variants each for 10 dragon types = 40):
- `models/block/placeable_*_scales_1.json` through `_4.json` (10 types × 4 = 40)

Other block models:
- `models/block/roost_controller.json`
- `models/block/scalebed_1.json` through `_4.json` (4 variants)
- `models/block/viking_anvil.json`

### Models - Items (30 files)
- `models/item/advancement_icon.json`
- `models/item/advancement_icon_everything_we_know.json`
- `models/item/advancement_icon_position_four.json`
- `models/item/ball_plush.json`
- `models/item/barrens_roost_map.json`
- `models/item/book_of_dragons.json`
- `models/item/cave_roost_map.json`
- `models/item/cliff_roost_map.json`
- `models/item/deadlynadder_scales.json`
- `models/item/deadlynadder_spawn_egg.json`
- `models/item/fish_plush.json`
- `models/item/flaming_drool.json` (attack)
- `models/item/glade_roost_map.json`
- `models/item/gronckle_scales.json`
- `models/item/gronckle_spawn_egg.json`
- `models/item/hideouszippleback_scales.json`
- `models/item/hobgobbler_scales.json`
- `models/item/monstrousnightmare_scales.json`
- `models/item/nightfury_scales.json`
- `models/item/nightfury_spawn_egg.json`
- `models/item/nightmare_plush.json`
- `models/item/paintball.json`
- `models/item/placeable_nightfury_scales.json`
- `models/item/rattlestaff_3d.json`
- `models/item/skrill_scales.json`
- `models/item/speed_stinger_scales.json`
- `models/item/terrible_terror_scales.json`
- `models/item/terror_plush_red.json`
- `models/item/viking_anvil.json`
- `models/item/wetland_roost_map.json`
- `models/item/whisperingdeath_scales.json`
- `models/item/zippleback_scales.json`

### Geo Models (2 files)
- `geo/player.geo.json`
- `models/item/rattlestaff_3d.geo.json`

### Textures (estimated 300+ files)
- Dragon textures (body, wings, eyes, patterns)
- Scale textures
- Item textures
- GUI textures
- Particle textures
- Font textures
- Book textures

### Fonts (3 files)
- `font/CREDITS.txt`
- `font/hand_monogram.json`
- `font/hand_monogram_italic.json`

### Book Data (3 files)
- `book/habitats.json`
- `book/rider_manual.json`
- `book_layout.json`

### Sounds (60+ files)
- Dragon vocalizations (idle, roar, hurt, death, curious, etc.)
- Wing flap sounds (small, medium, large)
- Attack sounds (fire, lightning, gas, etc.)
- Plush sounds
- Whistle sound
- Rattlestaff sound

### Languages (7 files)
- `lang/en_us.json` (73 KB - primary)
- `lang/pt_br.json` (73 KB)
- `lang/de_de.json` (17 KB)
- `lang/fr_fr.json` (18 KB)
- `lang/pl_pl.json` (25 KB)
- `lang/ru_ru.json` (34 KB)
- `lang/sch_de.json` (17 KB)

## Data (data/bookofdragons/)

### Advancements (27 files)
Root and progression:
- `advancement/root.json`
- `advancement/dragon_tamer.json`
- `advancement/dragon_rider.json`
- `advancement/dragon_master.json`
- `advancement/class_collector.json`
- `advancement/every_dragon_we_know_of.json`
- `advancement/everything_we_know.json`
- `advancement/first_plush.json`
- `advancement/hide_and_pray.json`
- `advancement/i_alone_control.json`
- `advancement/kill_on_sight.json`
- `advancement/lightning_and_death.json`
- `advancement/meet_hooligan.json`
- `advancement/nice_and_slow.json`
- `advancement/not_so_fireproof.json`
- `advancement/plush_collector.json`
- `advancement/position_four.json`
- `advancement/recipes/*.json` (10 recipe advancements)
- `advancement/roost_discoverer.json`
- `advancement/scale_collector.json`
- `advancement/soul_of_a_dragon.json`
- `advancement/sworn_you_had_teeth.json`
- `advancement/trail_tracker.json`
- `advancement/true_bond.json`
- `advancement/we_have_dragons.json`
- `advancement/bad_omen.json`

### Attacks (10 files)
- `attacks/flaming_drool.json`
- `attacks/fury_bolt.json`
- `attacks/gas_breath.json`
- `attacks/gas_ignition.json`
- `attacks/lightning_beam.json`
- `attacks/magmaball.json`
- `attacks/precise_beam.json`
- `attacks/standard_flame.json`
- `attacks/terror_flame.json`
- `attacks/wd_rings.json`
- `attacks/whispering_fire.json`

### Fauna Data (60+ files)
- `fauna/genetics/*.json` (10 dragon types + template)
- `fauna/grip.json`
- `fauna/melee/*.json` (11 melee attacks)
- `fauna/mind.json`
- `fauna/physics.json`
- `fauna/sounds/*.json` (10 dragon types)
- `fauna/species/*.json` (10 dragon types + template)
- `fauna/variants/albino_fury.json`
- `fauna/wounds/*.json` (10 dragon types)

### Loot Tables (23 files)
- `loot_table/blocks/placeable_*_scales.json` (10 types)
- `loot_table/blocks/roost_controller.json`
- `loot_table/blocks/viking_anvil.json`
- `loot_table/chests/*.json` (5 chest types)
- `loot_table/entities/*.json` (10 dragon types)

### Paint (2 files)
- `paint/paint.json`
- `paint/glow_paint.json`

### Plush (5 files)
- `plush/fury_plush.json`
- `plush/nightmare_plush.json`
- `plush/skrill_plush.json`
- `plush/speedstinger_plush.json`
- `plush/terror_plush.json`

### Recipes (50 files)
- Plush recipes (10)
- Paintball recipes (32 - 16 regular + 16 glow)
- Viking anvil
- Roost controller
- Dragon whistle
- Rattlestaff
- Fireproof scalemail

### Spawn (11 files)
- `spawn/*.json` (10 dragon types)
- `spawn_settings.json`

### Structures (17 files)
- `structure/boulder_roost*.nbt` (3)
- `structure/mystery_burrow*.nbt` (4)
- `structure/stoker_den*.nbt` (5)
- `structure/strike_roost*.nbt` (4)
- `structure/tracker_nest*.nbt` (4)
- `structure/viking_smithy.nbt`

### Tags (40+ files)
- Entity type tags (5)
- Item tags (3)
- Worldgen biome tags (18)
- Worldgen structure tags (6)
- Point of interest tags (1)

### World Generation (30+ files)
- Processor lists (7)
- Structure sets (5)
- Template pools (6)
- Structures (5)

### Minecraft Tags (6 files)
- Block tags (1)
- Item tags (1)
- POI tags (1)
- Village template pools (3)

## Status
All assets have been copied to the Fabric project structure:
- `src/main/resources/assets/bookofdragons/` - All 851 asset files
- `src/main/resources/data/bookofdragons/` - All 272 data files
- `src/main/resources/data/minecraft/` - 6 Minecraft tag files
- `src/main/resources/pack.mcmeta` - Pack metadata

## Notes
- Animation bindings require FaunaEngine or compatible animation library
- Fauna data (species, genetics, sounds, wounds) requires FaunaEngine
- Models are in vanilla JSON format (compatible)
- Textures are standard PNG format
- Sounds are standard OGG format
- NBT structure files are compatible