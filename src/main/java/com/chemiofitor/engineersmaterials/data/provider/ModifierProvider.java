package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.ForgeMod;
import slimeknights.tconstruct.library.data.tinkering.AbstractModifierProvider;
import slimeknights.tconstruct.library.modifiers.modules.behavior.AttributeModule;
import slimeknights.tconstruct.library.modifiers.modules.behavior.RepairModule;
import slimeknights.tconstruct.library.modifiers.modules.build.StatBoostModule;
import slimeknights.tconstruct.library.tools.stat.ToolStats;
import slimeknights.tconstruct.tools.data.ModifierIds;

public class ModifierProvider extends AbstractModifierProvider {
    public ModifierProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    public String getName() {
        return "Create Modifiers";
    }

    @Override
    protected void addModifiers() {
        buildModifier(CTModifiers.ROSE_BLADE.id)
                .addModule(StatBoostModule.multiplyBase(ToolStats.ATTACK_DAMAGE).eachLevel(0.1F))
                .addModule(StatBoostModule.multiplyBase(ToolStats.PROJECTILE_DAMAGE).eachLevel(0.2F))
                .build();
        buildModifier(CTModifiers.TENACIOUS.id)
                .addModule(StatBoostModule.multiplyBase(ToolStats.DURABILITY).eachLevel(0.05F))
                .addModule(StatBoostModule.multiplyBase(ToolStats.ATTACK_DAMAGE).eachLevel(0.05F))
                .addModule(StatBoostModule.multiplyBase(ToolStats.PROJECTILE_DAMAGE).eachLevel(0.05F))
                .build();
        buildModifier(CTModifiers.PRECISE.id)
                .addModule(StatBoostModule.multiplyBase(ToolStats.DURABILITY).eachLevel(0.1F))
                .addModule(RepairModule.builder().eachLevel(0.25f));
        buildModifier(CTModifiers.EXTENDO.id)
                .addModule(AttributeModule.builder(ForgeMod.BLOCK_REACH.get(), AttributeModifier.Operation.ADDITION).slots(EquipmentSlot.CHEST).eachLevel(3))
                .addModule(AttributeModule.builder(ForgeMod.ENTITY_REACH.get(), AttributeModifier.Operation.ADDITION).slots(EquipmentSlot.CHEST).eachLevel(3))
                .addModule(AttributeModule.builder(Attributes.ATTACK_SPEED, AttributeModifier.Operation.MULTIPLY_BASE).slots(EquipmentSlot.CHEST).eachLevel(-0.5f));
    }
}
