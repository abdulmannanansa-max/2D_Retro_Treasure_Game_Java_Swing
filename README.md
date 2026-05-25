# 2D Adventure Game

A tile-based 2D adventure game built in Java using Swing. Navigate through multiple worlds, collect items, solve puzzles, and find the treasure!

## Overview

2D Adventure is a classic-style exploration game featuring:
- Animated player character with directional movement
- Tile-based world design with multiple maps
- Interactive objects and collectibles
- Puzzle mechanics using keys and doors
- Sound effects and background music
- Simple yet engaging gameplay

## Features

### Game Mechanics
- **Movement**: Control the player character using arrow keys to navigate the world
- **Animation**: Smooth 2-frame sprite animation in all directions
- **Collision Detection**: Solid tiles and objects block player movement
- **Item Collection**:
  - **Keys**: Required to open doors (one key per door)
  - **Boots**: Speed boost items to increase movement speed
  - **Treasure**: Goal item to complete the level
- **Door Puzzles**: Collect keys to unlock doors blocking your path
- **Audio Feedback**: Sound effects for item collection and completion

### Worlds
- **World 01**: First adventure level
- **World 02**: Second adventure level
- **Additional Maps**: Extra challenge maps available

## Project Structure

```
My2DGame/
├── src/
│   ├── Main/
│   │   ├── Main.java              # Game entry point
│   │   ├── GamePanel.java          # Main game loop and rendering
│   │   ├── KeyHandler.java         # Input handling
│   │   ├── CollisionChecker.java   # Collision detection system
│   │   ├── UI.java                 # User interface (messages, stats)
│   │   ├── Sound.java              # Audio playback
│   │   ├── TileManager.java        # Tile rendering and management
│   │   ├── ObjectSetter.java       # Level objects placement
│   │   └── UtilityTools.java       # Helper utilities
│   ├── Entity/
│   │   ├── Entity.java             # Base entity class
│   │   └── Player.java             # Player character implementation
│   ├── Tile/
│   │   └── Tile.java               # Tile class definition
│   ├── Object/
│   │   ├── SuperObject.java        # Base game object class
│   │   ├── Key.java                # Key item
│   │   ├── Door.java               # Door object
│   │   ├── Boots.java              # Speed boost item
│   │   └── Treasure.java           # Goal item
│   └── Resource/
│       ├── Player/                 # Player sprite images
│       └── maps/                   # World map data files
└── out/                             # Compiled output directory
```

## Controls

| Key | Action |
|-----|--------|
| ↑ Arrow Up | Move up |
| ↓ Arrow Down | Move down |
| ← Arrow Left | Move left |
| → Arrow Right | Move right |

## How to Play

1. **Start the Game**: Run `Main.java`
2. **Navigate**: Use arrow keys to move the player character
3. **Collect Items**: Walk over items to collect them
   - Keys unlock doors
   - Boots increase your speed
   - Treasure is the goal
4. **Solve Puzzles**: Find keys to unlock doors blocking your path
5. **Reach the Treasure**: Navigate through the world and collect the treasure to win!

## Technical Details

### Game Loop
- Uses a fixed game update rate for consistent gameplay
- Renders at screen refresh rate for smooth animation
- Implements sprite animation cycling

### Collision System
- Tile-based collision detection
- Per-object collision checking
- Solid area mapping for accurate collisions

### Sprite System
- Multi-frame animation support
- Directional sprite handling (up, down, left, right)
- Dynamic sprite scaling

### Audio System
- Background music support
- Sound effects for:
  - Item collection
  - Door opening
  - Level completion

## Building and Running

### Requirements
- Java JDK 8 or higher
- IDE: IntelliJ IDEA (project uses IntelliJ configuration)

### Compile and Run
```bash
javac -d out/production/My2DGame src/**/*.java
java -cp out/production/My2DGame Main.Main
```

Or simply run `Main.java` from your IDE.

## Game Assets

- **Player Sprites**: 8 animation frames (2 frames × 4 directions)
- **Tile Graphics**: Various tile types for world design
- **Object Graphics**: Visual representations for collectibles and obstacles
- **Sound Effects**: Audio cues for game events

## Future Enhancements

- Enemy NPCs with AI
- Additional item types and power-ups
- Boss encounters
- Level progression system
- Save/load game functionality
- Additional worlds and maps
- Inventory system
- Special abilities

## License

This project is provided as-is for educational and personal use.

---

**Enjoy your 2D Adventure!** 🎮
