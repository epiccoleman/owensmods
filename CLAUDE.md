# OwensMods

A Fabric mod for Minecraft 1.21.1. This is Owen's learning project for mod development and AI-assisted coding workflows.

## Theme

Magical gambling aesthetic inspired by Gambit - purple top hats, throwing cards, mystical chance-based items.

## Current Features

### Black Staff
A weapon that doubles as a buff tool.
- **Melee**: 10 damage when swung (sword-like)
- **Right-click**: Applies Strength II (10s) and Glowing (10s) to the player

## Planned Features
- Throwing cards
- Purple top hat
- More gambling/chance-themed items

## Tech Stack
- **Minecraft**: 1.21.1
- **Mod Loader**: Fabric
- **Language**: Java 21

## Project Structure
```
src/main/java/com/owensmods/
├── OwensMod.java          # Entry point, item registration
├── item/                   # Custom items (BlackStaffItem, etc.)
└── ...

src/main/resources/
├── fabric.mod.json         # Mod metadata
├── assets/owensmods/
│   ├── textures/item/      # Item textures (16x16 PNGs)
│   ├── models/item/        # Item model JSONs
│   └── lang/en_us.json     # Display names
```

## Build Commands
```bash
./gradlew build          # Compile and package
./gradlew runClient      # Launch Minecraft with mod loaded
```

## Notes for Claude
- Owen is new to programming - prefer clear, simple implementations over clever ones
- Explain *why* when making non-obvious choices
- Fabric 1.21.1 uses registry patterns for items - check existing code for patterns before adding new items