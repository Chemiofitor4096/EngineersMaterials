package com.chemiofitor.engineersmaterials.index;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.common.modifier.*;
import net.minecraftforge.eventbus.api.IEventBus;
import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.modifiers.ModifierId;
import slimeknights.tconstruct.library.modifiers.util.ModifierDeferredRegister;
import slimeknights.tconstruct.library.modifiers.util.StaticModifier;

import java.util.function.Supplier;

public enum CTModifiers {
    TENACIOUS("tenacious"), // Andesite Alloy
    RUSTLESS("rustless", RustlessModifier::new), // Zinc
    WEAK("weak", WeakModifier::new), // Cardboard
    NOURISHING("nourishing", NourishingModifier::new), // Chocolate
    ROSE_BLADE("rose_blade"), // Rose Quartz
    PRECISE("precise"), // Brass

    GOGGLES("goggles", GogglesModifier::new),
    WRENCH("wrench", WrenchModifier::new),
    EXTENDO("extendo"),
    DIVING_WEIGHTS("diving_weights", DivingWeightsModifier::new),
    AUTOCRUSH("autocrush", AutoCrushModifier::new),
    ;
    public final ModifierId id;
    public final StaticModifier<? extends Modifier> modifier;

    CTModifiers(String id) {
        this.id = new ModifierId(EngineersMaterials.MODID, id);
        this.modifier = new StaticModifier<>(this.id);
    }

    CTModifiers(String id, Supplier<Modifier> modifier) {
        this.id = new ModifierId(EngineersMaterials.MODID, id);
        this.modifier = Registry.MODIFIERS.register(id, modifier);
    }

    private static class Registry {
        private static final ModifierDeferredRegister MODIFIERS = ModifierDeferredRegister.create(EngineersMaterials.MODID);
    }

    public static void register(IEventBus bus) {
        Registry.MODIFIERS.register(bus);
    }
}
