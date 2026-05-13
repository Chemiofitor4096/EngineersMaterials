package com.chemiofitor.engineersmaterials.index;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public final class CTTagKeys {

    public static final class Items {
        public static final TagKey<Item> CRUSHING_BLACKLIST = create("create", "crushing_blacklist");

        public static final TagKey<Item> RAW_COBALT = create("forge", "raw_materials/cobalt");
        public static final TagKey<Item> RAW_COBALT_BLOCK = create("forge", "storage_blocks/raw_cobalt");

        private static TagKey<Item> create(String namespace, String id) {
            return TagKey.create(Registries.ITEM, new ResourceLocation(namespace, id));
        }
    }

    public static final class Blocks {

        private static TagKey<Block> create(String namespace, String id) {
            return TagKey.create(Registries.BLOCK, new ResourceLocation(namespace, id));
        }
    }

    public static final class Fluids {
        private static TagKey<Fluid> create(String namespace, String id) {
            return TagKey.create(Registries.FLUID, new ResourceLocation(namespace, id));
        }
    }
}
