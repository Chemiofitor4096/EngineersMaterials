package com.chemiofitor.engineersmaterials.data.provider.create;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.Tags;
import slimeknights.tconstruct.fluids.TinkerFluids;
import slimeknights.tconstruct.shared.TinkerCommons;
import slimeknights.tconstruct.shared.block.SlimeType;

public class CTMixingGen extends MixingRecipeGen {

    public CTMixingGen(PackOutput output) {
        super(output, EngineersMaterials.MODID);

        create("sky_slime_ball", b -> b.output(TinkerCommons.slimeball.get(SlimeType.SKY))
            .require(AllItems.DOUGH)
            .require(Tags.Items.DYES_CYAN)
            .require(Fluids.WATER, 250));
        
        create("ichor_slime_ball", b -> b.output(TinkerCommons.slimeball.get(SlimeType.ICHOR))
            .require(AllItems.DOUGH)
            .require(Tags.Items.DYES_ORANGE)
            .require(TinkerFluids.blazingBlood.get(), 250));

        create("ender_slime_ball", b -> b.output(TinkerCommons.slimeball.get(SlimeType.ENDER))
            .require(AllItems.DOUGH)
            .require(Tags.Items.DYES_PURPLE)
            .require(TinkerFluids.moltenEnder.get(), 250));
    }
}
