package net.magister.bookofdragons.worldgen;

import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

public class ModStructureProcessors {
    public static final Registrar<StructureProcessorType<?>> PROCESSORS = Services.getInstance().registries().create(Registries.STRUCTURE_PROCESSOR, "bookofdragons");
    public static final RegistryEntry<StructureProcessorType<DragonSpawnProcessor>> DRAGON_SPAWN = PROCESSORS.register("dragon_spawn", () -> () -> DragonSpawnProcessor.CODEC);

    public static void register() {
    }
}