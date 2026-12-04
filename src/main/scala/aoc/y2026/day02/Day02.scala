package aoc.y2026.day02

import aoc.DaySolution
import aoc.common.Parsing.nonEmptyLines

object Day02 extends DaySolution:
  override def part1(input: String): Int =
    val program = parse(input)
    val field = Field.default
    val robot = Robot.start(field, Color.Red)
    program.colors
      .foldLeft(robot)((robot, color) => robot.execute(color))
      .distanceTraveled

  override def part2(input: String): Int =
    0

  private def parse(input: String): Program =
    Program(input.map(Color.fromCode).toSeq)
