package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.data.PackOutput;
import slimeknights.tconstruct.library.data.material.AbstractMaterialTraitDataProvider;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.materials.stats.MaterialStatsId;
import slimeknights.tconstruct.library.modifiers.ModifierId;
import slimeknights.tconstruct.tools.TinkerModifiers;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static slimeknights.tconstruct.library.materials.MaterialRegistry.ARMOR;
import static slimeknights.tconstruct.library.materials.MaterialRegistry.MELEE_HARVEST;

public class MaterialTraitDataProvider extends AbstractMaterialTraitDataProvider {

    private static final List<Consumer<MaterialTraitDataProvider>> EXTERNAL = new ArrayList<>();

    /** Register a callback to add traits for externally registered materials. */
    public static void register(Consumer<MaterialTraitDataProvider> callback) {
        EXTERNAL.add(callback);
    }

    /** Public wrapper around {@link #addDefaultTraits} for external callbacks. */
    public void addDefault(MaterialId id, ModifierId... traits) {
        addDefaultTraits(id, traits);
    }

    /** Public wrapper around {@link #addTraits} for external callbacks. */
    public void addForSlot(MaterialId id, MaterialStatsId slot, ModifierId... traits) {
        addTraits(id, slot, traits);
    }

    public MaterialTraitDataProvider(PackOutput packOutput) {
        super(packOutput, MaterialDataProvider.INSTANCE);
    }

    @Override
    protected void addMaterialTraits() {
        addDefaultTraits(CTMaterials.ANDESITE_ALLOY.id, CTModifiers.TENACIOUS.id);
        addDefaultTraits(CTMaterials.ZINC.id, CTModifiers.RUSTLESS.id);
        addDefaultTraits(CTMaterials.CHOCOLATE.id, CTModifiers.NOURISHING.id);
        addDefaultTraits(CTMaterials.BRASS.id, CTModifiers.PRECISE.id);

        addDefaultTraits(CTMaterials.CARDBOARD.id, CTModifiers.WEAK.id);
        addTraits(CTMaterials.CARDBOARD.id, MELEE_HARVEST, CTModifiers.WEAK.id, TinkerModifiers.knockback.getId());
        addTraits(CTMaterials.CARDBOARD.id, ARMOR, CTModifiers.WEAK.id);

        addDefaultTraits(CTMaterials.ROSE_QUARTZ.id, CTModifiers.ROSE_BLADE.id);

        for (Consumer<MaterialTraitDataProvider> callback : EXTERNAL) {
            callback.accept(this);
        }
    }

    @Override
    public String getName() {
        return "Create Material Traits";
    }
}
