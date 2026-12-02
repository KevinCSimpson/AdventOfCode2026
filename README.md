# Advent of Code 2026 — Scala

A small Scala 3 project for solving Advent of Code puzzles.

## Layout

```text
src/
  main/
    scala/
      aoc/
        Main.scala
        Solution.scala
        Input.scala
        common/                 # Algorithms and structures shared broadly
        y2026/
          day01/                # Everything specific to Day 1
            Day01.scala
    resources/
      2026/
        day01/
          input.txt             # Personalized puzzle input for Day 1
  test/
    scala/
      aoc/
        y2026/
          day01/
            Day01Suite.scala    # Unit tests that run the examples provided by the puzzle for Day 1
    resources/
      2026/
        day01/
          example.txt           # Sample input(s) for Day 1
```

The `dayNN` package is intentionally a namespace boundary: code needed by both
parts of a day's puzzle belongs there, while broadly reusable code belongs in
`aoc.common`.

## Running a solution

With sbt:

```text
sbt "run 1 1"
sbt "run 1 2"
```

The first argument is the day and the second is the puzzle/part.

You can also use the included wrappers:

```text
./aoc 1 1
```

On Windows PowerShell:

```powershell
.\aoc.ps1 1 1
```

## Running tests

```text
sbt test
```

Run only one day's tests:

```text
sbt "testOnly aoc.y2026.day01.Day01Suite"
```

## Adding a day

For Day NN, create the following, replacing NN with the actual number:

```text
src/main/scala/aoc/y2026/dayNN/DayNN.scala
src/test/scala/aoc/y2026/dayNN/DayNNSuite.scala
src/main/resources/2026/dayNN/input.txt
src/test/resources/2026/dayNN/example.txt
```

Then add the day to `aoc.Solutions` in `src/main/scala/aoc/Solution.scala`.

A day should expose the two puzzle parts through one object:

```scala
package aoc.y2026.dayNN

object DayNN:
  def part1(input: String): String = ???
  def part2(input: String): String = ???
```

Keep puzzle specific parsing and algorithms private to the day, and consider moving anything that's useful across most days in to `aoc.common`.

## Input files

Puzzle inputs are kept under `src/main/resources/2026/dayNN/input.txt`.
They are loaded by day number, so the CLI does not need to know anything about
the filesystem layout.