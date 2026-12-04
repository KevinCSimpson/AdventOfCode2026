package aoc

object Main:
  def main(args: Array[String]): Unit =
    args.toList match
      case dayText :: partText :: Nil =>
        val day = parsePositiveInt(dayText, "day")
        val part = parsePositiveInt(partText, "puzzle")

        if part != 1 && part != 2 then
          usage(s"Puzzle must be 1 or 2, got $part.")

        val solution = Solutions.forDay(day)
        val input = Input.forDay(day)

        val answer =
          if part == 1 then solution.part1(input)
          else solution.part2(input)

        println(answer.toString())

      case _ =>
        usage("Expected exactly two arguments: <day> <puzzle>.")

  private def parsePositiveInt(value: String, name: String): Int =
    value.toIntOption match
      case Some(n) if n > 0 => n
      case _ => usage(s"$name must be a positive integer, got '$value'.")

  private def usage(message: String): Nothing =
    System.err.println(s"Error: $message")
    System.err.println("Usage: sbt \"run <day> <puzzle>\"")
    System.err.println("Example: sbt \"run 1 2\"")
    sys.exit(2)
