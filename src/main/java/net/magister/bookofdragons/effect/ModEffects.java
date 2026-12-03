package net.magister.bookofdragons.effect;

import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;

public final class ModEffects {
    public static final Registrar<MobEffect> MOB_EFFECTS = Services.getInstance().registries().create(Registries.MOB_EFFECT, "bookofdragons");
    public static final RegistryEntry<MobEffect> PARALYSIS = MOB_EFFECTS.register("paralysis", ParalysisEffect::new);

    private ModEffects() {
    }

    public static void register() {
    }
}