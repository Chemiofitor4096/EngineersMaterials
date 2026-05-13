package com.chemiofitor.engineersmaterials.index;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import slimeknights.tconstruct.library.materials.definition.MaterialId;

public enum CTMaterials {
    ANDESITE_ALLOY("andesite_alloy", true, 2),
    ZINC("zinc", false, 2),
    CARDBOARD("cardboard", true, 2),
    CHOCOLATE("chocolate", true, 2),
    ROSE_QUARTZ("rose_quartz", true, 3),
    BRASS("brass", false, 3),
    ;
    public final MaterialId id;

    public final boolean craftable;
    public final int tier;

    CTMaterials(String id, boolean craftable, int tier) {
        this.id = new MaterialId(EngineersMaterials.MODID, id);
        this.craftable = craftable;
        this.tier = tier;
    }
}
