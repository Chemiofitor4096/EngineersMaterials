package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.data.PackOutput;
import slimeknights.tconstruct.library.data.material.AbstractMaterialTraitDataProvider;
import slimeknights.tconstruct.tools.TinkerModifiers;

import static slimeknights.tconstruct.library.materials.MaterialRegistry.ARMOR;
import static slimeknights.tconstruct.library.materials.MaterialRegistry.MELEE_HARVEST;

public class MaterialTraitDataProvider extends AbstractMaterialTraitDataProvider {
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
    }

    @Override
    public String getName() {
        return "Create Material Traits";
    }
}
