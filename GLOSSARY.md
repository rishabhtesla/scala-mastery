# Scala Glossary

## Algebraic data type (ADT)

A type made by combining alternatives (sum type) or fields (product type). A sealed trait with case classes is a common ADT.

## Total function

A function defined for every input in its declared domain. Returning `Option` or `Either` can make previously hidden invalid cases explicit.

## Referential transparency

An expression can be replaced by its result without changing program behavior. Pure immutable computations are easier to reason about and test.

## Type class

A capability defined separately from the type receiving it. Scala 3 uses `given` values to provide implementations and `using` to request them.

## ExecutionContext

The scheduler on which a `Future` runs callbacks and asynchronous work. It is a resource policy, not a magic concurrency mechanism.
