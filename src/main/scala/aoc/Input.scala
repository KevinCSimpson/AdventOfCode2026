package aoc

import scala.io.Source

object Input:
  def forDay(day: Int): String =
    val resource = f"2026/day$day%02d/input.txt"
    val stream = Option(getClass.getClassLoader.getResourceAsStream(resource))
      .getOrElse(throw new IllegalArgumentException(s"Input not found: $resource"))

    try Source.fromInputStream(stream, "UTF-8").mkString
    finally stream.close()

  def resource(path: String): String =
    val stream = Option(getClass.getClassLoader.getResourceAsStream(path))
      .getOrElse(throw new IllegalArgumentException(s"Resource not found: $path"))

    try Source.fromInputStream(stream, "UTF-8").mkString
    finally stream.close()
