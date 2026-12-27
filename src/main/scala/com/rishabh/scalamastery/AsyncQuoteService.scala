package com.rishabh.scalamastery

import scala.concurrent.{ExecutionContext, Future}
import scala.math.BigDecimal

/** Composes independent asynchronous quote calculations. */
final class AsyncQuoteService(tax: BigDecimal => Future[BigDecimal], shipping: BigDecimal => Future[BigDecimal])(using ec: ExecutionContext):
  def quote(subtotal: BigDecimal): Future[BigDecimal] =
    if subtotal < 0 then Future.failed(IllegalArgumentException("subtotal must not be negative"))
    else
      val taxFuture = tax(subtotal)
      val shippingFuture = shipping(subtotal)
      // zip waits for both independent futures without blocking the current thread.
      taxFuture.zip(shippingFuture).map:
        case (taxAmount, shippingAmount) =>
          subtotal + taxAmount + shippingAmount
