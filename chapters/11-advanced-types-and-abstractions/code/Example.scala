package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.JsonTypeClassExample

trait Source[+A]:
  def next(): A

trait Sink[-A]:
  def accept(value: A): Unit

trait KeyedStore:
  type Key
  type Value
  def find(key: Key): Option[Value]

final class StringStore extends KeyedStore:
  type Key = String
  type Value = Int
  private val values = Map("A" -> 1, "B" -> 2)
  def find(key: String): Option[Int] = values.get(key)

trait HasClock:
  def nowMillis: Long

trait Audited:
  self: HasClock =>
  def auditTime: Long = nowMillis

trait Functor[F[_]]:
  def map[A, B](fa: F[A])(f: A => B): F[B]

object OptionFunctor extends Functor[Option]:
  def map[A, B](fa: Option[A])(f: A => B): Option[B] = fa.map(f)

trait Ranked[A <: Ranked[A]]:
  def rank: Int
  final def isBefore(other: A): Boolean = rank < other.rank

final case class RankValue(rank: Int) extends Ranked[RankValue]

object AdvancedTypesExample:
  def lookup(store: KeyedStore)(key: store.Key): Option[store.Value] = store.find(key)

  def main(args: Array[String]): Unit =
    val store = new StringStore
    val result = lookup(store)("A")
    val lifted = OptionFunctor.map(result)(_.toString)
    println(s"lookup=$result mapped=$lifted")
    println(s"json=${JsonTypeClassExample.sample}")
