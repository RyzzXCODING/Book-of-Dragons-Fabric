# Book of Dragons - Fabric Port

A Dreamworks Dragons/How to Train Your Dragon themed mod that introduces dragons from the movies and shows that you can tame and interact with.

## Original Mod
- **Author**: MrMagister
- **Original Loader**: NeoForge
- **Original Version**: 1.4.2-1.21.1
- **Dependencies**: Fauna Engine (faunaengine 1.3+)

## Fabric Port
- **Port Author**: Alpoyy
- **Target Loader**: Fabric Loader 0.19.5
- **Target Minecraft**: 1.21.11
- **Fabric API**: 0.116.0+

## Features Preserved
- 10 dragon species (Nightfury, Deadlynadder, Gronckle, Monstrousnightmare, Hideouszippleback, Skrill, Whisperingdeath, Terribleterror, Hobgobbler, Speedstinger)
- Complex taming and bonding system
- Dragon riding with custom camera effects
- Dragon inventory and equipment (saddles, chests)
- Dragon painting and shearing
- Genetics and breeding system
- Custom animations (via Fauna Engine animation bindings)
- Custom sounds and particles
- Roost structures and Viking Anvil
- Plush toy entities
- Discovery book with dragon tracking
- Rattlestaff for dragon commands
- Dragon whistle for summoning
- Hooligan Drifter wandering trader
- Advancements and recipes

## Architecture
The port replaces the NeoForge/FaunaEngine platform abstraction with a Fabric-compatible implementation:

- `ServicesFabric` - Replaces FaunaEngine's `Services` for registry, networking, and platform abstraction
- `RegistrarFabric` / `RegistryEntryFabric` - Replaces FaunaEngine's `Registrar` / `RegEntry`
- `CommonEvents` - Replaces FaunaEngine's event system using Fabric's event APIs
- Fabric networking via `ServerPlayNetworking` replaces FaunaEngine's networking
- Fabric resource reload listeners replace FaunaEngine's `SimpleJsonResourceReloadListener`

## Building
```bash
./gradlew build
```

## License
All Rights Reserved - Original mod by MrMagister, Fabric port by Alpoyy