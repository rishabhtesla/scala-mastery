package com.rishabh.scalamastery.chapters

import scala.annotation.tailrec

object ControlFlowAndEvaluationExample:
  def sumTo(n: Int): Long =
    require(n >= 0, "n must be non-negative")
    @tailrec
    def loop(remaining: Int, total: Long): Long =
      if remaining == 0 then total else loop(remaining - 1, total + remaining)
    loop(n, 0L)

  def byValue(value: Int): Int = value + value
  def byName(value: => Int): Int = value + value

  def label(name: String, separator: String = ": "): String =
    s"${name.trim}$separator ready"

  def parsePort(raw: String): Either[String, Int] =
    raw.toIntOption.filter(port => port > 0 && port <= 65535)
      .toRight(s"invalid port: $raw")

  def main(args: Array[String]): Unit =
    var evaluations = 0
    def next(): Int =
      evaluations += 1
      evaluations

    val strictResult = byValue(next())
    val strictCalls = evaluations
    evaluations = 0
    val lazyResult = byName(next())
    println(s"sum=${sumTo(5)} strict=$strictResult/$strictCalls by-name=$lazyResult/$evaluations")
    println(label(name = "Scala"))
    println(parsePort("8080"))
