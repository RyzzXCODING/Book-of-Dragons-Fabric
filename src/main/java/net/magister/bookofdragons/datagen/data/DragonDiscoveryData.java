package net.magister.bookofdragons.datagen.data;

import net.magister.bookofdragons.discovery.DiscoveryLevel;
import net.magister.bookofdragons.discovery.PortraitVariant;
import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;

import java.util.*;
import java.util.stream.Collectors;

public class DragonDiscoveryData {
    private final Map<DragonType, Boolean> hasEncountered = new EnumMap<>(DragonType.class);
    private final Map<DragonType, Boolean> hasKilled = new EnumMap<>(DragonType.class);
    private final Map<DragonType, Boolean> hasTamed = new EnumMap<>(DragonType.class);
    private final Map<DragonType, Boolean> isBonded = new EnumMap<>(DragonType.class);
    private final Map<DragonType, List<String>> notes = new EnumMap<>(DragonType.class);
    private final Map<DragonType, Set<String>> facts = new EnumMap<>(DragonType.class);
    private final Map<UUID, List<String>> dragonNotes = new HashMap<>();
    private final Map<String, List<String>> relationNotes = new HashMap<>();
    private final Set<UUID> pinned = new LinkedHashSet<>();
    private final Set<String> seenVariants = new TreeSet<>();
    private final Map<String, List<String>> variantNotes = new HashMap<>();
    private final Map<DragonType, Set<String>> read = new EnumMap<>(DragonType.class);
    public static final int MAX_NOTE_PAGES = 100;
    public static final int MAX_NOTE_CHARS = 1024;
    public static final int MAX_PINNED = 6;

    public DragonDiscoveryData() {
        for (DragonType type : DragonType.values()) {
            this.hasEncountered.put(type, false);
            this.hasKilled.put(type, false);
            this.hasTamed.put(type, false);
            this.isBonded.put(type, false);
        }
    }

    public boolean hasEncountered(DragonType type) {
        return this.hasEncountered.getOrDefault(type, false);
    }

    public boolean hasKilled(DragonType type) {
        return this.hasKilled.getOrDefault(type, false);
    }

    public boolean hasTamed(DragonType type) {
        return this.hasTamed.getOrDefault(type, false);
    }

    public boolean isBonded(DragonType type) {
        return this.isBonded.getOrDefault(type, false);
    }

    public DiscoveryLevel getDiscoveryLevel(DragonType type) {
        boolean encountered = this.hasEncountered(type);
        boolean killed = this.hasKilled(type);
        boolean tamed = this.hasTamed(type);
        boolean bonded = this.isBonded(type);
        DiscoveryLevel flagLevel = DiscoveryLevel.fromFlags(killed, tamed, bonded);
        if (flagLevel != DiscoveryLevel.UNDISCOVERED) {
            return flagLevel;
        }
        if (encountered) {
            return DiscoveryLevel.ENCOUNTERED;
        }
        return DiscoveryLevel.UNDISCOVERED;
    }

    public PortraitVariant getDisplayPortrait(DragonType type) {
        return PortraitVariant.getDisplayVariant(this.hasTamed(type));
    }

    public void setEncountered(DragonType type, boolean value) {
        this.hasEncountered.put(type, value);
    }

    public void setKilled(DragonType type, boolean value) {
        this.hasKilled.put(type, value);
    }

    public void setTamed(DragonType type, boolean value) {
        this.hasTamed.put(type, value);
    }

    public void setBonded(DragonType type, boolean value) {
        this.isBonded.put(type, value);
    }

    public void markEncountered(DragonType type) {
        this.setEncountered(type, true);
    }

    public void markKilled(DragonType type) {
        this.setEncountered(type, true);
        this.setKilled(type, true);
    }

    public void markTamed(DragonType type) {
        this.setEncountered(type, true);
        this.setTamed(type, true);
    }

    public void markBonded(DragonType type) {
        if (this.hasTamed(type)) {
            this.setBonded(type, true);
        }
    }

    public Set<String> facts(DragonType type) {
        Set<String> known = this.facts.get(type);
        return known == null ? Set.of() : Collections.unmodifiableSet(known);
    }

    public boolean learn(DragonType type, String fact) {
        return this.facts.computeIfAbsent(type, k -> new TreeSet<>()).add(fact);
    }

    public List<String> notes(DragonType type) {
        return this.notes.getOrDefault(type, List.of());
    }

    public void setNotes(DragonType type, List<String> pages) {
        List<String> clean = cleanNotes(pages);
        if (clean.isEmpty()) {
            this.notes.remove(type);
        } else {
            this.notes.put(type, clean);
        }
    }

    public List<String> relationNotes(UUID dragon, UUID creature) {
        return this.relationNotes.getOrDefault(dragon + "/" + creature, List.of());
    }

    public void setRelationNotes(UUID dragon, UUID creature, List<String> pages) {
        List<String> clean = cleanNotes(pages);
        String key = dragon + "/" + creature;
        if (clean.isEmpty()) {
            this.relationNotes.remove(key);
        } else {
            this.relationNotes.put(key, clean);
        }
    }

    public List<UUID> pinned() {
        return List.copyOf(this.pinned);
    }

    public boolean isPinned(UUID dragon) {
        return this.pinned.contains(dragon);
    }

    public boolean setPinned(UUID dragon, boolean pin) {
        if (!pin || this.pinned.contains(dragon)) {
            if (!pin) {
                this.pinned.remove(dragon);
            }
            return true;
        }
        if (this.pinned.size() >= MAX_PINNED) {
            return false;
        }
        this.pinned.add(dragon);
        return true;
    }

    public List<String> dragonNotes(UUID dragon) {
        return this.dragonNotes.getOrDefault(dragon, List.of());
    }

    public void setDragonNotes(UUID dragon, List<String> pages) {
        List<String> clean = cleanNotes(pages);
        if (clean.isEmpty()) {
            this.dragonNotes.remove(dragon);
        } else {
            this.dragonNotes.put(dragon, clean);
        }
    }

    public boolean hasSeenVariant(String variant) {
        return this.seenVariants.contains(variant);
    }

    public boolean markVariantSeen(String variant) {
        return this.seenVariants.add(variant);
    }

    public Set<String> seenVariants() {
        return Collections.unmodifiableSet(this.seenVariants);
    }

    public Set<String> shown(DragonType type) {
        TreeSet<String> out = new TreeSet<>(this.facts(type));
        if (this.hasEncountered(type) || this.hasKilled(type)) {
            out.add("#met");
        }
        if (this.hasTamed(type)) {
            out.add("#tamed");
        }
        if (this.isBonded(type)) {
            out.add("#bonded");
        }
        for (String id : this.seenVariants) {
            ResourceLocation location = ResourceLocation.tryParse(id);
            if (location != null) {
                out.add("#variant:" + id);
            }
        }
        return out;
    }

    public boolean unread(DragonType type) {
        return !this.read.getOrDefault(type, Set.of()).containsAll(this.shown(type));
    }

    public void markRead(DragonType type) {
        this.read.put(type, this.shown(type));
    }

    public List<String> variantNotes(String variant) {
        return this.variantNotes.getOrDefault(variant, List.of());
    }

    public void setVariantNotes(String variant, List<String> pages) {
        List<String> clean = cleanNotes(pages);
        if (clean.isEmpty()) {
            this.variantNotes.remove(variant);
        } else {
            this.variantNotes.put(variant, clean);
        }
    }

    public static List<String> cleanNotes(List<String> pages) {
        ArrayList<String> out = new ArrayList<>();
        for (String page : pages) {
            if (out.size() == MAX_NOTE_PAGES) break;
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < page.length() && s.length() < MAX_NOTE_CHARS; ++i) {
                char c = page.charAt(i);
                if (c != '\n' && (c < ' ' || c == '\u007f' || c == '\u00a7')) continue;
                s.append(c);
            }
            out.add(s.toString());
        }
        while (!out.isEmpty() && out.get(out.size() - 1).isEmpty()) {
            out.remove(out.size() - 1);
        }
        return List.copyOf(out);
    }

    public void saveToNBT(CompoundTag tag) {
        for (DragonType dragonType : DragonType.values()) {
            String string = dragonType.name().toLowerCase();
            if (this.hasEncountered.get(dragonType)) {
                tag.putBoolean(string + "_encountered", true);
            }
            if (this.hasKilled.get(dragonType)) {
                tag.putBoolean(string + "_killed", true);
            }
            if (this.hasTamed.get(dragonType)) {
                tag.putBoolean(string + "_tamed", true);
            }
            if (this.isBonded.get(dragonType)) {
                tag.putBoolean(string + "_bonded", true);
            }
        }
        CompoundTag all = new CompoundTag();
        for (Map.Entry<DragonType, List<String>> e : this.notes.entrySet()) {
            ListTag listTag = new ListTag();
            for (String string : e.getValue()) {
                listTag.add(StringTag.valueOf(string));
            }
            all.put(e.getKey().name().toLowerCase(), listTag);
        }
        if (!all.isEmpty()) {
            tag.put("notes", all);
        }
        CompoundTag learned = new CompoundTag();
        for (Map.Entry<DragonType, Set<String>> entry : this.facts.entrySet()) {
            ListTag listTag = new ListTag();
            for (String string : entry.getValue()) {
                listTag.add(StringTag.valueOf(string));
            }
            if (!listTag.isEmpty()) {
                learned.put(entry.getKey().name().toLowerCase(), listTag);
            }
        }
        if (!learned.isEmpty()) {
            tag.put("facts", learned);
        }
        CompoundTag dragons = new CompoundTag();
        for (Map.Entry<UUID, List<String>> entry : this.dragonNotes.entrySet()) {
            ListTag listTag = new ListTag();
            for (Object page : entry.getValue()) {
                listTag.add(StringTag.valueOf((String) page));
            }
            dragons.put(entry.getKey().toString(), listTag);
        }
        if (!dragons.isEmpty()) {
            tag.put("dragon_notes", dragons);
        }
        CompoundTag compoundTag = new CompoundTag();
        for (Map.Entry<String, List<String>> entry : this.relationNotes.entrySet()) {
            ListTag listTag = new ListTag();
            for (Object page : entry.getValue()) {
                listTag.add(StringTag.valueOf((String) page));
            }
            compoundTag.put(entry.getKey(), listTag);
        }
        if (!compoundTag.isEmpty()) {
            tag.put("relation_notes", compoundTag);
        }
        if (!this.pinned.isEmpty()) {
            ListTag listTag = new ListTag();
            for (UUID uuid : this.pinned) {
                listTag.add(StringTag.valueOf(uuid.toString()));
            }
            tag.put("pinned", listTag);
        }
        if (!this.seenVariants.isEmpty()) {
            ListTag listTag = new ListTag();
            for (String string : this.seenVariants) {
                listTag.add(StringTag.valueOf(string));
            }
            tag.put("seen_variants", listTag);
        }
        CompoundTag compoundTag2 = new CompoundTag();
        for (Map.Entry<String, List<String>> entry : this.variantNotes.entrySet()) {
            ListTag pages4 = new ListTag();
            for (String page : entry.getValue()) {
                pages4.add(StringTag.valueOf(page));
            }
            compoundTag2.put(entry.getKey(), pages4);
        }
        if (!compoundTag2.isEmpty()) {
            tag.put("variant_notes", compoundTag2);
        }
        CompoundTag compoundTag3 = new CompoundTag();
        for (Map.Entry<DragonType, Set<String>> e : this.read.entrySet()) {
            if (e.getValue().isEmpty()) continue;
            ListTag list = new ListTag();
            for (String key : e.getValue()) {
                list.add(StringTag.valueOf(key));
            }
            compoundTag3.put(e.getKey().name().toLowerCase(), list);
        }
        tag.put("book_read", compoundTag3);
    }

    public void loadFromNBT(CompoundTag tag) {
        for (DragonType type2 : DragonType.values()) {
            String prefix = type2.name().toLowerCase();
            this.hasEncountered.put(type2, tag.getBoolean(prefix + "_encountered"));
            this.hasKilled.put(type2, tag.getBoolean(prefix + "_killed"));
            this.hasTamed.put(type2, tag.getBoolean(prefix + "_tamed"));
            this.isBonded.put(type2, tag.getBoolean(prefix + "_bonded"));
        }
        this.notes.clear();
        if (tag.contains("notes", Tag.TAG_COMPOUND)) {
            CompoundTag all = tag.getCompound("notes");
            for (DragonType type3 : DragonType.values()) {
                String key = type3.name().toLowerCase();
                if (!all.contains(key, Tag.TAG_LIST)) continue;
                ListTag list = all.getList(key, Tag.TAG_STRING);
                ArrayList<String> pages2 = new ArrayList<>();
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    pages2.add(list.getString(i2));
                }
                this.setNotes(type3, pages2);
            }
        }
        this.facts.clear();
        if (tag.contains("facts", Tag.TAG_COMPOUND)) {
            CompoundTag learned = tag.getCompound("facts");
            for (DragonType type3 : DragonType.values()) {
                String key = type3.name().toLowerCase();
                if (!learned.contains(key, Tag.TAG_LIST)) continue;
                ListTag list = learned.getList(key, Tag.TAG_STRING);
                for (int i3 = 0; i3 < list.size(); ++i3) {
                    this.learn(type3, list.getString(i3));
                }
            }
        }
        this.dragonNotes.clear();
        if (tag.contains("dragon_notes", Tag.TAG_COMPOUND)) {
            CompoundTag dragons = tag.getCompound("dragon_notes");
            for (String key2 : dragons.getAllKeys()) {
                UUID id;
                try {
                    id = UUID.fromString(key2);
                } catch (IllegalArgumentException e) {
                    continue;
                }
                ListTag list2 = dragons.getList(key2, Tag.TAG_STRING);
                ArrayList<String> pages3 = new ArrayList<>();
                for (int i4 = 0; i4 < list2.size(); ++i4) {
                    pages3.add(list2.getString(i4));
                }
                this.setDragonNotes(id, pages3);
            }
        }
        this.relationNotes.clear();
        if (tag.contains("relation_notes", Tag.TAG_COMPOUND)) {
            CompoundTag relations = tag.getCompound("relation_notes");
            for (String key3 : relations.getAllKeys()) {
                ListTag list3 = relations.getList(key3, Tag.TAG_STRING);
                ArrayList<String> pages = new ArrayList<>();
                for (int i5 = 0; i5 < list3.size(); ++i5) {
                    pages.add(list3.getString(i5));
                }
                List<String> clean = cleanNotes(pages);
                if (clean.isEmpty()) continue;
                this.relationNotes.put(key3, clean);
            }
        }
        this.pinned.clear();
        if (tag.contains("pinned", Tag.TAG_LIST)) {
            ListTag pins = tag.getList("pinned", Tag.TAG_STRING);
            for (int i = 0; i < pins.size() && this.pinned.size() < MAX_PINNED; ++i) {
                try {
                    this.pinned.add(UUID.fromString(pins.getString(i)));
                } catch (IllegalArgumentException ignored) {
                }
            }
        }
        this.seenVariants.clear();
        if (tag.contains("seen_variants", Tag.TAG_LIST)) {
            ListTag seen = tag.getList("seen_variants", Tag.TAG_STRING);
            for (int i = 0; i < seen.size(); ++i) {
                this.seenVariants.add(seen.getString(i));
            }
        }
        this.variantNotes.clear();
        if (tag.contains("variant_notes", Tag.TAG_COMPOUND)) {
            CompoundTag variants = tag.getCompound("variant_notes");
            for (String key4 : variants.getAllKeys()) {
                ListTag list4 = variants.getList(key4, Tag.TAG_STRING);
                ArrayList<String> pages = new ArrayList<>();
                for (int i6 = 0; i6 < list4.size(); ++i6) {
                    pages.add(list4.getString(i6));
                }
                this.setVariantNotes(key4, pages);
            }
        }
        this.read.clear();
        if (tag.contains("book_read", Tag.TAG_COMPOUND)) {
            CompoundTag pages4 = tag.getCompound("book_read");
            for (DragonType type3 : DragonType.values()) {
                String key5 = type3.name().toLowerCase();
                if (!pages4.contains(key5, Tag.TAG_LIST)) continue;
                ListTag list5 = pages4.getList(key5, Tag.TAG_STRING);
                TreeSet<String> keys = new TreeSet<>();
                for (int i2 = 0; i2 < list5.size(); ++i2) {
                    keys.add(list5.getString(i2));
                }
                this.read.put(type3, keys);
            }
        } else {
            for (DragonType type4 : DragonType.values()) {
                this.markRead(type4);
            }
        }
    }

    public void copyFrom(DragonDiscoveryData other) {
        for (DragonType type : DragonType.values()) {
            this.hasEncountered.put(type, other.hasEncountered.get(type));
            this.hasKilled.put(type, other.hasKilled.get(type));
            this.hasTamed.put(type, other.hasTamed.get(type));
            this.isBonded.put(type, other.isBonded.get(type));
        }
        this.notes.clear();
        this.notes.putAll(other.notes);
        this.facts.clear();
        for (Map.Entry entry : other.facts.entrySet()) {
            this.facts.put((DragonType) entry.getKey(), new TreeSet<>((Collection) entry.getValue()));
        }
        this.dragonNotes.clear();
        this.dragonNotes.putAll(other.dragonNotes);
        this.relationNotes.clear();
        this.relationNotes.putAll(other.relationNotes);
        this.pinned.clear();
        this.pinned.addAll(other.pinned);
        this.seenVariants.clear();
        this.seenVariants.addAll(other.seenVariants);
        this.variantNotes.clear();
        this.variantNotes.putAll(other.variantNotes);
        this.read.clear();
        for (Map.Entry entry : other.read.entrySet()) {
            this.read.put((DragonType) entry.getKey(), new TreeSet<>((Collection) entry.getValue()));
        }
    }
}