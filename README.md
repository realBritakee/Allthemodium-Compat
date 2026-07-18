# Allthemodium: Tools

A Minecraft mod that introduces powerful, indestructible Paxels made from **Allthemodium**, **Vibranium**, and **Unobtainium**, along with full compatibility for **Tinkers' Construct**.

---

## Features

### 1. Indestructible Paxels
Combining the functionality of a **Pickaxe, Axe, Shovel, and Hoe**, these Paxels are the ultimate utility tools:
- **Allthemodium Paxel**: Dig speed 15.0, Attack Damage 15.0, high enchantability.
- **Vibranium Paxel**: Dig speed 16.0, Attack Damage 30.0, high enchantability.
- **Unobtainium Paxel**: Dig speed 18.0, Attack Damage 42.0, high enchantability.

*All base Paxels are registered with the `minecraft:item/unbreakable` component, making them completely indestructible.*

### 2. Tinkers' Construct Integration
When Tinkers' Construct is loaded, the mod dynamically registers:
- **Tinker Paxel**: A custom, modular, multi-part tool.
- **Paxel Head**: A new tool part slot allowing you to combine pickaxe, axe, shovel, and hoe attributes into a single Tinker tool.
- **Paxel Head Cast**: A multi-use gold cast to mold Paxel Heads in the Casting Table using molten gold.
- **Custom Tool Definition**: Features pre-configured slots, abilities, tool actions (axe, pickaxe, shovel, hoe dig), and block mining effectiveness.
- **Tinkers' Station Layouts**: Custom slot positioning and icons.

---

## Crafting & Tinkers' Recipes

### Regular Paxels
Crafted in a crafting table using a combination of the respective tier's Pickaxe, Axe, Shovel, and Hoe.

### Tinkers' Paxel Head Cast
Obtained by pouring molten gold over a Paxel Head part on a casting table:
- **Fluid Cost**: 90mb (1 gold ingot / tag `c:molten_gold`)
- **Result**: `allthemodium_tools:paxel_head_gold_cast`

### Tinkers' Paxel Head
- **Part Builder**: Can be crafted from default materials at a cost of **3 material units**.
- **Casting Table**: Cast by pouring molten metal into a `paxel_head` cast.

---

## Developer Setup

The mod is built using **NeoForge** for **1.21.1**.

### Reference Dependencies
Source files include reference checkouts of:
- `NeoMantle` (Mantle dependency)
- `NeoTinkersConstruct` (Tinkers' Construct dependency)
- `NeoTinkersPlanner`

### Building from Source
Run the Gradle build task:
```bash
./gradlew build
```
The compiled mod JAR will be generated under `build/libs/allthemodium_tools-1.21.1-1.0.0.jar`.
