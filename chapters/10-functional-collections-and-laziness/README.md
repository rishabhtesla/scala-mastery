# Chapter 10: Functional Collections, Partial Functions and Laziness

## Lesson sequence

1. Compose `map`, `filter`, and `flatMap`; compare a `for` comprehension with its `flatMap`/`map` translation.
2. Curry a multi-argument function, then partially apply it. Keep the returned function's input/output types visible.
3. Use a `PartialFunction[A, B]` only when the domain is intentionally restricted; check `isDefinedAt` or use `collect` when appropriate.
4. Build a persistent finite set using immutable state. Then model a potentially infinite set by a membership predicate rather than enumerating its elements.
5. Use `lazy val` for one deferred computation and `LazyList` for demand-driven sequences. Infinite values are safe only when consumption is bounded.
6. Understand a monad operationally through `Option` or `Either`: `flatMap` sequences a computation that can choose its next step. Learn the abstraction after the concrete types.

The example implements finite/predicate sets, a partial function, currying, `Option` composition, and a bounded `LazyList` traversal. Run `../../scripts/run-chapter 10-functional-collections-and-laziness`.

## Exercise

Create a `LazyList` of valid IDs from a large integer stream. Compose filters without materializing the entire stream and take only the first ten results. Then express the same validation pipeline with `Either`.

## Interview answer

`map` transforms a value in a context, `flatMap` composes a computation that returns the same context, and `filter` retains matching values. A lazy/infinite collection delays work, but it still needs bounded consumption and can retain memory if its head remains reachable.
