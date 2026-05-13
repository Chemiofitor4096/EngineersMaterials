package com.chemiofitor.engineersmaterials.data.provider.create;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTItems;
import com.simibubi.create.api.data.recipe.WashingRecipeGen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import slimeknights.tconstruct.shared.TinkerMaterials;

public class CTWashingGen extends WashingRecipeGen {

    public CTWashingGen(PackOutput output) {
        super(output, EngineersMaterials.MODID);
        crushedOre(CTItems.CRUSHED_COBALT, TinkerMaterials.cobalt::getNugget, () -> Items.NETHERITE_SCRAP, .25f);
    }

}
