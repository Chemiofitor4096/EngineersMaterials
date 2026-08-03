package com.chemiofitor.engineersmaterials.index;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import slimeknights.tconstruct.library.materials.definition.MaterialId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Registry of all materials provided by Engineers' Materials.
 * <p>
 * Built-in materials are defined as enum constants. Additional materials
 * can be registered at mod init time via {@link #register(String, boolean, int)},
 * which allows addons or integration modules to contribute materials without
 * modifying this enum.
 * <p>
 * Use {@link #all()} to iterate over every registered material; data providers
 * should prefer this over {@code values()} so they automatically pick up
 * externally registered entries.
 */
public enum CTMaterials {
    ANDESITE_ALLOY("andesite_alloy", true, 2),
    ZINC("zinc", false, 2),
    CARDBOARD("cardboard", true, 2),
    CHOCOLATE("chocolate", true, 2),
    ROSE_QUARTZ("rose_quartz", true, 3),
    BRASS("brass", false, 3),
    ;

    /** Lightweight descriptor carrying the three core material properties. */
    public record Info(MaterialId id, boolean craftable, int tier) {}

    public final MaterialId id;
    public final boolean craftable;
    public final int tier;

    private static final List<Info> EXTERNAL = new ArrayList<>();

    CTMaterials(String id, boolean craftable, int tier) {
        this.id = new MaterialId(EngineersMaterials.MODID, id);
        this.craftable = craftable;
        this.tier = tier;
    }

    /**
     * Register a material under the {@code engineersmaterials} namespace.
     * Convenience overload — prefer {@link #register(MaterialId, boolean, int)}
     * when the material belongs to a different mod.
     */
    public static void register(String id, boolean craftable, int tier) {
        register(new MaterialId(EngineersMaterials.MODID, id), craftable, tier);
    }

    /**
     * Register a material that is not part of the built-in enum.
     * Call this during mod construction / common setup, before data generation runs.
     *
     * @param id        full material ID (namespace + path); use the registering mod's modid as namespace
     * @param craftable whether the material is craftable in the part builder
     * @param tier      material tier (1-4, see {@code AbstractMaterialDataProvider})
     */
    public static void register(MaterialId id, boolean craftable, int tier) {
        EXTERNAL.add(new Info(id, craftable, tier));
    }

    /**
     * Returns every material — built-in enum constants <em>and</em>
     * externally registered entries — in registration order.
     */
    public static List<Info> all() {
        List<Info> all = new ArrayList<>();
        for (CTMaterials m : values()) {
            all.add(new Info(m.id, m.craftable, m.tier));
        }
        all.addAll(EXTERNAL);
        return Collections.unmodifiableList(all);
    }
}
