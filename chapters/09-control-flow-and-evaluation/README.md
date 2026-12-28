# Chapter 09: Control Flow, Evaluation and Runtime Basics

## Learn one mechanism at a time

- Start with a recursive sum and a tail-recursive version. Identify the base case before optimizing.
- Compare call-by-value (`x: A`) with call-by-name (`x: => A`): value arguments evaluate before the call; by-name arguments evaluate each time they are referenced.
- Use default arguments for a stable default and named arguments when a call has several Boolean/numeric options.
- Practice `s`, `f`, and `raw` string interpolation; do not construct SQL by string interpolation.
- Model expected validation failures with `Either`; reserve exceptions for exceptional boundaries and catch only errors you can handle.
- Use packages and imports to make ownership and dependencies explicit. Scala 3 significant indentation is syntax, not a different control-flow model.

Run `../../scripts/run-chapter 09-control-flow-and-evaluation`.

## Interview answer

Call-by-value evaluates once at the call site. Call-by-name delays evaluation and may repeat it. I use by-name for control abstractions where laziness is intentional, not as a free performance optimization.

## Exercise

Implement a tail-recursive factorial with an explicit positive-input policy, a named/defaulted formatting method, and tests for zero, negative input, and a large input.
