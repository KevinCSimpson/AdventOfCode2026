package aoc

trait DaySolution:
  def part1(input: String): String | Int
  def part2(input: String): String | Int

object Solutions:
  private val days: Map[Int, DaySolution] = Map(
    1 -> y2026.day01.Day01,
    2 -> y2026.day02.Day02
  )

  def forDay(day: Int): DaySolution =
    days.getOrElse(
      day,
      throw new IllegalArgumentException(
        s"Day $day has not been implemented yet."
      )
    )
