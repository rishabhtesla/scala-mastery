package com.rishabh.scalamastery

import scala.math.BigDecimal

final case class Transaction(category: String, amount: BigDecimal, completed: Boolean):
  require(category.nonEmpty, "category must not be empty")
  require(amount >= 0, "amount must not be negative")

/** Immutable collection transformations for reporting. */
object TransactionAnalytics:
  def completedTotalsByCategory(transactions: List[Transaction]): Map[String, BigDecimal] =
    transactions
      .filter(_.completed)
      .groupBy(_.category)
      .view
      .mapValues(_.foldLeft(BigDecimal(0))((total, transaction) => total + transaction.amount))
      .toMap

  def sortedCompleted(transactions: List[Transaction]): List[Transaction] =
    transactions.filter(_.completed).sortBy(transaction => -transaction.amount)
