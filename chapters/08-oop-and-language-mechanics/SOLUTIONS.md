# Solution Notes

A `NonEmptyVector[A]` can store a guaranteed `head: A` plus a `tail: Vector[A]`. Its `map` maps both parts and returns `NonEmptyVector[B]`, so the non-empty invariant survives. Keep the constructor private and expose a factory that requires a head.

Use an abstract class only when the base owns constructor state or a common lifecycle. Traits are suitable for independent capabilities such as `Priceable`. Prefer a final case class for immutable value data.
