package com.chemiofitor.engineersmaterials.data.provider;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTItems;
import com.chemiofitor.engineersmaterials.index.CTMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.crafting.CompoundIngredient;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.mantle.recipe.cooking.CookingRecipeBuilder;
import slimeknights.tconstruct.common.TinkerTags;
import slimeknights.tconstruct.fluids.TinkerFluids;
import slimeknights.tconstruct.library.data.recipe.IMaterialRecipeHelper;
import slimeknights.tconstruct.library.recipe.FluidValues;
import slimeknights.tconstruct.library.recipe.casting.ItemCastingRecipeBuilder;
import slimeknights.tconstruct.library.recipe.melting.IMeltingContainer.OreRateType;
import slimeknights.tconstruct.library.recipe.melting.MeltingRecipeBuilder;
import slimeknights.tconstruct.library.recipe.modifiers.adding.ModifierRecipeBuilder;
import slimeknights.tconstruct.library.tools.SlotType;
import slimeknights.tconstruct.shared.TinkerMaterials;
import slimeknights.tconstruct.shared.block.SlimeType;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.tools.data.ModifierIds;
import slimeknights.tconstruct.tools.data.material.MaterialIds;

import java.util.function.Consumer;

public class CTRecipeProvider extends RecipeProvider implements IConditionBuilder, IMaterialRecipeHelper {
    public CTRecipeProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        addCastingRecipes(consumer);
        addMaterials(consumer);
        addMeltingRecipes(consumer);
        addModifierRecipes(consumer);
        addSmeltingRecipes(consumer);
    }

    protected void addSmeltingRecipes(Consumer<FinishedRecipe> consumer) {
        String smeltingPrefix = "smelting/";
        String blastingPrefix = "blasting/";

        var cobaltRecipe = CookingRecipeBuilder.builder(TinkerMaterials.cobalt.getIngot())
            .requires(Ingredient.of(CTItems.CRUSHED_COBALT.get()))
            .experience(1.0f);

        cobaltRecipe.saveSmelting(consumer, location(smeltingPrefix + "cobalt_from_crushed_ore"));
        cobaltRecipe.saveBlasting(consumer, location(blastingPrefix + "cobalt_from_crushed_ore"));
    }

    protected void addCastingRecipes(Consumer<FinishedRecipe> consumer) {
        String prefix = "casting/";
        
        ItemCastingRecipeBuilder.basinRecipe(AllBlocks.BRASS_CASING.get())
            .setCast(AllTags.AllItemTags.STRIPPED_LOGS.tag, true)
            .setFluidAndTime(new FluidStack(TinkerFluids.moltenBrass.get(), 90))
            .save(consumer, location(prefix + "brass_casing_from_stripped_logs"));

        ItemCastingRecipeBuilder.basinRecipe(AllBlocks.BRASS_CASING.get())
            .setCast(AllTags.AllItemTags.STRIPPED_WOOD.tag, true)
            .setFluidAndTime(new FluidStack(TinkerFluids.moltenBrass.get(), 90))
            .save(consumer, location(prefix + "brass_casing_from_stripped_wood"));

        ItemCastingRecipeBuilder.basinRecipe(AllBlocks.COPPER_CASING.get())
            .setCast(AllTags.AllItemTags.STRIPPED_LOGS.tag, true)
            .setFluidAndTime(new FluidStack(TinkerFluids.moltenCopper.get(), 90))
            .save(consumer, location(prefix + "copper_casing_from_stripped_logs"));

        ItemCastingRecipeBuilder.basinRecipe(AllBlocks.COPPER_CASING.get())
            .setCast(AllTags.AllItemTags.STRIPPED_WOOD.tag, true)
            .setFluidAndTime(new FluidStack(TinkerFluids.moltenCopper.get(), 90))
            .save(consumer, location(prefix + "copper_casing_from_stripped_wood"));
    }

    private void addMeltingRecipes(Consumer<FinishedRecipe> consumer) {
        String prefix = "melting/";

        MeltingRecipeBuilder.melting(Ingredient.of(CTItems.CRUSHED_COBALT), TinkerFluids.moltenCobalt, FluidValues.INGOT)
            .setOre(OreRateType.METAL, OreRateType.GEM)
            .addByproduct(new FluidStack(TinkerFluids.moltenDiamond.get(), FluidValues.GEM_SHARD))
            .save(consumer, location(prefix + "crushed_raw_cobalt_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_SILVER), TinkerFluids.moltenSilver, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_silver_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_TIN), TinkerFluids.moltenTin, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_tin_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_URANIUM), TinkerFluids.moltenUranium, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_uranium_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_ZINC), TinkerFluids.moltenZinc, FluidValues.INGOT)
            .setOre(OreRateType.METAL, OreRateType.METAL)
            .addByproduct(new FluidStack(TinkerFluids.moltenCopper.get(), 30))
            .save(consumer, location(prefix + "crushed_raw_zinc_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_NICKEL), TinkerFluids.moltenNickel, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_nickel_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_PLATINUM), TinkerFluids.moltenPlatinum, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_platinum_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_BAUXITE), TinkerFluids.moltenAluminum, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_aluminum_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_COPPER), TinkerFluids.moltenCopper, FluidValues.INGOT)
            .setOre(OreRateType.METAL, OreRateType.METAL)
            .addByproduct(new FluidStack(TinkerFluids.moltenGold.get(), 30))
            .save(consumer, location(prefix + "crushed_raw_copper_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_GOLD), TinkerFluids.moltenGold, FluidValues.INGOT)
            .setOre(OreRateType.METAL, OreRateType.METAL)
            .addByproduct(new FluidStack(TinkerFluids.moltenCobalt.get(), 30))
            .save(consumer, location(prefix + "crushed_raw_gold_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_IRON), TinkerFluids.moltenIron, FluidValues.INGOT)
            .setOre(OreRateType.METAL, OreRateType.METAL)
            .addByproduct(new FluidStack(TinkerFluids.moltenSteel.get(), 30))
            .save(consumer, location(prefix + "crushed_raw_iron_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_LEAD), TinkerFluids.moltenLead, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_lead_melting"));

        MeltingRecipeBuilder.melting(Ingredient.of(AllItems.CRUSHED_OSMIUM), TinkerFluids.moltenOsmium, FluidValues.INGOT)
            .setOre(OreRateType.METAL)
            .save(consumer, location(prefix + "crushed_raw_osmium_melting"));
    }

    private void addMaterials(Consumer<FinishedRecipe> consumer) {
        String prefix = "material/";

        materialRecipe(consumer, CTMaterials.ANDESITE_ALLOY.id, Ingredient.of(AllItems.ANDESITE_ALLOY), 1, 1, prefix + "andesite_alloy/ingot");
        materialRecipe(consumer, CTMaterials.ANDESITE_ALLOY.id, Ingredient.of(AllBlocks.ANDESITE_ALLOY_BLOCK), 9, 1, prefix + "andesite_alloy/block");
        materialComposite(consumer, MaterialIds.andesite, CTMaterials.ANDESITE_ALLOY.id, TinkerFluids.moltenIron, 10, prefix + "andesite_alloy/andesite_composite");

        materialRecipe(consumer, CTMaterials.CHOCOLATE.id, Ingredient.of(AllItems.BAR_OF_CHOCOLATE), 1, 1, prefix + "chocolate/ingot");

        materialRecipe(consumer, CTMaterials.ZINC.id, Ingredient.of(AllItems.ZINC_INGOT), 1, 1, prefix + "zinc/ingot");
        materialRecipe(consumer, CTMaterials.ZINC.id, Ingredient.of(AllBlocks.ZINC_BLOCK), 9, 1, prefix + "zinc/block");
        materialMeltingCasting(consumer, CTMaterials.ZINC.id, TinkerFluids.moltenZinc, prefix + "zinc/fluid");

        materialRecipe(consumer, CTMaterials.BRASS.id, Ingredient.of(AllItems.BRASS_INGOT), 1, 1, prefix + "brass/ingot");
        materialRecipe(consumer, CTMaterials.BRASS.id, Ingredient.of(AllBlocks.BRASS_BLOCK), 9, 1, prefix + "brass/block");
        materialMeltingCasting(consumer, CTMaterials.BRASS.id, TinkerFluids.moltenBrass, prefix + "brass/fluid");

        materialRecipe(consumer, CTMaterials.CARDBOARD.id, Ingredient.of(AllItems.CARDBOARD), 1, 1, prefix + "cardboard/item");
        materialRecipe(consumer, CTMaterials.CARDBOARD.id, Ingredient.of(AllBlocks.CARDBOARD_BLOCK), 4, 1, prefix + "cardboard/block");

        materialRecipe(consumer, CTMaterials.ROSE_QUARTZ.id, Ingredient.of(AllItems.ROSE_QUARTZ), 1, 1, prefix + "rose_quartz/gem");    
        materialRecipe(consumer, CTMaterials.ROSE_QUARTZ.id, Ingredient.of(AllItems.POLISHED_ROSE_QUARTZ), 1, 1, prefix + "rose_quartz/polished_gem");
    }

    private void addModifierRecipes(Consumer<FinishedRecipe> consumer) {
        upgradeRecipes(consumer);
        slotlessRecipes(consumer);
        abilityRecipes(consumer);
    }

    private void upgradeRecipes(Consumer<FinishedRecipe> consumer) {
        String prefix = "modifier/upgrades/";
        String upgradeSalvage = prefix + "salvage/";

        ModifierRecipeBuilder.modifier(CTModifiers.DIVING_WEIGHTS.id)
                .addInput(AllItems.ANDESITE_ALLOY)
                .addInput(AllItems.ANDESITE_ALLOY)
                .addInput(Items.IRON_NUGGET)
                .addInput(Items.IRON_NUGGET)
                .exactLevel(1)
                .setSlots(SlotType.UPGRADE, 1)
                .setTools(TinkerTags.Items.BOOTS)
                .disallowCrystal()
                .save(consumer, location(prefix + "diving_weights"));
        
        ModifierRecipeBuilder.modifier(CTModifiers.EXTENDO.id)
                .addInput(AllItems.EXTENDO_GRIP)
                .addInput(AllItems.EXTENDO_GRIP)
                .addInput(AllBlocks.COGWHEEL)
                .addInput(AllBlocks.LARGE_COGWHEEL)
                .exactLevel(1)
                .setSlots(SlotType.UPGRADE, 2)
                .setTools(TinkerTags.Items.CHESTPLATES)
                .disallowCrystal()
                .save(consumer, location(prefix + "extendo"));

        ModifierRecipeBuilder.modifier(ModifierIds.experienced)
                .addInput(AllBlocks.EXPERIENCE_BLOCK)
                .setMaxLevel(5) // max +250%
                .setSlots(SlotType.UPGRADE, 1)
                .setTools(ingredientFromTags(TinkerTags.Items.MELEE, TinkerTags.Items.HARVEST, TinkerTags.Items.LAUNCHERS, TinkerTags.Items.LEGGINGS))
                .saveSalvage(consumer, prefix(ModifierIds.experienced, upgradeSalvage))
                .save(consumer, prefix(ModifierIds.experienced, prefix));
    }

    private void slotlessRecipes(Consumer<FinishedRecipe> consumer) {
        String prefix = "modifier/slotless/";

        ModifierRecipeBuilder.modifier(CTModifiers.GOGGLES.id)
                .addInput(AllItems.GOGGLES)
                .exactLevel(1)
                .setTools(TinkerTags.Items.HELMETS)
                .disallowCrystal()
                .save(consumer, location(prefix + "goggles"));
    }

    private void abilityRecipes(Consumer<FinishedRecipe> consumer) {
        String prefix = "modifier/ability/";

        ModifierRecipeBuilder.modifier(CTModifiers.WRENCH.id)
                .addInput(AllItems.WRENCH)
                .exactLevel(1)
                .setSlots(SlotType.ABILITY, 1)
                .setTools(TinkerTags.Items.HELD)
                .disallowCrystal()
                .save(consumer, location(prefix + "wrench"));

        ModifierRecipeBuilder.modifier(CTModifiers.AUTOCRUSH.id)
                .addInput(AllBlocks.CRUSHING_WHEEL)
                .addInput(AllBlocks.CRUSHING_WHEEL)
                .addInput(Tags.Items.INGOTS)
                .addInput(AllBlocks.COGWHEEL)
                .addInput(AllBlocks.LARGE_COGWHEEL)
                .exactLevel(1)
                .setSlots(SlotType.ABILITY, 1)
                .setTools(Ingredient.of(TinkerTools.pickaxe))
                .disallowCrystal()
                .save(consumer, location(prefix + "autocrush"));
    }

    @Override
    public String getModId() {
        return EngineersMaterials.MODID;
    }

    @SafeVarargs
    private static Ingredient ingredientFromTags(TagKey<Item>... tags) {
        Ingredient[] tagIngredients = new Ingredient[tags.length];
        for (int i = 0; i < tags.length; i++) {
            tagIngredients[i] = Ingredient.of(tags[i]);
        }
        return CompoundIngredient.of(tagIngredients);
    }
}