# Dependencies - Book of Dragons Fabric Port

## Required Dependencies

### Fabric Loader
- **fabric-loader**: 0.19.5
- **fabric-api**: 0.116.0+1.21.11

### Minecraft
- **minecraft**: 1.21.11
- **yarn mappings**: 1.21.11+build.1

### Configuration
- **cloth-config**: 15.0.129-1.21.11

### JSON Processing
- **gson**: 2.11.0

## Original Dependencies (NeoForge)

### Required
- **neoforge**: 21.1+ (NeoForge mod loader)
- **minecraft**: 1.21.1
- **faunaengine**: 1.3+ (Fauna Engine - creature framework)

### Fauna Engine Provides
The original mod heavily depends on Fauna Engine for:
- `liberanimalium` - Core creature framework
  - `FaunaBase` - Base entity class
  - `FaunaComponentRegistry` - Component system
  - `FaunaMind` - AI system
  - `FaunaRenderer` - Rendering system
  - `FaunaProfile` - Entity profiles
  - `SpeciesGameplayProfile` - Species data
  - `LocomotionMode` - Movement modes
  - Animation system (rigs, springs, chains)
  - Courtship/taming behavior
  - Genetics system
  - Networking layer
  - Platform abstraction (`Services`, `Registrar`, `RegEntry`)
  - Event system (`CommonEvents`)
  - Resource reload listeners
  - Data synchronization (`SyncedDataSink`)

## Fabric Replacements

| Original (FaunaEngine/NeoForge) | Fabric Replacement |
|--------------------------------|-------------------|
| `Services` | `ServicesFabric` |
| `Registrar` | `RegistrarFabric` |
| `RegEntry` | `RegistryEntryFabric` |
| `Channel` (networking) | `ServerPlayNetworking` |
| `CommonEvents` | `CommonEvents` (custom) + Fabric events |
| `SimpleJsonResourceReloadListener` | `SimpleSynchronousResourceReloadListener` |
| `@Mod` entry point | `ModInitializer` + `ClientModInitializer` |
| `IConfigSpec` (TOML) | Cloth Config |
| `FaunaBase` | `TamableAnimal` (simplified) |
| `FaunaComponentRegistry` | Custom component system |
| `FaunaMind` | Simplified AI |
| `FaunaRenderer` | `MobRenderer` |
| `FaunaProfile` | Simplified profiles |
| `SpeciesGameplayProfile` | Data-driven via JSON |
| Animation bindings | Preserved as JSON (need FaunaEngine/GeckoLib) |
| Arm poses | `HumanoidModel.ArmPose` enum extension |
| Access transformers | `accesswidener` |

## Missing from Fabric Port

The following FaunaEngine systems are NOT fully ported and would require additional work:

1. **Animation System** - Rigged models, springs, chains, gaits, transitions
2. **AI System** - Courtship, behavior trees, mood system, taming rituals
3. **Component System** - Inventory, taming, feeding, painting, shearing components
4. **Genetics System** - Breeding, gene shuffling, inheritance
5. **Dynamic Textures** - Runtime texture generation for painting
6. **Advanced Rendering** - RiggedRenderer, rig specifications, arm poses
7. **Locomotion** - Flight, swimming, walking transitions
8. **Data Synchronization** - SyncedDataSink, genotype synchronization
9. **Chunk Tickets** - Forced chunk loading for whistle summoning

## Recommended Approach for Full Parity

To achieve full feature parity, one of these approaches is needed:

### Option 1: Port FaunaEngine to Fabric
- Port the entire `liberanimalium` library to Fabric
- This would provide all systems natively
- Most faithful to original implementation

### Option 2: Replace with Fabric-Compatible Libraries
- **GeckoLib** for animations (requires rig conversion)
- **Custom AI** for courtship/taming behaviors
- **Fabric's component system** or **Fabric Transfers API** for components
- **Custom genetics implementation**
- **Fabric's rendering APIs** for dynamic textures

### Option 3: Hybrid Approach
- Port core FaunaEngine systems that are hard to replace (animation, AI)
- Use Fabric-native solutions for simpler systems (networking, config, registry)

## Build Configuration

```gradle
dependencies {
    minecraft "com.mojang:minecraft:1.21.11"
    mappings "net.fabricmc:yarn:1.21.11+build.1:v2"
    modImplementation "net.fabricmc:fabric-loader:0.19.5"
    modImplementation "net.fabricmc.fabric-api:fabric-api:0.116.0+1.21.11"
    modImplementation "me.shedaniel:cloth-config:15.0.129-1.21.11"
    implementation "com.google.code.gson:gson:2.11.0"
}
```

## Java Version
- **Java 21** required (Minecraft 1.21.11 requirement)