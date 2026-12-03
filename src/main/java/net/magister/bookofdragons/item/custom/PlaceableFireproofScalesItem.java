package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;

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