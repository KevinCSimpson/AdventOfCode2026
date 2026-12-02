package aoc.y2026.day01

import munit.FunSuite
import aoc.Input

class Day01Suite extends FunSuite:
  private val example = Input.resource("2026/day01/example.txt")

  test("part 1 — example") {
    assertEquals(Day01.part1(example), "186276")
  }

  test("part 2 — example") {
    assertEquals(Day01.part2(example), "193050")
  }
