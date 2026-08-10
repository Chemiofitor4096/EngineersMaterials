# Changelog

All notable changes to this project are documented in this file.

## [1.0.3] - 2026-08-07

### Fixed
- Fixed the **Tenacious** modifier icon path typo (`andistie_alloy` → `andesite_alloy`) in `modifier_icons.json`, which caused a missing texture in the Tinkers' Construct book.
- Added mandatory `tconstruct` (`[3.11,)`) and `mantle` (`[1.11,)`) dependency declarations to `mods.toml`. Previously they were undeclared despite direct code usage, causing a class-loading crash instead of a friendly error when Tinkers' Construct was absent.

## [1.0.2] - 2026-08-04

### Added
- New melting recipe for `engineersmaterials:crushed_cobalt_ore`, yielding Molten Cobalt with a Molten Diamond byproduct.

### Changed
- All 13 crushed-ore melting recipes upgraded to Tinkers' Construct `ore_melting` recipes using `OreRateType` (`METAL` for the main output, `GEM` for the diamond byproduct). Outputs now scale with the melting container (melter / smeltery: ~1.33 ingots per ore; foundry: 1 ingot per ore), and byproducts follow the foundry byproduct rate.
- Fixed a parameter bug in the melting recipes where the temperature was mistakenly passed as the time factor, drastically inflating melt times (e.g. Cobalt previously took ~61,577 ticks ≈ 3.4 hours; now ~65 ticks).

### Fixed
- **Zinc** encyclopedia description now correctly describes its Rustless trait (converts Andesite to Andesite Alloy when breaking blocks) instead of the erroneous "80% chance to consume durability".
- Removed a duplicated sentence in the **Andesite Alloy** encyclopedia description.
- **Extendo** description now accurately reads "Increases the reach by 3 squares, but reduces the attack speed by 50%" (previously misdescribed the effect as applying to main-hand items).
- Distinguished the Chinese flavor text of **Tenacious** from Andesite Alloy's ("坚如磐石" vs "安如顽石").
- Punctuation fixes in the **Autocrush** description and its book entry.
