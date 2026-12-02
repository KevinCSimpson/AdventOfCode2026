package aoc.common

object Parsing:
  def lines(input: String): List[String] =
    input.linesIterator.toList

  def nonEmptyLines(input: String): List[String] =
    lines(input).filter(_.nonEmpty)

  def ints(input: String): List[Int] =
    input.linesIterator.filter(_.nonEmpty).map(_.trim.toInt).toList
