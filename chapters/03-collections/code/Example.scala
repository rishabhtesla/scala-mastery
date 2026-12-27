package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.{Transaction, TransactionAnalytics}
import scala.math.BigDecimal

/** Chapter 03: immutable collection transformation pipelines. */
object CollectionsExample:
  def main(args: Array[String]): Unit =
    val transactions = List(
      Transaction("BOOKS", BigDecimal("10.00"), completed = true),
      Transaction("BOOKS", BigDecimal("5.00"), completed = false),
      Transaction("TRAVEL", BigDecimal("20.00"), completed = true)
    )

    // The original list never changes. Each operation returns a new collection
    // or view, making the data flow visible and local.
    val completed = transactions.filter(_.completed)
    val amounts = completed.map(_.amount)

    println(s"original-size=${transactions.size}, completed-size=${completed.size}")
    println(s"completed-total=${amounts.sum}")
    println(TransactionAnalytics.completedTotalsByCategory(transactions))
