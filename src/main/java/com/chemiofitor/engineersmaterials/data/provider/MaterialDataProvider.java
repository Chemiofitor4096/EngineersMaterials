package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import net.minecraft.data.PackOutput;
import slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider;

public class MaterialDataProvider extends AbstractMaterialDataProvider {
    protected static MaterialDataProvider INSTANCE;

    public MaterialDataProvider(PackOutput packOutput) {
        super(packOutput);
        INSTANCE = this;
    }

    @Override
    protected void addMaterials() {
        for (CTMaterials value : CTMaterials.values()) {
            add(value);
        }
    }

    private void add(CTMaterials material) {
        addMaterial(material.id, material.tier, ORDER_GENERAL, material.craftable);
    }

    @Override
    public String getName() {
        return "Create Materials";
    }
}
