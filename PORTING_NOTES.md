# Porting Notes - Book of Dragons NeoForge to Fabric

## Overview
This document details the porting process from NeoForge (with Fauna Engine) to Fabric for the Book of Dragons mod, including GeckoLib integration and FaunaEngine feature restoration.

## Current Status: Restoration Phase

### Completed Stages
1. ✅ Project structure setup (Gradle, Fabric Loom, metadata)
2. ✅ Asset migration (851 assets, 272 data files)
3. ✅ Basic entity/item/block registration
4. ✅ GeckoLib integration (animation framework)
5. ✅ Animation controllers and definitions
6. ✅ GeoJSON model files for all 10 dragon types
7. ✅ Component system (inventory, taming, feeding, shearing, painting, registry, riding)
8. ✅ Locomotion system (walk, run, fly, swim, sit)
9. ✅ AI behavior system (taming, following, sitting, roaming, attacking, feeding, flying)
10. ✅ Animation state integration (locomotion → animation mapping)
11. ✅ Dynamic texture system
12. ✅ Genetics component with NBT persistence
13. ✅ Arm pose system (including RATTLE_STAFF)

### In Progress / Remaining
- [ ] Full FaunaEngine behavior tree port
- [ ] Complete taming ritual progression
- [ ] Complete riding system with camera controls
- [ ] Complete command system (follow, stay, sit, roam)
- [ ] Genetics inheritance and breeding
- [ ] Dynamic texture generation pipeline
- [ ] Painting and shearing mechanics with visual feedback
- [ ] Full locomotion state transitions
- [ ] Component data synchronization (server ↔ client)
- [ ] All mixins for vanilla class modifications

## GeckoLib Integration

### Dependency
- `software.bernie.geckolib:geckolib-fabric-1.21.11:5.4.5`

### Animation Controllers
- `assets/bookofdragons/geckolib/animation_controllers/dragon.json` - Base dragon animation controller
- Contains all original animation states from animation_bindings/default.json

### Animation Files (10 dragon types)
- `nightfury.animation.json` - Complete animation set
- `deadlynadder.animation.json`
- `gronckle.animation.json`
- `hideous_zippleback.animation.json`
- `hobgobbler.animation.json`
- `monstrous_nightmare.animation.json`
- `skrill.animation.json`
- `speed_stinger.animation.json`
- `terrible_terror.animation.json`
- `whispering_death.animation.json`

### GeoJSON Models (10 dragon types)
- All models in `assets/bookofdragons/geckolib/models/`
- Preserve original bone hierarchies (worldbody, head, jaw, eyes, neck, wings, tail, legs)

## Component System

### Core Components
- `FaunaComponentRegistry` - Component registry for entities
- `TamingComponent` - Taming state, ownership, progress
- `InventoryComponent` - Dragon inventory (27 slots)
- `FeedingComponent` - Eating state and timers
- `RegistryComponent` - Dragon registry tracking
- `ShearingComponent` - Shearing cooldown
- `PaintComponent` - Paint color and persistence
- `RidingComponent` - Saddle, chest, ride state
- `LocomotionComponent` - Movement modes and state
- `AnimationStateComponent` - Animation state mapping
- `DragonAIComponent` - Behavior tree AI
- `GeneticsComponent` - Genetic data with NBT persistence
- `DynamicTextureComponent` - Dynamic texture management

### Component Lifecycle
- `onAdd()` - Called when component added
- `onRemove()` - Called when component removed
- `tick()` - Called each entity tick
- `onSync()` - Called for data synchronization

## AI System

### Behavior Tree
- Priority-based behavior selection
- First matching behavior wins
- Behaviors: Sitting, Taming, Attacking, Feeding, Following, Flying, Roaming

### Individual Behaviors
- `SittingBehavior` - Stay in place when sitting
- `TamingBehavior` - Tamed dragon behavior with owner recognition
- `AttackingBehavior` - Target selection and combat
- `FeedingBehavior` - Food consumption
- `FollowingBehavior` - Follow owner
- `FlyingBehavior` - Takeoff, landing, flight decisions
- `RoamingBehavior` - Random movement for wild dragons

## Technical Debt

### Missing from Original FaunaEngine
1. **Advanced AI** - Courtship, moods, behavior trees, taming rituals
2. **Animation System** - Rigged models, springs, chains, gaits (replaced by GeckoLib)
3. **Component System** - Full component architecture (partially restored)
4. **Genetics System** - Breeding, gene shuffling, inheritance (component created, logic pending)
5. **Dynamic Textures** - Runtime texture generation (component created, generation pending)
6. **Locomotion Transitions** - Flight/swim/walk transitions (component created, transitions pending)
7. **Data Synchronization** - SyncedDataSink (partially implemented via synced data)
8. **Chunk Tickets** - Forced chunk loading for whistle (not implemented)
9. **Arm Poses** - Custom arm pose enum (created, integration pending)
10. **Multi-part Entities** - Parts system (partially implemented)

## Build Configuration

```gradle
dependencies {
    minecraft "com.mojang:minecraft:1.21.11"
    mappings "net.fabricmc:yarn:1.21.11+build.1:v2"
    modImplementation "net.fabricmc:fabric-loader:0.19.5"
    modImplementation "net.fabricmc.fabric-api:fabric-api:0.116.0+1.21.11"
    modImplementation "software.bernie.geckolib:geckolib-fabric-1.21.11:5.4.5"
    modImplementation "me.shedaniel:cloth-config:15.0.129-1.21.11"
    implementation "com.google.code.gson:gson:2.11.0"
}
```

## Java Version
- Java 21 required