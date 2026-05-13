package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import slimeknights.tconstruct.library.data.tinkering.AbstractModifierTagProvider;

import static slimeknights.tconstruct.common.TinkerTags.Modifiers.*;

public class ModifierTagProvider extends AbstractModifierTagProvider {
    public ModifierTagProvider(PackOutput packOutput, ExistingFileHelper existingFileHelper) {
        super(packOutput, EngineersMaterials.MODID, existingFileHelper);
    }

    @Override
    protected void addTags() {
        this.tag(CHESTPLATE_UPGRADES).add(CTModifiers.EXTENDO.id);
        this.tag(BOOT_UPGRADES).add(CTModifiers.DIVING_WEIGHTS.id);

        this.tag(SLOTLESS).add(CTModifiers.GOGGLES.id);

        this.tag(HARVEST_ABILITIES).add(CTModifiers.AUTOCRUSH.id);
        this.tag(GENERAL_ABILITIES).add(CTModifiers.WRENCH.id);
    }

    @Override
    public String getName() {
        return "Create Modifier Tag";
    }
}
