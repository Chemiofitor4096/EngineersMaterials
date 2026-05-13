package com.chemiofitor.engineersmaterials.common.modifier;

import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.impl.NoLevelsModifier;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

public class DivingWeightsModifier extends NoLevelsModifier {
    public static boolean hasDivingWeights(LivingEntity entity) {
        ItemStack feet = entity.getItemBySlot(EquipmentSlot.FEET);
        if (feet.getItem() instanceof IModifiable) {
            ToolStack tool = ToolStack.from(feet.copy());
            return tool.getModifier(CTModifiers.DIVING_WEIGHTS.id).getLevel() > 0;
        }
        return false;
    }
}
