package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import slimeknights.tconstruct.library.client.data.material.AbstractMaterialRenderInfoProvider;

public class MaterialRenderInfoProvider extends AbstractMaterialRenderInfoProvider {
    public MaterialRenderInfoProvider(PackOutput packOutput, MaterialSpriteProvider materialSprites, ExistingFileHelper helper) {
        super(packOutput, materialSprites, helper);
    }

    @Override
    protected void addMaterialRenderInfo() {
        buildRenderInfo(CTMaterials.ANDESITE_ALLOY.id).color(0xBAC6BF).fallbacks("metal");
        buildRenderInfo(CTMaterials.BRASS.id).color(0xFCD070).fallbacks("metal");
        buildRenderInfo(CTMaterials.ZINC.id).color(0xC1DDCD).fallbacks("metal");

        buildRenderInfo(CTMaterials.CARDBOARD.id).color(0xF4CBA1);
        buildRenderInfo(CTMaterials.ROSE_QUARTZ.id).color(0xF4868C).fallbacks("crystal", "stick");
        buildRenderInfo(CTMaterials.CHOCOLATE.id).color(0xD87458);
    }

    @Override
    public String getName() {
        return "Create Material Render Info";
    }
}
