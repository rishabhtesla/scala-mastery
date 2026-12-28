# Exercises

1. Add `Source[+A]` and `Sink[-A]`; write assignments that compile only with the correct variance.
2. Define a `Repository` with abstract `Key` and `Value` members and a path-dependent lookup method.
3. Model a capability with a self-type and explain why it is not the same as a public base class.
4. Create an F-bounded `Sortable[A <: Sortable[A]]` only for a type that can compare itself.
5. Implement `Functor[Option]` and test identity and composition laws for representative values.
6. Add a nested ADT pattern match and keep it exhaustive when a new case is introduced.
7. Add a `JsonEncoder[A]` for a new case class, including string escaping, without modifying the case class.
8. Sketch a Magnet Pattern wrapper for two input types; compare it with an explicit type class and explain which is clearer for a new API.
