package aoc.y2026.day01

enum Rarity:
  case Most, Least

final case class InventoryLineItem(id: Int, count: Int)

final case class Box(id: Int)

object Inventory:
  given byCountDesc: Ordering[InventoryLineItem] =
    Ordering.by(l => (-l.count, l.id))
  given byCountAsc: Ordering[InventoryLineItem] =
    Ordering.by(l => (l.count, l.id))

final case class Inventory(items: Seq[Box]):
  import Inventory.given

  def lineItems: Seq[InventoryLineItem] =
    items
      .groupMapReduce(_.id)(_ => 1)(_ + _)
      .toList
      .map((id, count) => InventoryLineItem(id, count))

  def top(count: Int, rarity: Rarity): Seq[InventoryLineItem] =
    rarity match
      case Rarity.Most  => lineItems.sorted(using byCountDesc).take(count)
      case Rarity.Least => lineItems.sorted(using byCountAsc).take(count)
