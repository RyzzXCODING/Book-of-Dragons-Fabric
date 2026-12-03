package net.magister.bookofdragons.advancement;

import net.magister.bookofdragons.platform.registry.Registrar;
import net.magister.bookofdragons.platform.registry.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.registry.Registries;

public class ModAdvancementTriggers {
    public static final Registrar<CriterionTrigger<?>> TRIGGERS = Services.getInstance().registries().create(Registries.TRIGGER_TYPE, "bookofdragons");
    public static final RegistryEntry<DragonTrigger> DRAGON = TRIGGERS.register("dragon", () -> new DragonTrigger());

    public static void bind() {
    }

    public static void register() {
        DragonMilestones.init();
    }
}