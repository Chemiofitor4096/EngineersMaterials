package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTMaterials;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import slimeknights.tconstruct.common.TinkerTags;
import slimeknights.tconstruct.library.data.tinkering.AbstractMaterialTagProvider;

public class MaterialTagProvider extends AbstractMaterialTagProvider {
    public MaterialTagProvider(PackOutput packOutput, ExistingFileHelper existingFileHelper) {
        super(packOutput, EngineersMaterials.MODID, existingFileHelper);
    }

    @Override
    protected void addTags() {
        tag(TinkerTags.Materials.NETHER_GATED).add(
                CTMaterials.ROSE_QUARTZ.id
        );

        tag(TinkerTags.Materials.GENERAL).add(
                CTMaterials.ANDESITE_ALLOY.id,
                CTMaterials.ZINC.id,
                CTMaterials.BRASS.id,
                CTMaterials.CARDBOARD.id,
                CTMaterials.ROSE_QUARTZ.id,
                CTMaterials.CHOCOLATE.id
        );

        tag(TinkerTags.Materials.HARVEST).add(
                CTMaterials.ANDESITE_ALLOY.id,
                CTMaterials.ZINC.id,
                CTMaterials.BRASS.id
        );

        tag(TinkerTags.Materials.MELEE).add(
                CTMaterials.ROSE_QUARTZ.id
        );

        tag(TinkerTags.Materials.LIGHT).add(
                CTMaterials.CARDBOARD.id
        );
    }

    @Override
    public String getName() {
        return "Create Material Tag";
    }
}
