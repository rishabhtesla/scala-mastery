package com.rishabh.scalamastery

/** A type class adds rendering behavior without changing the domain hierarchy. */
trait Render[-A]:
  /** Converts A to display text according to the selected output policy. */
  def render(value: A): String

object Render:
  /** Summons the Render instance currently selected by given-resolution rules. */
  def apply[A](using renderer: Render[A]): Render[A] = renderer

  given Render[PaymentState] with
    /** Keeps output policy separate while reusing the domain's baseline text representation. */
    def render(value: PaymentState): String = PaymentState.render(value)

  extension [A](value: A)(using renderer: Render[A])
    /** Provides fluent syntax but still delegates behavior to the selected type-class instance. */
    def rendered: String = renderer.render(value)
