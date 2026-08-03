package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTMaterials;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraftforge.common.data.ExistingFileHelper;
import slimeknights.tconstruct.common.TinkerTags;
import slimeknights.tconstruct.library.data.tinkering.AbstractMaterialTagProvider;
import slimeknights.tconstruct.library.materials.definition.IMaterial;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class MaterialTagProvider extends AbstractMaterialTagProvider {

    private static final List<Consumer<MaterialTagProvider>> EXTERNAL = new ArrayList<>();

    /** Register a callback to add tags for externally registered materials. */
    public static void register(Consumer<MaterialTagProvider> callback) {
        EXTERNAL.add(callback);
    }

    /** Public wrapper around the protected {@code tag} method for external callbacks. */
    public TagAppender<IMaterial> buildTag(TagKey<IMaterial> tagKey) {
        return this.tag(tagKey);
    }

    public MaterialTagProvider(PackOutput packOutput, ExistingFileHelper existingFileHelper) {
        super(packOutput, EngineersMaterials.MODID, existingFileHelper);
    }

    @Override
    protected void addTags() {
        tag(TinkerTags.Materials.NETHER_GATED).add(
                CTMaterials.ROSE_QUARTZ.id
        );

        tag(TinkerTags.Materials.GENERAL).add(
                CTMaterials.ANDESITE_ALLOY.id,
                CTMaterials.ZINC.id,
                CTMaterials.BRASS.id,
                CTMaterials.CARDBOARD.id,
                CTMaterials.ROSE_QUARTZ.id,
                CTMaterials.CHOCOLATE.id
        );

        tag(TinkerTags.Materials.HARVEST).add(
                CTMaterials.ANDESITE_ALLOY.id,
                CTMaterials.ZINC.id,
                CTMaterials.BRASS.id
        );

        tag(TinkerTags.Materials.MELEE).add(
                CTMaterials.ROSE_QUARTZ.id
        );

        tag(TinkerTags.Materials.LIGHT).add(
                CTMaterials.CARDBOARD.id
        );

        for (Consumer<MaterialTagProvider> callback : EXTERNAL) {
            callback.accept(this);
        }
    }

    @Override
    public String getName() {
        return "Create Material Tag";
    }
}
