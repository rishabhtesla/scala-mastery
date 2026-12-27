package com.rishabh.scalamastery

import DomainIds.*
import Render.*
import scala.concurrent.{Await, ExecutionContext, Future}
import scala.concurrent.duration.DurationInt
import scala.math.BigDecimal

/** Runs one compact example for each current Scala chapter. */
object ScalaMasteryDemo:
  given ExecutionContext = ExecutionContext.global

  def main(args: Array[String]): Unit =
    val orderId = OrderId.from("O-1").toOption.get
    println(orderLabel(orderId))
    println(PaymentState.Pending(30).rendered)
    println(TransactionAnalytics.completedTotalsByCategory(List(Transaction("BOOKS", BigDecimal("10.00"), true))))
    println(PricingRules.applyInOrder(BigDecimal("100"), List(PricingRules.percentageDiscount(BigDecimal("0.10")))))
    println(ConfigurationParser.parse("localhost", "8080"))
    val service = AsyncQuoteService(_ => Future.successful(BigDecimal("1.20")), _ => Future.successful(BigDecimal("3.00")))
    println(Await.result(service.quote(BigDecimal("10.00")), 1.second))
