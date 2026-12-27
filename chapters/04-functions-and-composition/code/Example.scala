package com.rishabh.scalamastery.chapters

import com.rishabh.scalamastery.PricingRules
import scala.math.BigDecimal

/** Chapter 04: functions as values and ordered business policy. */
object FunctionsAndCompositionExample:
  def main(args: Array[String]): Unit =
    val tenPercentOff: PricingRules.PricingRule =
      PricingRules.percentageDiscount(BigDecimal("0.10"))
    val fiveOff: PricingRules.PricingRule =
      PricingRules.fixedDiscount(BigDecimal("5.00"))

    // foldLeft applies rules from left to right. Ordering is part of the business
    // contract because percentage then fixed discount differs from the reverse.
    val result = PricingRules.applyInOrder(
      BigDecimal("100.00"),
      List(tenPercentOff, fiveOff)
    )

    println(s"final-price=$result")
