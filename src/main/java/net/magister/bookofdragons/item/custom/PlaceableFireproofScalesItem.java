package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class PlaceableFireproofScalesItem extends BlockItem {
    private final DragonType species;
    private final int color;

    public PlaceableFireproofScalesItem(Block block, Properties properties, DragonType species, int color) {
        super(block, properties);
        this.species = species;
        this.color = color;
    }

    public DragonType getSpecies() {
        return species;
    }

    public int getColor() {
        return color;
    }
}