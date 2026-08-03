package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import slimeknights.tconstruct.library.client.data.material.AbstractMaterialSpriteProvider;
import slimeknights.tconstruct.library.client.data.spritetransformer.GreyToColorMapping;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.tools.stats.HeadMaterialStats;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class MaterialSpriteProvider extends AbstractMaterialSpriteProvider {

    private static final List<Consumer<MaterialSpriteProvider>> EXTERNAL = new ArrayList<>();

    /** Register a callback to add sprite config for externally registered materials. */
    public static void register(Consumer<MaterialSpriteProvider> callback) {
        EXTERNAL.add(callback);
    }

    /** Public wrapper around {@link #buildMaterial} for external callbacks. */
    public MaterialSpriteInfoBuilder buildSprite(MaterialId id) {
        return buildMaterial(id);
    }

    @Override
    public String getName() {
        return "Create Material Sprite";
    }

    @Override
    protected void addAllMaterials() {
        buildMaterial(CTMaterials.ANDESITE_ALLOY.id)
                .meleeHarvest()
                .fallbacks("metal").ranged()
                .colorMapper(GreyToColorMapping.builderFromBlack().addARGB(63, 0xFF2B3635).addARGB(102, 0xFF55605A).addARGB(140, 0xFF778C7E).addARGB(178, 0xFFA1AA96).addARGB(216, 0xFFB6B7A3).addABGR(230, 0xFFC4C4BE).addARGB(255, 0xFFD3D3D3).build());

        buildMaterial(CTMaterials.ZINC.id)
                .meleeHarvest()
                .fallbacks("metal").ranged()
                .colorMapper(GreyToColorMapping.builderFromBlack().addARGB(63, 0xFF213B3F).addARGB(102, 0xFF506D63).addARGB(140, 0xFF78997F).addARGB(178, 0xFFA5C0A0).addARGB(216, 0xFFB9E9C1).addABGR(230, 0xFFD6FFDC).addARGB(255, 0xFFEBFFEB).build());

        buildMaterial(CTMaterials.BRASS.id)
                .meleeHarvest()
                .fallbacks("metal").ranged()
                .colorMapper(GreyToColorMapping.builderFromBlack().addARGB(63, 0xFF602F24).addARGB(102, 0xFF76462D).addARGB(140, 0xFF995A3D).addARGB(178, 0xFFB57849).addARGB(216, 0xFFE2B063).addABGR(230, 0xFFFFEB94).addARGB(255, 0xFFFFF9C7).build());

        buildMaterial(CTMaterials.ROSE_QUARTZ.id)
                .statType(HeadMaterialStats.ID)
                .arrowHead()
                .fallbacks("crystal", "rock")
                .repairKit()
                .colorMapper(GreyToColorMapping.builderFromBlack().addARGB(63, 0xFF6B1F3B).addARGB(102, 0xFF9D3964).addARGB(140, 0xFFCB4872).addARGB(178, 0xFFF45974).addARGB(216, 0xFFFF8E8A).addABGR(230, 0xFFFFD5BD).addARGB(255, 0xFFFFF2E0).build());

        buildMaterial(CTMaterials.CARDBOARD.id)
                .meleeHarvest()
                .armor()
                .shieldCore()
                .arrowShaft()
                .arrowHead()
                .repairKit()
                .colorMapper(GreyToColorMapping.builderFromBlack().addARGB(63, 0xFF523615).addARGB(102, 0xFF6F502C).addARGB(140, 0xFF84623B).addARGB(178, 0xFFA17C52).addARGB(216, 0xFFD2AA80).addARGB(255, 0xFFEFC79B).build());

        buildMaterial(CTMaterials.CHOCOLATE.id)
                .meleeHarvest()
                .colorMapper(GreyToColorMapping.builderFromBlack().addARGB(63, 0xFF60202B).addARGB(102, 0xFF632B35).addARGB(140, 0xFF813A3B).addARGB(178, 0xFF8C403C).addARGB(216, 0xFFC5674A).addABGR(230, 0xFFD67755).addARGB(255, 0xFFE68A65).build());

        for (Consumer<MaterialSpriteProvider> callback : EXTERNAL) {
            callback.accept(this);
        }
    }
}
