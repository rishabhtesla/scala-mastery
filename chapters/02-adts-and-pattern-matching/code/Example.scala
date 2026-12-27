package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.PaymentState

/** Chapter 02: a closed domain model and exhaustive state handling. */
object AdtsAndPatternMatchingExample:
  def main(args: Array[String]): Unit =
    val outcomes: List[PaymentState] = List(
      PaymentState.Approved("R-1"),
      PaymentState.Declined("insufficient funds"),
      PaymentState.Pending(30)
    )

    // Pattern matching inspects the exact ADT variant. Because PaymentState is
    // sealed, the compiler knows the complete set of alternatives.
    outcomes.foreach: outcome =>
      println(PaymentState.render(outcome))
