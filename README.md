# Learning 04: Scala Mastery

A self-contained Scala 3 textbook for interview revision. The project moves from syntax and immutable values to algebraic data types, collections, functional composition, error modeling, type classes and asynchronous computation.

## Start here

If you are new to Scala, read [BEGINNER_GUIDE.md](BEGINNER_GUIDE.md) before Chapter 01. Use [CONCEPT_INDEX.md](CONCEPT_INDEX.md) when revising for an interview.

```bash
./scripts/doctor
./scripts/test
./scripts/run-examples
```

Run one chapter beside its textbook page:

```bash
./scripts/run-chapter 01-syntax-and-types
```

## Where the code is

```text
chapters/<chapter>/code/Example.scala  small beginner-oriented runnable example
src/main/scala/                       reusable canonical implementation
src/test/scala/                       executable behavior and edge cases
```

Every chapter README links to all three layers.

## Current learning order

| Chapter | Main question |
|---|---|
| [01 Syntax and types](chapters/01-syntax-and-types/README.md) | How do `val`, `var`, inference and opaque types communicate intent? |
| [02 ADTs and pattern matching](chapters/02-adts-and-pattern-matching/README.md) | How can a closed domain model make invalid cases explicit? |
| [03 Collections](chapters/03-collections/README.md) | How do immutable transformations replace mutable loops? |
| [04 Functions and composition](chapters/04-functions-and-composition/README.md) | How do functions become values and compose policy? |
| [05 Option, Either and Try](chapters/05-option-either-try/README.md) | How should absence, expected failure and thrown failure differ? |
| [06 Type classes](chapters/06-type-classes/README.md) | How can behavior be added without inheritance? |
| [07 Futures and concurrency](chapters/07-futures-and-concurrency/README.md) | How are independent asynchronous operations composed safely? |

## Baseline

- Scala 3.3.6
- JDK 17
- sbt 1.10.7
- MUnit for tests

## Why Scala 3?

Scala 3 provides significant indentation syntax, `given`/`using`, extension methods, enums, opaque types and improved type-system ergonomics. Spark and some Akka ecosystems still commonly use Scala 2.12 or 2.13, so later compatibility chapters will show how to work with those versions without mixing incompatible dependencies in one build.

## Textbook contract

Every chapter has explanation, exercises, concrete solutions, interview answers, revision card, runnable code and tests. Comments explain invariants and language trade-offs, not obvious punctuation.
