package com.chemiofitor.engineersmaterials;

import com.chemiofitor.engineersmaterials.index.CTBlocks;
import com.chemiofitor.engineersmaterials.index.CTItems;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import com.mojang.logging.LogUtils;
import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import net.createmod.catnip.lang.FontHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(EngineersMaterials.MODID)
public class EngineersMaterials {
    public static final String MODID = "engineersmaterials";
    public static final String NAME = "Engineer's Materials";
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID);

    static {
        REGISTRATE.setTooltipModifierFactory(item ->
                new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
        );
    }

    public EngineersMaterials() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext modLoadingContext = ModLoadingContext.get();

        REGISTRATE.registerEventListeners(bus);

        CTBlocks.register();
        CTItems.register();

        CTModifiers.register(bus);

        CTConfigs.register(modLoadingContext);

        bus.addListener(this::addItemToCreativeTab);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void addItemToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == AllCreativeModeTabs.BASE_CREATIVE_TAB.getKey()) {
            event.accept(CTItems.CRUSHED_COBALT.get());
        }
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    public static ResourceLocation location(String path) {
        return new ResourceLocation(MODID, path);
    }
}
