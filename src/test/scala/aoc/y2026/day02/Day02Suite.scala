package aoc.y2026.day02

import munit.FunSuite
import aoc.Input

class Day02Suite extends FunSuite:
  private val example = Input.resource("2026/day02/example.txt")

  test("part 1 — example") {
    assertEquals(Day02.part1(example), "x")
  }

  test("part 2 — example") {
    assertEquals(Day02.part2(example), "x")
  }
