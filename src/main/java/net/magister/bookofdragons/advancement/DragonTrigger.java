package net.magister.bookofdragons.advancement;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.world.ServerPlayer;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class DragonTrigger extends SimpleCriterionTrigger<DragonTrigger.TriggerInstance> {
    private static final String ANY = "any";

    @Override
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, String event, String species, String dragonClass) {
        this.trigger(player, instance -> instance.matches(event, species, dragonClass, Set.of()));
    }

    private static boolean matches(String wantEvent, String wantType, String wantClass, List<String> wantFood, String event, String species, String dragonClass, Set<String> loves) {
        if (!wantEvent.equals(event)) {
            return false;
        }
        if (!wantType.equals(ANY) && !wantType.equalsIgnoreCase(species)) {
            return false;
        }
        if (!wantFood.isEmpty()) {
            if (wantFood.stream().noneMatch(loves::contains)) {
                return false;
            }
        }
        return wantClass.equals(ANY) || wantClass.equalsIgnoreCase(dragonClass);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, String event, String dragonType, String dragonClass, List<String> favoriteFood) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            (App) EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player),
            (App) Codec.STRING.fieldOf("event").forGetter(TriggerInstance::event),
            (App) Codec.STRING.optionalFieldOf("dragon_type", ANY).forGetter(TriggerInstance::dragonType),
            (App) Codec.STRING.optionalFieldOf("dragon_class", ANY).forGetter(TriggerInstance::dragonClass),
            (App) Codec.STRING.listOf().optionalFieldOf("favorite_food", List.of()).forGetter(TriggerInstance::favoriteFood)
        ).apply((Applicative) instance, TriggerInstance::new));

        public boolean matches(String event, String species, String dragonClass, Set<String> loves) {
            return DragonTrigger.matches(this.event, this.dragonType, this.dragonClass, this.favoriteFood, event, species, dragonClass, loves);
        }
    }
}