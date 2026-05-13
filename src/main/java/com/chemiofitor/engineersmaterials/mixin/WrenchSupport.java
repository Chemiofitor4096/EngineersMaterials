package com.chemiofitor.engineersmaterials.mixin;

import com.chemiofitor.engineersmaterials.common.modifier.WrenchModifier;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.equipment.wrench.WrenchEventHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.tconstruct.library.tools.item.IModifiable;

@Mixin(WrenchEventHandler.class)
public class WrenchSupport {

    @Inject(
            remap = false,
            method = "useOwnWrenchLogicForCreateBlocks",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock;getLevel()Lnet/minecraft/world/level/Level;",
                    ordinal = 1

            ),
            cancellable = true
    )
    private static void inject(PlayerInteractEvent.RightClickBlock event, CallbackInfo ci) {
        ItemStack stack = event.getItemStack();
        if (WrenchModifier.getWrenchModifier(stack) == 0) {
            ci.cancel();
        }
    }

    @Redirect(
            remap = false,
            method = "useOwnWrenchLogicForCreateBlocks",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/AllTags$AllItemTags;matches(Lnet/minecraft/world/item/Item;)Z"
            )
    )
    private static boolean support(AllTags.AllItemTags instance, Item item) {
        if (item instanceof IModifiable)
            return true;
        return instance.matches(item);
    }
}
