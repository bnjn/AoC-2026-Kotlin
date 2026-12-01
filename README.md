# AoC-2026-Kotlin

A Kotlin implementation of Advent of Code 2026 puzzles.

## Requirements

- JDK 25
- No separate Gradle installation is required; use the included Gradle wrapper

Gradle will download the configured Kotlin and dependency versions when the project is first built.

## Run the puzzles

From the project root:

```bash
./gradlew run
```

Enter a day and puzzle number when prompted. For example, Day 1, Puzzle 1:

```text
Please enter the day:
1
Please enter the puzzle number for day 1:
1
The answer is 22743
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Run the tests

```bash
./gradlew test
```

Test reports are generated in `build/reports/tests/test/index.html`.

## Project layout

- `src/main/kotlin/org/aoc/Main.kt` — interactive puzzle launcher
- `src/main/kotlin/org/aoc/day/` — implementations organized by day
- `src/main/kotlin/org/aoc/helpers/` — shared input and utility helpers
- `src/main/resources/inputs/` — puzzle input files
- `src/test/kotlin/` — JUnit test classes

## Adding a solution

1. Create the puzzle implementation under `src/main/kotlin/org/aoc/day/<day>/`.
2. Add the puzzle input to `src/main/resources/inputs/day_<day>/`.
3. Load it with `InputFileHelpers.parseInputFile("/inputs/day_<day>/<file>.txt")`.
4. Add tests under `src/test/kotlin/org/aoc/day/<day>/`.
5. Register the new day and puzzle in the `when` block in `Main.kt`.

## Useful Gradle commands

```bash
./gradlew clean test  # Clean previous output and run all tests
./gradlew build       # Compile and run the complete build
./gradlew tasks       # List available Gradle tasks
```
