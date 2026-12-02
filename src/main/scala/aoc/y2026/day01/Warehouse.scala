package aoc.y2026.day01

final case class Box(id: Int)
final case class Inventory(lineItems: Iterable[InventoryLineItem])
final case class InventoryLineItem(id: Int, count: Int)

final case class Warehouse(boxes: Iterable[Box]):
    def inventory: Inventory =
        Inventory(boxes.groupBy(_.id).map((k,v) => InventoryLineItem(k,v.size)))