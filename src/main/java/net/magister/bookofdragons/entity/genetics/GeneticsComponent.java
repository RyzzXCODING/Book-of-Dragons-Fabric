package net.magister.bookofdragons.entity.genetics;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.IFaunaComponent;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

public class GeneticsComponent implements IFaunaComponent {
    private final DragonBase entity;
    private byte[] genotype;
    private int[] paletteDraws;
    private UUID motherUUID = null;
    private UUID fatherUUID = null;
    private boolean geneticsInitialized = false;

    public GeneticsComponent(DragonBase entity) {
        this.entity = entity;
    }

    public byte[] getGenotype() {
        return genotype;
    }

    public void setGenotype(byte[] genotype) {
        this.genotype = genotype;
        this.geneticsInitialized = true;
    }

    public int[] getPaletteDraws() {
        return paletteDraws;
    }

    public void setPaletteDraws(int[] paletteDraws) {
        this.paletteDraws = paletteDraws;
    }

    public UUID getMotherUUID() {
        return motherUUID;
    }

    public void setMotherUUID(UUID motherUUID) {
        this.motherUUID = motherUUID;
    }

    public UUID getFatherUUID() {
        return fatherUUID;
    }

    public void setFatherUUID(UUID fatherUUID) {
        this.fatherUUID = fatherUUID;
    }

    public boolean isGeneticsInitialized() {
        return geneticsInitialized;
    }

    public void saveToNBT(CompoundTag tag) {
        if (genotype != null) {
            tag.putByteArray("Genotype", genotype);
        }
        if (paletteDraws != null) {
            tag.putIntArray("PaletteDraws", paletteDraws);
        }
        if (motherUUID != null) {
            tag.putUUID("MotherUUID", motherUUID);
        }
        if (fatherUUID != null) {
            tag.putUUID("FatherUUID", fatherUUID);
        }
        tag.putBoolean("GeneticsInitialized", geneticsInitialized);
    }

    public void loadFromNBT(CompoundTag tag) {
        if (tag.contains("Genotype")) {
            this.genotype = tag.getByteArray("Genotype");
        }
        if (tag.contains("PaletteDraws")) {
            this.paletteDraws = tag.getIntArray("PaletteDraws");
        }
        if (tag.hasUUID("MotherUUID")) {
            this.motherUUID = tag.getUUID("MotherUUID");
        }
        if (tag.hasUUID("FatherUUID")) {
            this.fatherUUID = tag.getUUID("FatherUUID");
        }
        this.geneticsInitialized = tag.getBoolean("GeneticsInitialized");
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
    }

    @Override
    public void onSync() {
    }
}