package com.chemiofitor.engineersmaterials.data.provider.lang;

import com.chemiofitor.engineersmaterials.EngineersMaterials;
import com.chemiofitor.engineersmaterials.index.CTMaterials;
import com.chemiofitor.engineersmaterials.index.CTModifiers;
import net.minecraft.data.PackOutput;

public class CTZHCNLang extends CTLang  {
    public CTZHCNLang(PackOutput output) {
        super(output, EngineersMaterials.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        // Modifier
        add(CTMaterials.ANDESITE_ALLOY, "安山合金", "安如顽石", "每级获得5%的耐久加成，攻击伤害加成和投掷物伤害加成。");
        add(CTMaterials.ZINC, "锌", "低伤害率", "在掉落物中将安山岩转换为安山合金");
        add(CTMaterials.BRASS, "黄铜", "朋克制造", "每级获得10%的耐久加成和25%的修复加成。");
        add(CTMaterials.CHOCOLATE, "巧克力", "甜甜可口", "可当作巧克力棒食用，每级消耗15点耐久");
        add(CTMaterials.CARDBOARD, "纸板", "无伤但超轻!", "作为主要部件时无伤害，但有高攻击速度和击退加成。", "作为盔甲材料时非常脆弱。");
        add(CTMaterials.ROSE_QUARTZ, "玫瑰石英", "独特的坚硬晶体", "每级获得10%的攻击伤害加成（远程翻倍），这让它脱颖而出。");

        add(CTModifiers.TENACIOUS, "坚韧", "坚如磐石", "提高各方面性能");
        add(CTModifiers.RUSTLESS, "不锈", "耐用", "在掉落物中将安山岩转换为安山合金");

        add(CTModifiers.PRECISE, "精密", "蒸汽朋克", "耐用且利于修理");
        add(CTModifiers.NOURISHING, "滋补", "吧唧吧唧", "闻起来真香，香得让你忍不住啃工具几口");
        add(CTModifiers.WEAK, "疲软", "轻点！", "无法造成伤害");
        add(CTModifiers.ROSE_BLADE, "玫刃", "利刃出鞘！", "使工具锋芒逼人，摧枯拉朽");

        add(CTModifiers.GOGGLES, "工程师护目镜", "工程师的得力搭档！", "在您的HUD中增加关于已放置组件的各项信息");
        add(CTModifiers.EXTENDO, "工程师伸缩手", "伸展无界！", "增加3格触及范围，但会降低50%攻击速度。");
        add(CTModifiers.WRENCH, "工程师扳手", "咔嗒作响", "用于调试机械元件的多功能工具");

        add(CTModifiers.DIVING_WEIGHTS, "潜水配重", "畅潜无阻！", "佩戴者在液体中下降速度加快，获得水下行走与跳跃的能力，且不再受传送带的影响。");
        add(CTModifiers.AUTOCRUSH, "自动粉碎", "粉碎之力蕴于工具之中！", "自动粉碎所有掉落物，但会降低25%的挖掘和使用速度。");

        // Item
        add("item.engineersmaterials.crushed_cobalt_ore", "粉碎钴矿石");
    }
}