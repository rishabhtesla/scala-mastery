# Chapter 06: Type Classes, Givens and Extensions

## Code for this chapter

- [Beginner runnable example](code/Example.scala)
- [Canonical Render type class](../../src/main/scala/com/rishabh/scalamastery/Render.scala)
- [Tests](../../src/test/scala/com/rishabh/scalamastery/ScalaMasterySuite.scala)

```bash
../../scripts/run-chapter 06-type-classes
```

A type class describes capability separately from inheritance. `Render[A]` says a value of type `A` can be rendered. A `given Render[PaymentState]` supplies the behavior; a `using Render[A]` parameter requests it. Extension methods provide fluent syntax without modifying the original type.

## Break/fix

Put rendering inside every domain class. Compare that coupling with adding a new output format through a separate type-class instance.
