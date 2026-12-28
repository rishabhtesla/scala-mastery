# Beginner Guide: How to Read This Scala Repository

## Do not start with every Scala feature

Use this order:

```text
values and types
    -> case classes and sealed traits
    -> OOP, traits and generics
    -> collections and functions
    -> Option/Either/Try
    -> lazy/functional collections
    -> type classes and advanced types
    -> Futures and JVM concurrency
```

Each chapter introduces one main idea. Run its example before opening the reusable implementation.

## Scala syntax used here

```scala
val name = "Rishabh"       // immutable binding
var count = 0              // reassignable binding; keep it local

def add(a: Int, b: Int): Int = a + b
```

Significant indentation means indentation defines blocks. A colon starts an indented body:

```scala
object Example:
  def message: String =
    "hello"
```

## How to read a type

Read `Either[String, OrderId]` as:

```text
either an error String on the Left
or a valid OrderId on the Right
```

Read `BigDecimal => BigDecimal` as:

```text
a function that receives BigDecimal and returns BigDecimal
```

Read `Future[BigDecimal]` as:

```text
a BigDecimal result that may complete later or fail
```

## Run one chapter

```bash
./scripts/run-chapter 01-syntax-and-types
```

Then inspect:

```text
chapters/<chapter>/code/Example.scala
README.md
EXERCISES.md
SOLUTIONS.md
INTERVIEW.md
REVIEW.md
```

## When code looks too concise

Rewrite it temporarily as explicit steps. For example:

```scala
values.filter(_.completed).map(_.amount).sum
```

can be read as:

1. Keep completed values.
2. Convert each transaction to its amount.
3. Add the amounts.

Conciseness is not the objective. Clear data flow is.
