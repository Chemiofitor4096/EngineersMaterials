package com.chemiofitor.engineersmaterials.common.modifier;

import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.impl.NoLevelsModifier;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

public class GogglesModifier extends NoLevelsModifier {
    public static boolean isWearingGoggles(Player player) {
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        if (head.getItem() instanceof IModifiable) {
            ToolStack tool = ToolStack.from(head.copy());
            return tool.getModifier(CTModifiers.GOGGLES.id).getLevel() > 0;
        }
        return false;
    }
}
