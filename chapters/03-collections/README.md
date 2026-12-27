# Chapter 03: Immutable Collections

## Code for this chapter

- [Beginner runnable example](code/Example.scala)
- [Canonical analytics implementation](../../src/main/scala/com/rishabh/scalamastery/TransactionAnalytics.scala)
- [Tests](../../src/test/scala/com/rishabh/scalamastery/ScalaMasterySuite.scala)

```bash
../../scripts/run-chapter 03-collections
```

Scala collection transformations return new values rather than mutating the source. `map`, `filter`, `groupBy`, `foldLeft` and `sortBy` describe the data flow directly. A `List` is efficient for head/tail operations; indexed access is linear, so use `Vector` when random indexing matters.

## Break/fix

Use repeated `list :+ item` while constructing a large list. Explain why append is linear for a linked list and why prepending then reversing is often better.
