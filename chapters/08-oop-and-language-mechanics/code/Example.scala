package com.rishabh.scalamastery.chapters

import scala.math.BigDecimal

trait Priceable:
  def price: BigDecimal

abstract class CatalogItem(val sku: String) extends Priceable:
  require(sku.nonEmpty, "sku must not be empty")

final case class PhysicalProduct(override val sku: String, price: BigDecimal, weightGrams: Int)
    extends CatalogItem(sku):
  require(weightGrams > 0, "weight must be positive")

enum Fulfillment:
  case Ship, Pickup

final class Box[A](val value: A)

final case class NonEmptyVector[A](head: A, tail: Vector[A]):
  def map[B](f: A => B): NonEmptyVector[B] =
    NonEmptyVector(f(head), tail.map(f))

  def toVector: Vector[A] = head +: tail

object OopAndLanguageMechanicsExample:
  def main(args: Array[String]): Unit =
    val item = PhysicalProduct("BOOK-1", BigDecimal("12.50"), 300)
    val selected = NonEmptyVector(item, Vector.empty).map(_.sku)
    val mode = Fulfillment.Ship
    val boxed = new Box(selected.head)
    println(s"${boxed.value} costs ${item.price}; fulfillment=$mode")
    println(s"method notation: ${1.+(2)} == ${1 + 2}")
