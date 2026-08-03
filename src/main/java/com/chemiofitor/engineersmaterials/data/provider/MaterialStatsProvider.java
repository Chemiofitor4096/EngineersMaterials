package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ArmorItem;
import slimeknights.tconstruct.library.data.material.AbstractMaterialStatsDataProvider;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.materials.stats.IMaterialStats;
import slimeknights.tconstruct.tools.stats.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static net.minecraft.world.item.Tiers.*;

public class MaterialStatsProvider extends AbstractMaterialStatsDataProvider {

    private static final List<Consumer<MaterialStatsProvider>> EXTERNAL = new ArrayList<>();

    /** Register a callback to add stats for externally registered materials. */
    public static void register(Consumer<MaterialStatsProvider> callback) {
        EXTERNAL.add(callback);
    }

    /** Public wrapper around {@link #addMaterialStats} for external callbacks. */
    public void addStats(MaterialId id, IMaterialStats... stats) {
        addMaterialStats(id, stats);
    }

    public MaterialStatsProvider(PackOutput packOutput) {
        super(packOutput, MaterialDataProvider.INSTANCE);
    }

    @Override
    protected void addMaterialStats() {
        addMaterialStats(CTMaterials.ANDESITE_ALLOY.id,
                new HeadMaterialStats(220, 5.5F, IRON, 1.5F),
                new HandleMaterialStats(0.15F, 0F, 0F, -0.05F),
                new LimbMaterialStats(220, -0.2F, 0.1F, 0.0F),
                new GripMaterialStats(0.1F, 0.0F, 1.5F),
                StatlessMaterialStats.BINDING,
                StatlessMaterialStats.ARROW_HEAD,
                StatlessMaterialStats.REPAIR_KIT
        );

        addMaterialStats(CTMaterials.ZINC.id,
                new HeadMaterialStats(200, 4F, IRON, 1F),
                new HandleMaterialStats(0.15F, -0.05F, 0.05F, 0F),
                new LimbMaterialStats(200, -0.1F, 0.05F, 0.05F),
                new GripMaterialStats(0.15F, 0F, 1.0F),
                StatlessMaterialStats.BINDING,
                StatlessMaterialStats.ARROW_HEAD,
                StatlessMaterialStats.REPAIR_KIT
        );

        addMaterialStats(CTMaterials.BRASS.id,
                new HeadMaterialStats(600, 6F, IRON, 1F),
                new HandleMaterialStats(0.15F, 0.1F, 0F, 0F),
                new LimbMaterialStats(400, -0.05F, 0.05F, 0F),
                new GripMaterialStats(0.15F, 0F, 1.5F),
                StatlessMaterialStats.BINDING,
                StatlessMaterialStats.ARROW_HEAD,
                StatlessMaterialStats.REPAIR_KIT
        );

        PlatingMaterialStats.Builder platingMaterialStats = PlatingMaterialStats.builder()
                .armor(1F, 1F, 1F, 1F).durabilityFactor(2);

        addMaterialStats(CTMaterials.CARDBOARD.id,
                new HeadMaterialStats(100, 6.0F, WOOD, 0F),
                new HandleMaterialStats(-0.2F, 0.2F, 0.2F, -0.5F),
                new LimbMaterialStats(50, 0.2F, -0.4F, 0F),
                new GripMaterialStats(-0.2F, 0F, 0F),
                platingMaterialStats.build(ArmorItem.Type.HELMET),
                platingMaterialStats.build(ArmorItem.Type.CHESTPLATE),
                platingMaterialStats.build(ArmorItem.Type.LEGGINGS),
                platingMaterialStats.build(ArmorItem.Type.BOOTS),
                platingMaterialStats.buildShield(),
                StatlessMaterialStats.BINDING,
                StatlessMaterialStats.MAILLE,
                StatlessMaterialStats.SHIELD_CORE,
                StatlessMaterialStats.ARROW_SHAFT,
                StatlessMaterialStats.ARROW_HEAD,
                StatlessMaterialStats.REPAIR_KIT
        );

        addMaterialStats(CTMaterials.CHOCOLATE.id,
                new HeadMaterialStats(50, 4F, WOOD, 0F),
                new HandleMaterialStats(0F, -0.4F, -0.4F, -0.4F),
                StatlessMaterialStats.BINDING,
                StatlessMaterialStats.REPAIR_KIT
        );

        addMaterialStats(CTMaterials.ROSE_QUARTZ.id,
                new HeadMaterialStats(165, 5.5F, DIAMOND, 3.5F),
                StatlessMaterialStats.ARROW_HEAD,
                StatlessMaterialStats.REPAIR_KIT
        );

        for (Consumer<MaterialStatsProvider> callback : EXTERNAL) {
            callback.accept(this);
        }
    }

    @Override
    public String getName() {
        return "Create Material Stats";
    }
}
