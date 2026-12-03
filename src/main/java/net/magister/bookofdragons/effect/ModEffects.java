package net.magister.bookofdragons.effect;

import net.magister.bookofdragons.platform.registry.Registrar;
import net.magister.bookofdragons.platform.registry.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.registry.Registries;
import net.minecraft.entity.effect.StatusEffect;

public final class ModEffects {
    public static final Registrar<StatusEffect> MOB_EFFECTS = Services.getInstance().registries().create(Registries.MOB_EFFECT, "bookofdragons");
    public static final RegistryEntry<StatusEffect> PARALYSIS = MOB_EFFECTS.register("paralysis", ParalysisEffect::new);

    private ModEffects() {
    }

    public static void register() {
    }
}