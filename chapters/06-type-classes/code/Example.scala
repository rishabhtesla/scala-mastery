package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.{PaymentState, Render}
import Render.*

/** Chapter 06: adding rendering behavior without changing domain inheritance. */
object TypeClassesExample:
  def display[A](value: A)(using renderer: Render[A]): Unit =
    // `using` requests a capability. It does not construct or hard-code one.
    println(renderer.render(value))

  def main(args: Array[String]): Unit =
    val payment = PaymentState.Approved("R-42")

    display(payment)       // The compiler finds given Render[PaymentState].
    println(payment.rendered) // Extension syntax delegates to the same type class.
