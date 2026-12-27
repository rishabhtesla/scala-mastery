# Chapter 02: ADTs and Pattern Matching

## Code for this chapter

- [Beginner runnable example](code/Example.scala)
- [Canonical payment ADT](../../src/main/scala/com/rishabh/scalamastery/PaymentState.scala)
- [Tests](../../src/test/scala/com/rishabh/scalamastery/ScalaMasterySuite.scala)

```bash
../../scripts/run-chapter 02-adts-and-pattern-matching
```

A sealed trait plus case classes models a closed set of domain alternatives. `PaymentState` makes approved, declined and pending outcomes explicit. Pattern matching turns each alternative into a visible branch rather than hiding state inside nullable fields or string flags.

## Invariant

A `Pending` state must have a positive retry delay; a declined state must have a reason. Case-class constructors protect those local facts.

## Break/fix

Replace the ADT with one class containing nullable receipt, reason and retry fields. List the invalid states that become representable.
