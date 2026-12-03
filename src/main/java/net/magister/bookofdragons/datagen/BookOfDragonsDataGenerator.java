package net.magister.bookofdragons.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockStateProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricItemTagProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;

public class BookOfDragonsDataGenerator {
    public static void initialize(FabricDataGenerator generator) {
        PackOutput output = generator.getPackOutput();
        
        // Advancements
        FabricAdvancementProvider advancementProvider = new FabricAdvancementProvider(output, generator.getLookupProvider());
        
        // Block states and models
        generator.addProvider(new FabricBlockStateProvider(output, generator.getLookupProvider()));
        
        // Item models
        generator.addProvider(new FabricModelProvider(output, generator.getLookupProvider()));
        
        // Recipes
        generator.addProvider(new FabricRecipeProvider(output));
        
        // Loot tables
        generator.addProvider(new FabricBlockLootTableProvider(output));
        
        // Language
        generator.addProvider(new FabricLanguageProvider(output));
        
        // Tags
        generator.addProvider(new FabricTagProvider(output, generator.getLookupProvider()));
        
        // Item tags
        generator.addProvider(new FabricItemTagProvider(output, generator.getLookupProvider()));
    }
}