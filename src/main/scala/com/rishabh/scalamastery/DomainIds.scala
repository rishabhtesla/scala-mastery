package com.rishabh.scalamastery

import scala.annotation.targetName

/** Compile-time identifiers with String representation and no wrapper allocation. */
object DomainIds:
  opaque type OrderId = String
  opaque type CustomerId = String

  object OrderId:
    /** Validates untrusted text before allowing it to become the stronger OrderId type. */
    def from(value: String): Either[String, OrderId] =
      if value == null || value.isBlank then Left("order ID must not be blank")
      else Right(value)

  object CustomerId:
    /** Validates untrusted text before allowing it to become the stronger CustomerId type. */
    def from(value: String): Either[String, CustomerId] =
      if value == null || value.isBlank then Left("customer ID must not be blank")
      else Right(value)

  extension (id: OrderId)
    /** Exposes text only when an adapter explicitly needs the runtime representation. */
    def value: String = id
  extension (id: CustomerId)
    /** Exposes text while targetName prevents JVM erasure from colliding with OrderId.value. */
    @targetName("customerIdValue")
    def value: String = id

  /** Accepts only OrderId, proving a raw String or CustomerId cannot be mixed accidentally. */
  def orderLabel(id: OrderId): String = s"order=$id"
