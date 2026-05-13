package com.chemiofitor.engineersmaterials.data.provider.create;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTItems;
import com.chemiofitor.engineersmaterials.index.CTTagKeys;
import com.simibubi.create.api.data.recipe.CrushingRecipeGen;

import net.minecraft.data.PackOutput;
import slimeknights.tconstruct.shared.TinkerMaterials;
import slimeknights.tconstruct.world.TinkerWorld;

public class CTCrushingGen extends CrushingRecipeGen {

    public CTCrushingGen(PackOutput generator) {
        super(generator, EngineersMaterials.MODID);

        netherOre(() -> TinkerWorld.cobaltOre, () -> TinkerMaterials.cobalt.getIngot(), 2.25f, 450);
        rawOre("cobalt", () -> CTTagKeys.Items.RAW_COBALT, CTItems.CRUSHED_COBALT::get, 1);
        rawOreBlock("cobalt", () -> CTTagKeys.Items.RAW_COBALT_BLOCK, CTItems.CRUSHED_COBALT::get, 1);
    }

}
