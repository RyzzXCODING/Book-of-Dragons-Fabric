package net.magister.bookofdragons.particle;

import net.magister.bookofdragons.platform.registry.Registrar;
import net.magister.bookofdragons.platform.registry.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.particles.ParticleType;
import net.minecraft.particles.SimpleParticleType;
import net.minecraft.registry.Registries;

public class ModParticles {
    public static final Registrar<ParticleType<?>> PARTICLE_TYPES = Services.getInstance().registries().create(Registries.PARTICLE_TYPE, "bookofdragons");
    public static final RegistryEntry<SimpleParticleType> NIGHTMARE_JACKET_FLAME = PARTICLE_TYPES.register("nightmare_jacket_flame", () -> new SimpleParticleType(false));

    public static void register() {
    }
}