package net.magister.bookofdragons.client.gui.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.gui.GuiUtils;
import me.shedaniel.autoconfig.gui.registry.GuiRegistry;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.gui.entries.TextListEntry;
import net.magister.bookofdragons.config.ModClientConfig;
import net.magister.bookofdragons.config.ModCommonConfig;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DragonConfigScreen extends net.minecraft.client.gui.screens.Screen {
    private final Screen parent;

    public DragonConfigScreen(Screen parent) {
        super(Component.translatable("bookofdragons.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        ConfigBuilder builder = ConfigBuilder.create()
            .setParentScreen(parent)
            .setTitle(Component.translatable("bookofdragons.config.title"))
            .setSavingRunnable(() -> {
                AutoConfig.getConfigHolder(ModCommonConfig.CommonConfig.class).save();
                AutoConfig.getConfigHolder(ModClientConfig.ClientConfig.class).save();
            });

        // Common Config Category
        ConfigCategory commonCategory = builder.getOrCreateCategory(Component.translatable("bookofdragons.config.category.common"));
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        
        commonCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.enableDragonSpawning"),
            ModCommonConfig.SPEC.enableDragonSpawning
        ).setDefaultValue(true).setSaveConsumer(val -> ModCommonConfig.SPEC.enableDragonSpawning = val).build());
        
        commonCategory.addEntry(entryBuilder.startIntField(
            Component.translatable("bookofdragons.config.dragonSpawnWeight"),
            ModCommonConfig.SPEC.dragonSpawnWeight
        ).setDefaultValue(10).setSaveConsumer(val -> ModCommonConfig.SPEC.dragonSpawnWeight = val).build());
        
        commonCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.enableRoostGeneration"),
            ModCommonConfig.SPEC.enableRoostGeneration
        ).setDefaultValue(true).setSaveConsumer(val -> ModCommonConfig.SPEC.enableRoostGeneration = val).build());
        
        commonCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.enableVikingSmithyGeneration"),
            ModCommonConfig.SPEC.enableVikingSmithyGeneration
        ).setDefaultValue(true).setSaveConsumer(val -> ModCommonConfig.SPEC.enableVikingSmithyGeneration = val).build());
        
        commonCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.enableDrifterSpawning"),
            ModCommonConfig.SPEC.enableDrifterSpawning
        ).setDefaultValue(true).setSaveConsumer(val -> ModCommonConfig.SPEC.enableDrifterSpawning = val).build());
        
        commonCategory.addEntry(entryBuilder.startDoubleField(
            Component.translatable("bookofdragons.config.drifterSpawnChance"),
            ModCommonConfig.SPEC.drifterSpawnChance
        ).setDefaultValue(0.05).setSaveConsumer(val -> ModCommonConfig.SPEC.drifterSpawnChance = val).build());

        // Client Config Category
        ConfigCategory clientCategory = builder.getOrCreateCategory(Component.translatable("bookofdragons.config.category.client"));
        
        clientCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.showDragonNameTags"),
            ModClientConfig.SPEC.showDragonNameTags
        ).setDefaultValue(true).setSaveConsumer(val -> ModClientConfig.SPEC.showDragonNameTags = val).build());
        
        clientCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.showDragonHealthBar"),
            ModClientConfig.SPEC.showDragonHealthBar
        ).setDefaultValue(true).setSaveConsumer(val -> ModClientConfig.SPEC.showDragonHealthBar = val).build());
        
        clientCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.showDragonBondingProgress"),
            ModClientConfig.SPEC.showDragonBondingProgress
        ).setDefaultValue(true).setSaveConsumer(val -> ModClientConfig.SPEC.showDragonBondingProgress = val).build());
        
        clientCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.enableRideCameraShake"),
            ModClientConfig.SPEC.enableRideCameraShake
        ).setDefaultValue(true).setSaveConsumer(val -> ModClientConfig.SPEC.enableRideCameraShake = val).build());
        
        clientCategory.addEntry(entryBuilder.startFloatField(
            Component.translatable("bookofdragons.config.rideCameraShakeIntensity"),
            ModClientConfig.SPEC.rideCameraShakeIntensity
        ).setDefaultValue(1.0f).setSaveConsumer(val -> ModClientConfig.SPEC.rideCameraShakeIntensity = val).build());

        clientCategory.addEntry(entryBuilder.startBooleanToggle(
            Component.translatable("bookofdragons.config.enableRideCameraLean"),
            ModClientConfig.SPEC.enableRideCameraLean
        ).setDefaultValue(true).setSaveConsumer(val -> ModClientConfig.SPEC.enableRideCameraLean = val).build());

        clientCategory.addEntry(entryBuilder.startFloatField(
            Component.translatable("bookofdragons.config.rideCameraLeanIntensity"),
            ModClientConfig.SPEC.rideCameraLeanIntensity
        ).setDefaultValue(1.0f).setSaveConsumer(val -> ModClientConfig.SPEC.rideCameraLeanIntensity = val).build());

        this.minecraft.setScreen(builder.build());
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(parent);
    }
}