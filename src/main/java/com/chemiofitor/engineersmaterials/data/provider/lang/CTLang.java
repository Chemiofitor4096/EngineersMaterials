package com.chemiofitor.engineersmaterials.data.provider.lang;

import com.chemiofitor.engineersmaterials.index.CTMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public abstract class CTLang extends LanguageProvider {
    public CTLang(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    public void add(CTMaterials material, String name, String flavor, String encyclopedia) {
        add("material." + material.id.getNamespace() + "." + material.id.getPath(), name);
        add("material." + material.id.getNamespace() + "." + material.id.getPath() + ".flavor", flavor);
        add("material." + material.id.getNamespace() + "." + material.id.getPath() + ".encyclopedia", encyclopedia);
    }

    public void add(CTMaterials material, String name, String flavor, String encyclopedia, String armor) {
        add(material, name, flavor, encyclopedia);
        add("material." + material.id.getNamespace() + "." + material.id.getPath() + ".armor", armor);
    }

    public void add(CTModifiers modifier, String name, String flavor, String encyclopedia) {
        add("modifier." + modifier.id.getNamespace() + "." + modifier.id.getPath(), name);
        add("modifier." + modifier.id.getNamespace() + "." + modifier.id.getPath() + ".flavor", flavor);
        add("modifier." + modifier.id.getNamespace() + "." + modifier.id.getPath() + ".description", encyclopedia);
    }
}
