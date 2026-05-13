package com.chemiofitor.engineersmaterials.data.gen;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.data.provider.*;
import com.chemiofitor.engineersmaterials.data.provider.create.*;
import com.chemiofitor.engineersmaterials.data.provider.lang.CTENUSLang;
import com.chemiofitor.engineersmaterials.data.provider.lang.CTZHCNLang;
import com.tterrag.registrate.providers.ProviderType;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static com.chemiofitor.engineersmaterials.EngineersMaterials.REGISTRATE;

@Mod.EventBusSubscriber(modid = EngineersMaterials.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CTCDataGeneration {

    @SubscribeEvent
    public static void generate(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();

        boolean server = event.includeServer();
        boolean client = event.includeClient();

        generator.addProvider(server, new MaterialDataProvider(output));
        generator.addProvider(server, new MaterialStatsProvider(output));
        generator.addProvider(server, new MaterialTraitDataProvider(output));
        generator.addProvider(server, new MaterialTagProvider(output, helper));
        generator.addProvider(server, new ModifierTagProvider(output, helper));
        generator.addProvider(server, new ModifierProvider(output));
        generator.addProvider(server, new CTRecipeProvider(output));

        generator.addProvider(server, new CTMixingGen(output));
        generator.addProvider(server, new CTWashingGen(output));
        generator.addProvider(server, new CTCrushingGen(output));

        MaterialSpriteProvider materialSprites = new MaterialSpriteProvider();

        generator.addProvider(client, new MaterialRenderInfoProvider(output, materialSprites, helper));

        // generator.addProvider(server, new CTENUSLang(output));
        generator.addProvider(server, new CTZHCNLang(output));

        REGISTRATE.addDataGenerator(ProviderType.LANG, CTENUSLang::add);
    }
}
