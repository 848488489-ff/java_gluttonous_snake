# Java Gluttonous Snake

A classic Snake game written in Java Swing, with a graphical user interface (GUI).

> **Primary purpose**: serve as a **test target for Java obfuscators / deobfuscators**.
> The code is derived from the MIT-licensed [hexadeciman/Snake](https://github.com/hexadeciman/Snake)
> project, kept in a clean layered structure so pre- and post-obfuscation output can be compared
> and deobfuscation analyzed. All in-game text is in **English**.

## Features

- Pure Java Swing GUI, **zero third-party dependencies**
- Classic snake gameplay on a **20x20 wrap-around board**
- Moves at a **constant 50 ms per tick** (20 FPS)
- The game **starts immediately** when the window opens (no start screen)
- **No HUD, no grid, no score** — a clean board with a white background, a dark
  gray snake and a blue apple, all drawn as solid full-cell squares
- Walls **wrap around**: the snake exits one edge and re-enters from the opposite edge
- Game over is triggered only by running into the snake's own body, which switches
  to a dedicated **GAME OVER** screen with a "Press R to restart" prompt
- Keyboard controls: arrow keys and WASD to move, R to restart
- All in-game text in English (convenient for string comparison during obfuscation testing)
- **Performance-optimized** relative to the upstream project (see below)

## Requirements

- Gradle needs **JDK 17 or newer** to run
- The project **targets Java 8 bytecode by default**: Gradle compiles with `--release 8`
  using its own running JDK, so **no** separate JDK 8 installation is required
- Gradle 9.x

## Build and Run

```bash
# Using the installed Gradle
gradle build        # compile + package
gradle run          # compile and launch the game
```

The runnable JAR is produced at `build/libs/java_gluttonous_snake-1.0.0.jar`:

```bash
java -jar build/libs/java_gluttonous_snake-1.0.0.jar
```

### Changing the target bytecode version

The project **targets Java 8 bytecode by default** (broad compatibility with older
obfuscators/deobfuscators). Override the release via `-PjavaRelease` for other versions:

```bash
gradle build                    # Java 8 (default)
gradle build -PjavaRelease=11
gradle build -PjavaRelease=17
```

Note: regardless of the bytecode target, Gradle itself must run on JDK 17 or newer.

## Controls

| Key | Action |
| --- | ------ |
| Arrow keys / WASD | Change movement direction |
| R | Restart the game (also available on the GAME OVER screen) |

## Project Structure

```
src/main/java/snake/
├── Main.java             # Entry point: creates the window
├── SnakePanel.java       # Single-component board: main loop, rendering, keyboard input
├── GameController.java   # Game logic (collision, food, state), O(1) lookups
├── Tuple.java            # Immutable grid coordinate
└── Palette.java          # Cell colors (white / darkGray / blue)
```

## Performance Optimizations

Derived from the upstream MIT project, with the following improvements:

- The upstream board was `width*height` individual `SquarePanel` components in a
  `GridLayout`, each calling `repaint()` every tick (400 components / ~400 repaints
  per tick for a 20x20 board). This version renders the whole board with **one**
  component and a single `paintComponent` pass (1 component / 1 repaint per tick).
- The upstream re-scanned the whole snake `positions` list several times per tick.
  This version tracks occupied cells in a `HashSet` for **O(1)** collision checks and
  the body in a `Deque` for **O(1)** tail removal.
- Food placement picks a free cell by index instead of repeated random retries.
- The board renders centered and scales with the (resizable) window instead of being
  clipped at a fixed size.

## Notes on Use as a Test Target

This project is designed for testing Java obfuscators (e.g. ZKM, JNIC, Allatori,
Zelix KlassMaster) and deobfuscators:

> Note: VMP (VMProtect) only protects native code and .NET assemblies, not Java
> bytecode, so it is intentionally not listed here.

- Contains **immutable classes, collections, generics, and a state machine**, covering common
  obfuscation points
- `GameController` is a pure logic model fully decoupled from the Swing UI, ideal for
  **behavioral equivalence testing** (the same input sequence must yield the same output)
- Clear class and method names make it easy to compare decompiled output after obfuscation
- All in-game strings are English, convenient for checking string-constant obfuscation/restoration
- Collision, scoring, and state transitions are well defined, allowing deterministic test cases

## License

This project is released under [The Unlicense](https://unlicense.org/), dedicated to the public
domain. It is derived from the MIT-licensed [hexadeciman/Snake](https://github.com/hexadeciman/Snake)
project; the upstream MIT copyright notice is retained in [LICENSE](LICENSE) as required.
See [LICENSE](LICENSE).
