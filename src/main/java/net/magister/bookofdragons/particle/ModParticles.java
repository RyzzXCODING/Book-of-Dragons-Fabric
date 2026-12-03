package net.magister.bookofdragons.particle;

import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;

public class ModParticles {
    public static final Registrar<ParticleType<?>> PARTICLE_TYPES = Services.getInstance().registries().create(Registries.PARTICLE_TYPE, "bookofdragons");
    public static final RegistryEntry<SimpleParticleType> NIGHTMARE_JACKET_FLAME = PARTICLE_TYPES.register("nightmare_jacket_flame", () -> new SimpleParticleType(false));

    public static void register() {
    }
}