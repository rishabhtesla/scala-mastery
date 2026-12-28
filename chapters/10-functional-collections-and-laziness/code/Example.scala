package com.rishabh.scalamastery.chapters

final case class FiniteSet[A](values: Set[A]):
  def +(value: A): FiniteSet[A] = FiniteSet(values + value)
  def union(other: FiniteSet[A]): FiniteSet[A] = FiniteSet(values union other.values)
  def contains(value: A): Boolean = values.contains(value)

final case class PredicateSet[A](contains: A => Boolean):
  def +(value: A): PredicateSet[A] = PredicateSet(item => contains(item) || item == value)
  def intersect(other: PredicateSet[A]): PredicateSet[A] =
    PredicateSet(item => contains(item) && other.contains(item))

object FunctionalCollectionsExample:
  val evenNumbers = PredicateSet[Int](_ % 2 == 0)
  val specialNumbers = evenNumbers + 7

  val parseDigit: PartialFunction[Char, Int] =
    case c if c.isDigit => c.asDigit

  def add(a: Int)(b: Int): Int = a + b
  val addTen: Int => Int = add(10)

  def parsePort(raw: String): Option[Int] =
    raw.toIntOption.filter(port => port > 0 && port <= 65535)

  def main(args: Array[String]): Unit =
    val strict = List("8", "bad", "443").flatMap(parsePort)
    val ports = for
      raw <- List("8", "bad", "443")
      port <- parsePort(raw)
    yield port
    val firstFiveSquares = LazyList.from(1).map(n => n * n).take(5).toList
    val parsed = "room-42".toList.collect(parseDigit)
    println(s"ports=$strict equalsFor=$ports; addTen=${addTen(5)}")
    println(s"specialContains7=${specialNumbers.contains(7)} firstSquares=$firstFiveSquares digits=$parsed")
