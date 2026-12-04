package aoc.y2026.day01

import aoc.DaySolution
import aoc.common.Parsing.nonEmptyLines

object Day01 extends DaySolution:
  override def part1(input: String): String =
    parse(input).top(3, Rarity.Most).map(_.id).product.toString

  override def part2(input: String): String =
    parse(input).top(3, Rarity.Least).map(_.id).product.toString

  private def parse(input: String): Inventory =
    Inventory(nonEmptyLines(input).map(s => Box(s.trim.toInt)))
