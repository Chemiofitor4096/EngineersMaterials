package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import slimeknights.tconstruct.library.client.data.material.AbstractMaterialRenderInfoProvider;
import slimeknights.tconstruct.library.materials.definition.MaterialId;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class MaterialRenderInfoProvider extends AbstractMaterialRenderInfoProvider {

    private static final List<Consumer<MaterialRenderInfoProvider>> EXTERNAL = new ArrayList<>();

    /** Register a callback to add render info for externally registered materials. */
    public static void register(Consumer<MaterialRenderInfoProvider> callback) {
        EXTERNAL.add(callback);
    }

    /** Public wrapper around {@link #buildRenderInfo} for external callbacks. */
    public RenderInfoBuilder buildInfo(MaterialId materialId) {
        return buildRenderInfo(materialId);
    }

    public MaterialRenderInfoProvider(PackOutput packOutput, MaterialSpriteProvider materialSprites, ExistingFileHelper helper) {
        super(packOutput, materialSprites, helper);
    }

    @Override
    protected void addMaterialRenderInfo() {
        buildRenderInfo(CTMaterials.ANDESITE_ALLOY.id).color(0xBAC6BF).fallbacks("metal");
        buildRenderInfo(CTMaterials.BRASS.id).color(0xFCD070).fallbacks("metal");
        buildRenderInfo(CTMaterials.ZINC.id).color(0xC1DDCD).fallbacks("metal");

        buildRenderInfo(CTMaterials.CARDBOARD.id).color(0xF4CBA1);
        buildRenderInfo(CTMaterials.ROSE_QUARTZ.id).color(0xF4868C).fallbacks("crystal", "stick");
        buildRenderInfo(CTMaterials.CHOCOLATE.id).color(0xD87458);

        for (Consumer<MaterialRenderInfoProvider> callback : EXTERNAL) {
            callback.accept(this);
        }
    }

    @Override
    public String getName() {
        return "Create Material Render Info";
    }
}
