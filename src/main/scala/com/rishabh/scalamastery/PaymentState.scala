package com.rishabh.scalamastery

/** Closed payment state model with invariant-preserving constructors. */
sealed trait PaymentState

object PaymentState:
  final case class Approved(receiptId: String) extends PaymentState:
    require(receiptId.nonEmpty, "receipt ID must not be empty")

  final case class Declined(reason: String) extends PaymentState:
    require(reason.nonEmpty, "decline reason must not be empty")

  final case class Pending(retryAfterSeconds: Int) extends PaymentState:
    require(retryAfterSeconds > 0, "retry delay must be positive")

  def render(state: PaymentState): String = state match
    case Approved(receiptId) => s"APPROVED receipt=$receiptId"
    case Declined(reason) => s"DECLINED reason=$reason"
    case Pending(seconds) => s"PENDING retryAfterSeconds=$seconds"
