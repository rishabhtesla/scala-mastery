package com.rishabh.scalamastery

import scala.annotation.targetName

/** Compile-time identifiers with String representation and no wrapper allocation. */
object DomainIds:
  opaque type OrderId = String
  opaque type CustomerId = String

  object OrderId:
    def from(value: String): Either[String, OrderId] =
      if value == null || value.isBlank then Left("order ID must not be blank")
      else Right(value)

  object CustomerId:
    def from(value: String): Either[String, CustomerId] =
      if value == null || value.isBlank then Left("customer ID must not be blank")
      else Right(value)

  extension (id: OrderId) def value: String = id
  extension (id: CustomerId)
    @targetName("customerIdValue")
    def value: String = id

  def orderLabel(id: OrderId): String = s"order=$id"
