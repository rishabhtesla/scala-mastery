# Chapter 11: Advanced Types and Abstractions

## Lesson sequence

1. Read advanced pattern matches that decompose nested ADTs and use guards. Prefer exhaustive matches over wildcard fallbacks that hide new variants.
2. Learn variance from producers and consumers: `Source[+A]` can safely return `A`; `Sink[-A]` can safely accept `A`. Invariant types both consume and produce.
3. Use abstract type members when a subtype chooses an associated type; understand path-dependent types as types tied to a stable value.
4. Use self-types to declare a required capability without claiming ordinary inheritance. Use F-bounds/recursive types only when a type needs to refer to its own subtype.
5. Read a higher-kinded type such as `F[_]` as a type constructor; it lets an abstraction work with `Option`, `List`, or another one-parameter type constructor.
6. Revisit type classes, Scala 2 implicits, Scala 3 `given`/`using`, and extension methods. The core implementation is in [Chapter 06](../06-type-classes/README.md); this chapter explains resolution and ambiguity trade-offs.
7. Use the [JSON encoder type class](../../src/main/scala/com/rishabh/scalamastery/JsonEncoder.scala) to define serialization without modifying the data type. The Magnet Pattern wraps multiple input forms in one accepted type, often to avoid overloaded methods that erase to the same JVM signature. It can hide the method's actual inputs and complicate implicit/conversion search, so prefer a clear type class or named methods for new APIs unless the compatibility benefit is real.

Run `../../scripts/run-chapter 11-advanced-types-and-abstractions`.

## Exercise

Define a covariant source, contravariant sink, and a `Functor[F[_]]` with a lawful `map` for `Option`. Add a path-dependent store whose key type is selected by its implementation.

## Interview answer

Variance records how a subtype relationship transfers through a generic type. Covariant outputs may return `A`; contravariant inputs may consume `A`; invariant abstractions do both. Higher-kinded types abstract over a type constructor, but should be introduced only when the reuse is real.
