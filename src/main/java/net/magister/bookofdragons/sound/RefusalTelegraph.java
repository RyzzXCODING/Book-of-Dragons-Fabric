package net.magister.bookofdragons.sound;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class RefusalTelegraph {
    public static void emit(DragonBase dragon) {
        dragon.level().playSound(null, dragon, SoundEvents.VILLAGER_NO, SoundSource.NEUTRAL, 1.0f, 1.0f);
    }
}