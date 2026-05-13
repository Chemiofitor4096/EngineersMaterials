package com.chemiofitor.engineersmaterials.data.provider.lang;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import com.tterrag.registrate.providers.RegistrateLangProvider;
import net.minecraft.data.PackOutput;

public class CTENUSLang extends CTLang {
    private static RegistrateLangProvider provider;

    public CTENUSLang(PackOutput output) {
        super(output, EngineersMaterials.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {}

    private static void material(CTMaterials material, String  name, String flavor, String encyclopedia) {
        provider.add("material." + material.id.getNamespace() + "." + material.id.getPath(), name);
        provider.add("material." + material.id.getNamespace() + "." + material.id.getPath() + ".flavor", flavor);
        provider.add("material." + material.id.getNamespace() + "." + material.id.getPath() + ".encyclopedia", encyclopedia);
    }

    private static void material(CTMaterials material, String name, String flavor, String encyclopedia, String armor) {
        CTENUSLang.material(material, name, flavor, encyclopedia);
        provider.add("material." + material.id.getNamespace() + "." + material.id.getPath() + ".armor", armor);
    }

    private static void modifier(CTModifiers modifier, String name, String flavor, String encyclopedia) {
        provider.add("modifier." + modifier.id.getNamespace() + "." + modifier.id.getPath(), name);
        provider.add("modifier." + modifier.id.getNamespace() + "." + modifier.id.getPath() + ".flavor", flavor);
        provider.add("modifier." + modifier.id.getNamespace() + "." + modifier.id.getPath() + ".description", encyclopedia);
    }

    public static void add(RegistrateLangProvider provider) {
        CTENUSLang.provider = provider;

        material(CTMaterials.ANDESITE_ALLOY, "Andesite Alloy", "Sturdy Rocks", "It is highly durable, increasing durability, attack damage and projectile damage by 5% per level.It is highly durable, increasing durability, attack damage and projectile damage by 5% per level.");
        material(CTMaterials.ZINC, "Zinc", "Low Damage Rate", "Only 80% probability consumes durability.");
        material(CTMaterials.BRASS, "Brass", "Punk Manufacturing", "It has 5% increasing durability  and 25% multiplying tool repair per level.");
        material(CTMaterials.CHOCOLATE, "Chocolate", "Sweet & Edible", "Can be consumed as a Bar of Chocolate, consuming 15 point of durability per level.");
        material(CTMaterials.CARDBOARD, "Cardboard", "Harmless but Light!", "It takes No Damage with head part, but it has unmatched attack speed and knockback power.", "It is very fragile but writable.");
        material(CTMaterials.ROSE_QUARTZ, "Rose Quartz", "Unique Hard Crystal", "With 10% multiplying attack damage per level (projectile double), it stands out.");

        modifier(CTModifiers.TENACIOUS, "Tenacious", "Solid as a Rock", "Improve aspects of performance!");
        modifier(CTModifiers.RUSTLESS, "Rustless", "Serviceable", "Converts Andesite to Andesite Alloy when breaking blocks.");

        modifier(CTModifiers.PRECISE, "Precise", "Punk", "Durable and Repair-Friendly");
        modifier(CTModifiers.NOURISHING, "Nourishing", "Om Nom Nom", "Smells so good, you cannot resist taking a few bites of your tool");
        modifier(CTModifiers.WEAK, "Weak", "Do it gently!", "No damage can be done.");
        modifier(CTModifiers.ROSE_BLADE, "Rose Blade", "Sharp!", "Tool is so much sharper, dealing more damage!");

        modifier(CTModifiers.GOGGLES, "Engineer's Goggles", "Good partner of engineers!", "Augments your HUD with miscellaneous information about placed components.");
        modifier(CTModifiers.EXTENDO, "Engineer's Extendo", "To Full Extent!", "Increases reach distance of items used in the Main-Hand.");
        modifier(CTModifiers.WRENCH, "Engineer's Wrench", "Click clack", "Multi-purpose tool for working with your kinetic contraptions.");

        modifier(CTModifiers.DIVING_WEIGHTS, "Diving Weights", "Dive with ease!", "Wielder descends more quickly in liquids. Grants the ability to walk and jump underwater. Wielder also is no longer affected by Mechanical Belts.");
        modifier(CTModifiers.AUTOCRUSH, "Autocrush", "Power of the Crushing in your tool!", "Tool automatically crushes all drops, but reduces mining and use speed by 25%");
    }
}
