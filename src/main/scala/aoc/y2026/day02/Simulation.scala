package aoc.y2026.day02

final case class Program(colors: Seq[Color])

enum Color(val code: Char):
  case Red extends Color('r')
  case Orange extends Color('o')
  case Yellow extends Color('y')
  case Green extends Color('g')
  case Blue extends Color('b')
  case Violet extends Color('v')

object Color:
  def fromCode(c: Char): Color =
    Color.values
      .find(_.code == c)
      .getOrElse(throw IllegalArgumentException(s"Invalid color code $c"))

object Field:
  def default: Field =
    Field(
      List(
        Color.Red,
        Color.Orange,
        Color.Yellow,
        Color.Green,
        Color.Blue,
        Color.Violet
      )
    )

final case class Field(waypointPattern: Seq[Color]):
  def distanceBetween(currentColor: Color, nextColor: Color) =
    val currentIndex = waypointPattern.indexOf(currentColor)
    require(
      currentIndex >= 0,
      s"Current color $currentColor is not in the field"
    )
    val nextIndex = waypointPattern.indexOf(nextColor)
    require(
      nextIndex >= 0,
      s"Next color $nextColor is not in the field"
    )
    Math.floorMod(nextIndex - currentIndex - 1, waypointPattern.length) + 1

object Robot:
  def start(field: Field, startColor: Color): Robot =
    Robot(field, startColor, 0)

final class Robot(
    field: Field,
    currentColor: Color,
    val distanceTraveled: Int
):
  def execute(color: Color): Robot =
    Robot(
      field,
      color,
      distanceTraveled + field.distanceBetween(currentColor, color)
    )
