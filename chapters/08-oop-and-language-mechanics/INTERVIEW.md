# Interview Revision

## 30-second answer

Scala supports object-oriented and functional design. Classes and objects model instances and singletons; traits compose behavior; case classes and enums make immutable domain alternatives explicit.

## Follow-ups

- Why use a case class? Structural equality, `copy`, pattern matching and concise immutable data.
- When prefer composition? When behavior can be combined without asserting a fragile subtype relationship.
- What does `A <: B` mean? `A` is a subtype of `B`; add the bound only when the algorithm needs `B`'s operations.
