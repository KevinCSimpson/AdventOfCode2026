package aoc.y2026.day02

import munit.FunSuite
import aoc.Input

class Day02Suite extends FunSuite:
  private val example1 = Input.resource("2026/day02/example1.txt")
  private val example2 = Input.resource("2026/day02/example2.txt")
  private val example3 = Input.resource("2026/day02/example3.txt")
  private val example4 = Input.resource("2026/day02/example4.txt")
  private val example5 = Input.resource("2026/day02/example5.txt")
  private val example6 = Input.resource("2026/day02/example6.txt")

  test("part 1 — examples") {
    assertEquals(Day02.part1(example1), 11)
    assertEquals(Day02.part1(example2), 30)
    assertEquals(Day02.part1(example3), 35)
  }

  test("part 2 — examples") {
    assertEquals(Day02.part2(example4), 33)
    assertEquals(Day02.part2(example5), 55)
    assertEquals(Day02.part2(example6), 103)
  }
