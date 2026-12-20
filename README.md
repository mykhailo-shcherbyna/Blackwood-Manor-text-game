# Blackwood Manor

A horror text adventure written in Java. You wake up in the basement of your late grandparents' manor. To escape, you have to explore the house, collect items, survive ghost attacks and avoid illusions hidden in the furniture.

Made by **Mykhailo Shcherbyna** and **Sepehr Javanmardi** as the Java final project for the Master of Applied Computer Science at the Vrije Universiteit Brussel (December 2025).

## Requirements

- JDK 17 or newer. The world descriptions use text blocks, which need Java 15+.

## Compile and run

From the repository root:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

On Windows, use a terminal with UTF-8 output so the curly quotes and dashes in the story text show correctly. For example, run `chcp 65001` first.

## How to play

Type a command at the `>` prompt. The game then asks for a door, furniture or item name when it needs one. Names are not case-sensitive.

| Command | What it does |
|---|---|
| `move` / `go` | Go through a door to another room |
| `look around` | List the items, furniture and doors in the room |
| `inspect` | Search a piece of furniture. This may trigger an illusion. |
| `take item` / `drop item` | Pick up or drop an item in the room |
| `check inventory` | List what you are carrying |
| `inspect item` | Read an item's description and remaining uses |
| `health` / `hp` | Show your health and active effects |
| `heal` | Use a healing item |
| `consume` | Use a consumable, such as the anti-illusion pill |
| `help` | Show the command list |

When a ghost attacks, you can block with a weapon from your inventory, or press Enter to take the hit.

## Project structure

```
src/
  Main.java              entry point
  Game.java              game loop and command dispatch
  World.java             builds the map, items, furniture, ghosts and story scripts
  Player, Location, Door, Furniture, Item, Ghost   data classes
  *System.java           game logic: movement, locations, furniture, inventory,
                         healing, consumables, ghost encounters
```

The data classes only hold state. Each `*System` class handles one kind of action. One-off story events, such as the opening ghost attack and the balcony ending, are attached to locations as `Location.Script` objects.
