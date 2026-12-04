package aoc.y2026.day01

import aoc.DaySolution
import aoc.common.Parsing.nonEmptyLines

object Day01 extends DaySolution:
  override def part1(input: String): Int =
    parse(input).top(3, Rarity.Most).map(_.id).product

  override def part2(input: String): Int =
    parse(input).top(3, Rarity.Least).map(_.id).product

  private def parse(input: String): Inventory =
    Inventory(nonEmptyLines(input).map(s => Box(s.trim.toInt)))
