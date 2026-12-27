package com.rishabh.scalamastery

import DomainIds.*
import Render.*
import scala.concurrent.{Await, ExecutionContext, Future}
import scala.concurrent.duration.DurationInt
import scala.math.BigDecimal

class ScalaMasterySuite extends munit.FunSuite:
  given ExecutionContext = ExecutionContext.global

  test("opaque IDs reject invalid raw values and preserve compile-time role"):
    assertEquals(OrderId.from("O-1").map(orderLabel), Right("order=O-1"))
    assertEquals(OrderId.from(" "), Left("order ID must not be blank"))

  test("sealed ADT renders every known payment state"):
    assertEquals(PaymentState.Pending(10).rendered, "PENDING retryAfterSeconds=10")
    assertEquals(PaymentState.Declined("insufficient funds").rendered, "DECLINED reason=insufficient funds")

  test("immutable collection transformations group completed totals"):
    val transactions = List(Transaction("BOOKS", BigDecimal(10), true), Transaction("BOOKS", BigDecimal(5), false), Transaction("TRAVEL", BigDecimal(20), true))
    assertEquals(TransactionAnalytics.completedTotalsByCategory(transactions), Map("BOOKS" -> BigDecimal(10), "TRAVEL" -> BigDecimal(20)))

  test("pricing rules apply in explicit left-to-right order"):
    val result = PricingRules.applyInOrder(BigDecimal(100), List(PricingRules.percentageDiscount(BigDecimal("0.10")), PricingRules.fixedDiscount(BigDecimal(5))))
    assertEquals(result, BigDecimal(85))

  test("either models expected parse failure and try captures thrown conversion"):
    assertEquals(ConfigurationParser.parse("localhost", "8080"), Right(ServiceConfiguration("localhost", 8080)))
    assertEquals(ConfigurationParser.parse("", "8080"), Left("host must not be blank"))
    assert(ConfigurationParser.parseThrownInt("not-a-number").isFailure)

  test("type class rendering is supplied separately from payment state"):
    assertEquals(PaymentState.Approved("R-1").rendered, "APPROVED receipt=R-1")

  test("future quote combines independent tax and shipping"):
    val service = AsyncQuoteService(_ => Future.successful(BigDecimal("1.20")), _ => Future.successful(BigDecimal("3.00")))
    assertEquals(Await.result(service.quote(BigDecimal("10.00")), 1.second), BigDecimal("14.20"))
