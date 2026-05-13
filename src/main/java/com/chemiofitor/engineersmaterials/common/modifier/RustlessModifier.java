package com.chemiofitor.engineersmaterials.common.modifier;

import com.simibubi.create.AllItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootContext;
import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.Iterator;
import java.util.List;

public class RustlessModifier extends Modifier implements ProcessLootModifierHook {

    @Override
    protected void registerHooks(ModuleHookMap.Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.PROCESS_LOOT);
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        Level world = context.getLevel();
        if (generatedLoot.isEmpty()) {
            return;
        }
        int level = modifier.getLevel();
        if (level <= 0) {
            return;
        }

        float chance = level * 0.2F;
        int alloyCount = 0;

        Iterator<ItemStack> iterator = generatedLoot.iterator();
        while (iterator.hasNext()) {
            ItemStack stack = iterator.next();
            if (stack.is(Items.ANDESITE)) {
                iterator.remove();
                if (world.random.nextFloat() < chance) {
                    alloyCount++;
                }
            }
        }

        if (alloyCount > 0) {
            generatedLoot.add(new ItemStack(AllItems.ANDESITE_ALLOY.get(), alloyCount));
        }
    }
}
