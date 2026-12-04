package aoc.y2026.day02

import munit.FunSuite
import aoc.Input

class Day02Suite extends FunSuite:
  private val example1 = Input.resource("2026/day02/example1.txt")
  private val example2 = Input.resource("2026/day02/example2.txt")
  private val example3 = Input.resource("2026/day02/example3.txt")

  test("part 1 — example") {
    assertEquals(Day02.part1(example1), "11")
    assertEquals(Day02.part1(example2), "30")
    assertEquals(Day02.part1(example3), "35")
  }

  test("part 2 — example") {
    assertEquals(Day02.part2(example1), "x")
  }
