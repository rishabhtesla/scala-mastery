# Commenting Guide

Comments should explain why a Scala feature protects a property.

```scala
// Opaque types prevent a raw String from being passed as an OrderId at compile
// time while keeping String's runtime representation and allocation cost.
opaque type OrderId = String
```

Avoid comments that merely restate a `map`, `filter`, or `match` expression. Explain the invariant, effect boundary, error semantics, or compatibility trade-off instead.
