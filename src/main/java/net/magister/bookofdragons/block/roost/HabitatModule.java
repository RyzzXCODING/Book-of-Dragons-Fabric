package net.magister.bookofdragons.block.roost;

import net.minecraft.nbt.CompoundTag;

public class HabitatModule implements net.magister.liberanimalium.roost.RoostModule {
    public static final String DEFAULT = "cliff";
    private String archetype = "cliff";

    @Override
    public String id() {
        return "habitat";
    }

    public String archetype() {
        return this.archetype;
    }

    public void setArchetype(String archetype) {
        this.archetype = archetype == null || archetype.isEmpty() ? DEFAULT : archetype;
    }

    public boolean describes(String word) {
        return this.archetype.equals(word);
    }

    @Override
    public void save(CompoundTag tag) {
        tag.putString("Archetype", this.archetype);
    }

    @Override
    public void load(CompoundTag tag) {
        this.setArchetype(tag.getString("Archetype"));
    }
}