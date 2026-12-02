package aoc.y2026.day01

import aoc.DaySolution
import aoc.common.Parsing.nonEmptyLines

object Day01 extends DaySolution:
  override def part1(input: String): String =
    val warehouse = parse(input)
    val inv = warehouse.inventory
    inv.lineItems.toSeq.sortBy(_.count)(using Ordering.Int.reverse).take(3).map(_.id).product.toString

  override def part2(input: String): String =
    val warehouse = parse(input)
    val inv = warehouse.inventory
    inv.lineItems.toSeq.sortBy(_.count).take(3).map(_.id).product.toString

  private def parse(input: String): Warehouse =
    Warehouse(nonEmptyLines(input).map(s => Box(s.trim.toInt)))