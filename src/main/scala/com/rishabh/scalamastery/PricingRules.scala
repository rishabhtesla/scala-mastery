package com.rishabh.scalamastery

import scala.math.BigDecimal

/** Function values model ordered pricing policy without a class hierarchy. */
object PricingRules:
  type PricingRule = BigDecimal => BigDecimal

  def percentageDiscount(rate: BigDecimal): PricingRule =
    require(rate >= 0 && rate <= 1, "rate must be between zero and one")
    amount => amount * (BigDecimal(1) - rate)

  def fixedDiscount(amountToRemove: BigDecimal): PricingRule =
    require(amountToRemove >= 0, "fixed discount must not be negative")
    amount => (amount - amountToRemove).max(BigDecimal(0))

  def applyInOrder(amount: BigDecimal, rules: List[PricingRule]): BigDecimal =
    rules.foldLeft(amount)((current, rule) => rule(current))
