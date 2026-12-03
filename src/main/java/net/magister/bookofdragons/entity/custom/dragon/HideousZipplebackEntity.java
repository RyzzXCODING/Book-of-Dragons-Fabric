package net.magister.bookofdragons.entity.custom.dragon;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.FaunaComponentRegistry;
import net.magister.bookofdragons.entity.data.DragonType;
import net.magister.bookofdragons.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HideousZipplebackEntity extends DragonBase {
    public HideousZipplebackEntity(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder setAttributes() {
        return createAttributes();
    }

    @Override
    protected void registerComponents() {
    }

    @Override
    protected void registerJawsAndBreath(FaunaComponentRegistry registry) {
    }

    @Override
    public DragonType getDragonType() {
        return DragonType.HIDEOUS_ZIPPLEBACK;
    }

    @Override
    public ItemStack getScaleItem() {
        return new ItemStack(ModItems.ZIPPLEBACK_SCALES.get());
    }
}