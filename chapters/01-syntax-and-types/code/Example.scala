package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.DomainIds.*

/** Chapter 01: values, inference, mutation boundaries, and opaque IDs. */
object SyntaxAndTypesExample:
  def main(args: Array[String]): Unit =
    // `val` means the binding cannot point to a different value later. Prefer it
    // because fewer changing names means fewer states to reason about.
    val candidateName: String = "Rishabh"

    // Type inference avoids repetition when the initializer is obvious. The
    // inferred type is Int; Scala remains statically typed.
    val yearsOfExperience = 7

    // `var` permits reassignment. It is acceptable for small local algorithms,
    // but shared mutable state requires synchronization and careful ownership.
    var completedChapters = 0
    completedChapters += 1

    // OrderId is represented as String at runtime but is a distinct compile-time
    // type, preventing CustomerId from entering an order API accidentally.
    val orderId = OrderId.from("O-100").toOption.get

    println(s"candidate=$candidateName, years=$yearsOfExperience")
    println(s"completedChapters=$completedChapters")
    println(orderLabel(orderId))
