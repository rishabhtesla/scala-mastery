package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.AsyncQuoteService
import scala.concurrent.{Await, ExecutionContext, Future}
import scala.concurrent.duration.DurationInt
import scala.math.BigDecimal

/** Chapter 07: composing independent Future results. */
object FuturesAndConcurrencyExample:
  given ExecutionContext = ExecutionContext.global

  def main(args: Array[String]): Unit =
    val tax = (_: BigDecimal) => Future.successful(BigDecimal("1.20"))
    val shipping = (_: BigDecimal) => Future.successful(BigDecimal("3.00"))
    val service = AsyncQuoteService(tax, shipping)

    val futureQuote = service.quote(BigDecimal("10.00"))

    // Await is confined to this command-line boundary so the JVM stays alive long
    // enough to print. Production request flows should compose the Future instead.
    val quote = Await.result(futureQuote, 1.second)
    println(s"quote=$quote")
