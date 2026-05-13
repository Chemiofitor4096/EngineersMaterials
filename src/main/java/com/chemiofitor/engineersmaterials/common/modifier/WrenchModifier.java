package com.chemiofitor.engineersmaterials.common.modifier;

import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.world.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.impl.NoLevelsModifier;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

public class WrenchModifier extends NoLevelsModifier {
    public static int getWrenchModifier(ItemStack stack) {
        if (stack.getItem() instanceof IModifiable) {
            ToolStack tool = ToolStack.from(stack.copy());
            return tool.getModifier(CTModifiers.WRENCH.id).getLevel();
        }
        return 0;
    }
}
