# Chapter 08: Object-Oriented Scala and Data Modeling

## Learning order

1. Compare a `class` (instances) with an `object` (one singleton); companion objects are a natural home for factories.
2. Define constructor parameters, methods, and visibility. Prefer `val` fields and immutable case classes for domain values.
3. Use an abstract class when a shared base needs constructor state. Use traits for composable capabilities. Prefer composition when inheritance would only reuse implementation.
4. Model a closed set of alternatives with an enum or sealed ADT. Case classes provide structural equality/copying; ordinary classes use identity unless equality is defined.
5. Learn method notation with a small operator/method example, then use it only when the call reads clearly.
6. Add a type parameter to a reusable container and use a bounded type only when an operation requires that bound.
7. Compare an anonymous implementation of a trait with a named class.

The [example](code/Example.scala) defines priced catalog items, a capability trait, an enum and a generic box. Run `../../scripts/run-chapter 08-oop-and-language-mechanics` from this repository.

## Exercise

Implement an immutable collection wrapper with `map`, `filter`, and `foldLeft`. Preserve type safety and do not expose its mutable backing state.

## Interview answer

A class describes instances, an object is a singleton, a trait composes behavior, and an abstract class can own constructor state. I use case classes and enums for explicit immutable domain data, then choose inheritance only where the subtype relationship is real.

## Boundary

The code in this chapter uses Scala 3.3.6. Spark 3.5 in the sibling data-engineering project uses Scala 2.12.18; the syntax/builds are intentionally separate.
