# Engineers' Materials（工程师材料）

[**English**](README.md)

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-orange)
![Forge](https://img.shields.io/badge/Forge-47.1.33-yellow)
![Version](https://img.shields.io/badge/Version-1.0.2-blue)
![License](https://img.shields.io/badge/License-MIT-green)

一个将 **Create（机械动力）** 的材料与工程师装备带入 **Tinkers' Construct（匠魂）** 的附属模组。

---

## 特性

- 🧪 **6 种新材料**：安山合金、锌、纸板、巧克力、玫瑰石英、黄铜，均可用于匠魂的工具与盔甲。
- 🔧 **11 个新修饰符**：6 个材料专属修饰符 + 5 个工程师修饰符（复刻 Create 的工程师装备效果）。
- ⚙️ **Create 深度联动**：
  - 钴矿石/粗钴的粉碎与洗涤配方（产出钴粒与下界合金碎片）。
  - 面团 + 染料合成匠魂史莱姆球。
  - 佩戴匠魂装备即可获得 Create 护目镜、扳手、潜水靴的效果。
- 🌐 **中英双语**：`en_us` 与 `zh_cn` 全量翻译，数据生成自动产出。

---

## 材料

模组为匠魂引入了来自 Create 世界的 **6 种材料**：

| 材料 | 材料 ID | 等级 | 部件打造 | 关联修饰符 | 特色 |
|---|---|---|---|---|---|
| 安山合金 Andesite Alloy | `andesite_alloy` | 2 | ✅ | 坚韧 Tenacious | 全属性小幅加成，耐久 220 / 攻击 5.5 |
| 锌 Zinc | `zinc` | 2 | ❌（来自 Create） | 不锈 Rustless | 挖掘掉落物中将安山岩转为安山合金 |
| 纸板 Cardboard | `cardboard` | 2 | ✅ | 疲软 Weak | 无伤害但极快，自带潜行能力 |
| 巧克力 Chocolate | `chocolate` | 2 | ✅ | 滋补 Nourishing | 可直接食用，甜甜可口 |
| 玫瑰石英 Rose Quartz | `rose_quartz` | 3 | ✅ | 玫刃 Rose Blade | 钻石级挖掘，远程伤害翻倍 |
| 黄铜 Brass | `brass` | 3 | ❌（来自 Create） | 精密 Precise | 耐久 600 / 攻击 6.0，易修复 |

> 「部件打造」为否的材料由 Create 获取，可在工具装配台使用。

---

## 修饰符

### 材料修饰符（随材料自动获得）

| 修饰符 | ID | 来源材料 | 效果 |
|---|---|---|---|
| 坚韧 Tenacious | `tenacious` | 安山合金 | 每级 +5% 耐久、+5% 近战伤害、+5% 投掷物伤害 |
| 不锈 Rustless | `rustless` | 锌 | 挖掘掉落物中将安山岩转为安山合金，每级 20% 概率 |
| 疲软 Weak | `weak` | 纸板 | 攻击伤害降至最低，无法造成伤害 |
| 滋补 Nourishing | `nourishing` | 巧克力 | 右键食用工具恢复饥饿，每级 +1 饥饿 / +0.4 饱和度、消耗 15 耐久；若同时拥有「烈焰」修饰符会被点燃 |
| 玫刃 Rose Blade | `rose_blade` | 玫瑰石英 | 每级 +10% 近战伤害、+20% 投掷物伤害 |
| 精密 Precise | `precise` | 黄铜 | 每级 +10% 耐久、+25% 修复效率 |

### 工程师修饰符（复刻 Create 的工程师装备）

| 修饰符 | ID | 装备部位 | 效果 |
|---|---|---|---|
| 工程师护目镜 Engineer's Goggles | `goggles` | 头盔 | 在 HUD 显示已放置组件的各项信息，等效 Create 护目镜 |
| 工程师扳手 Engineer's Wrench | `wrench` | 工具 | 工具可作为 Create 扳手调试机械元件 |
| 工程师伸缩手 Engineer's Extendo | `extendo` | 胸甲 | +3 方块/实体触及距离，代价为 -50% 攻击速度 |
| 潜水配重 Diving Weights | `diving_weights` | 靴子 | 液体中加速下潜、可在水下行走跳跃，且不受传送带影响 |
| 自动粉碎 Autocrush | `autocrush` | 工具 | 自动粉碎所有掉落物（支持粉碎/研磨配方），每粉碎 1 件消耗 5 耐久，-25% 挖掘与使用速度 |

---

## 物品与配方

- **粉碎钴矿石 Crushed Cobalt Ore**（`crushed_cobalt_ore`）：加入 Create 的创造模式物品栏。

### Create 联动配方

| 类型 | 输入 | 输出 |
|---|---|---|
| 粉碎 Crushing | 下界钴矿石 | 粉碎钴矿石（2.25×） |
| 粉碎 Crushing | 粗钴（`forge:raw_materials/cobalt`） | 粉碎钴矿石 |
| 粉碎 Crushing | 粗钴块 | 粉碎钴矿石 |
| 洗涤 Washing | 粉碎钴矿石 | 钴粒 + 25% 概率产出下界合金碎片 |
| 混合 Mixing | 面团 + 青色染料 + 水 | 天空史莱姆球 |
| 混合 Mixing | 面团 + 橙色染料 + 熔融烈焰血 | 灵液史莱姆球 |
| 混合 Mixing | 面团 + 紫色染料 + 熔融末影 | 末影史莱姆球 |

### 匠魂熔化配方

所有粉碎矿石均可作为匠魂 `ore_melting` 配方熔化——产出随熔化机器缩放（熔化炉 / 熔炼炉约 1.33 锭/矿石；铸造厂 1 锭/矿石）。

| 输入 | 输出 | 副产物 |
|---|---|---|
| 粉碎钴矿石 Crushed Cobalt Ore | 熔融钴 | 熔融钻石 |
| 粉碎银矿 Crushed Raw Silver | 熔融银 | — |
| 粉碎锡矿 Crushed Raw Tin | 熔融锡 | — |
| 粉碎铀矿 Crushed Raw Uranium | 熔融铀 | — |
| 粉碎锌矿 Crushed Raw Zinc | 熔融锌 | 熔融铜 |
| 粉碎镍矿 Crushed Raw Nickel | 熔融镍 | — |
| 粉碎铂矿 Crushed Raw Platinum | 熔融铂 | — |
| 粉碎铝土矿 Crushed Raw Bauxite | 熔融铝 | — |
| 粉碎铜矿 Crushed Raw Copper | 熔融铜 | 熔融金 |
| 粉碎金矿 Crushed Raw Gold | 熔融金 | 熔融钴 |
| 粉碎铁矿 Crushed Raw Iron | 熔融铁 | 熔融钢 |
| 粉碎铅矿 Crushed Raw Lead | 熔融铅 | — |
| 粉碎锇矿 Crushed Raw Osmium | 熔融锇 | — |

---

## Create 集成

模组通过 Mixin 与数据生成实现深度联动：

| 集成点 | 实现方式 | 效果 |
|---|---|---|
| 扳手逻辑 | `WrenchSupport` (mixin) | 带「工程师扳手」修饰符的匠魂工具可触发 Create 扳手的机械调试逻辑 |
| 潜水靴 | `DivingBootsModification` (mixin) | 带「潜水配重」修饰符的匠魂靴子被 Create 视为潜水靴 |
| 纸板护甲 | `TinkerCardboardArmorSupport` (mixin) | 全纸板材质的匠魂护甲触发 Create 纸板护甲潜行效果 |
| 纸板潜行覆盖层 | `TinkerCardboardArmorOverlay` (mixin, 客户端) | 匠魂纸板头盔渲染 Create 的潜行 HUD 覆盖层（可在配置中关闭） |

---

## 配置

客户端配置（`config/engineersmaterials-client.toml`）：

| 选项 | 默认值 | 说明 |
|---|---|---|
| `enableCardboardArmorOverlay` | `true` | 是否启用纸板护甲的 HUD 覆盖层 |

---

## 环境要求

| 依赖 | 版本 | 必需 |
|---|---|---|
| Minecraft | 1.20.1 | ✅ |
| Forge | 47.1.33（`[47,)`） | ✅ |
| Create | 6.0.8（`[6.0.8,6.0.9)`） | ✅ |
| Tinkers' Construct | 3.11.2.166 | ✅ |
| Mantle | 1.11.104 | ✅ |
| Flywheel | 1.0.4-243 | 运行时 |
| Ponder | 1.0.81 | 运行时 |
| JEI | 15.20.0.129 | 可选（编译期集成） |
| Curios | 5.3.1 | 可选 |

---

## 开发构建

### 前置

- JDK 17
- Gradle（使用仓库自带 `gradlew`）

### 常用命令

```bash
# 构建模组 jar（输出到 build/libs/）
gradlew build

# 运行客户端
gradlew runClient

# 运行服务端
gradlew runServer

# 运行数据生成（输出到 src/generated/resources/）
gradlew runData

# 清理
gradlew clean
```

### 数据生成

模组优先使用数据生成（Data Generation），材料与修饰符的数据全部由代码驱动：

- **材料**：定义（`MaterialDataProvider`）、属性（`MaterialStatsProvider`）、特性（`MaterialTraitDataProvider`）、渲染（`MaterialRenderInfoProvider`）、贴图（`MaterialSpriteProvider`）、标签（`MaterialTagProvider`）
- **修饰符**：定义与效果（`ModifierProvider`）、标签（`ModifierTagProvider`）
- **配方**：粉碎（`CTCrushingGen`）、洗涤（`CTWashingGen`）、混合（`CTMixingGen`）
- **语言**：`en_us`（`CTENUSLang`）、`zh_cn`（`CTZHCNLang`）

### 项目结构

```
src/main/java/com/chemiofitor/engineersmaterials/
├── EngineersMaterials.java      # 主类（CreateRegistrate 入口）
├── CTConfigs.java               # 配置系统
├── common/
│   ├── modifier/                # 修饰符实现（7 个 Java 类）
│   └── module/                  # 物品容器实现（粉碎配方查询用）
├── data/
│   ├── CTClient.java            # 客户端配置
│   └── provider/                # 数据提供者（材料/修饰符/语言/配方）
├── index/                       # 注册索引（材料/修饰符/物品/方块/标签）
└── mixin/                       # Create 集成 Mixin（4 个）
```

---

## 兼容性

- 加载器：Forge（`[47,)`），单端/双端均可运行。
- 数据包/资源包：材料与配方由数据生成产出，支持覆盖与扩展。
- 扩展 API：`CTMaterials`、`MaterialStatsProvider`、`MaterialTraitDataProvider` 均提供 `register(...)` 静态方法，允许附属模组在不修改本模组的情况下注册新材料。

---

## 发布

- GitHub：[Chemiofitor4096/engineersmaterials](https://github.com/Chemiofitor4096/engineersmaterials)
- Maven：发布至 `mavenLocal` 与 Kessoku Maven（`https://maven.kessokuteatime.work/releases`）

---

## 许可

本项目以 **MIT License** 开源。详见 [LICENSE](LICENSE)。
