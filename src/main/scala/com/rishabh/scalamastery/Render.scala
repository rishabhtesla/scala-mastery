package com.rishabh.scalamastery

/** A type class adds rendering behavior without changing the domain hierarchy. */
trait Render[-A]:
  def render(value: A): String

object Render:
  def apply[A](using renderer: Render[A]): Render[A] = renderer

  given Render[PaymentState] with
    def render(value: PaymentState): String = PaymentState.render(value)

  extension [A](value: A)(using renderer: Render[A])
    def rendered: String = renderer.render(value)
