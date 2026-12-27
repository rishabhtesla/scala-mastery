# Chapter 04: Functions and Composition

## Code for this chapter

- [Beginner runnable example](code/Example.scala)
- [Canonical pricing rules](../../src/main/scala/com/rishabh/scalamastery/PricingRules.scala)
- [Tests](../../src/test/scala/com/rishabh/scalamastery/ScalaMasterySuite.scala)

```bash
../../scripts/run-chapter 04-functions-and-composition
```

Functions are values. `PricingRule` is a function from money to money, so rules can be passed, composed and tested without a class hierarchy. Composition makes ordering explicit; a percentage discount and a fixed discount generally do not commute.

## Break/fix

Apply taxes and discounts in opposite order. Use a concrete amount to show that a policy order is a business decision, not an implementation detail.
