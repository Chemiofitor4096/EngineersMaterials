package com.chemiofitor.engineersmaterials.index;


import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.AllTags;
import com.tterrag.registrate.util.entry.ItemEntry;

import net.minecraft.world.item.Item;
import static com.chemiofitor.engineersmaterials.EngineersMaterials.REGISTRATE;

public final class CTItems {
    {
        REGISTRATE.setCreativeTab(AllCreativeModeTabs.BASE_CREATIVE_TAB);
    }

    public static final ItemEntry<Item> CRUSHED_COBALT = REGISTRATE.item("crushed_cobalt_ore", Item::new)
        .tag(AllTags.AllItemTags.CRUSHED_RAW_MATERIALS.tag)
        .register();

    public static void register() {
        EngineersMaterials.getLogger().info("Items initialized");
    }
}
