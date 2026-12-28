# Supplied Scala course coverage

This map combines the Scala basics, advanced Scala, and Scala concurrency outlines into one prerequisite-ordered path. Each chapter is a short study unit with explanation, example, exercise, solution, interview answer, and review card.

| Supplied subject | Chapter(s) |
|---|---|
| Course orientation, how to study, Scala recap | [README](README.md), [Study Method](STUDY_METHOD.md), Chapters 01–07 |
| Values, variables, types, expressions, inference, strings, packages/imports | [01 Syntax and types](chapters/01-syntax-and-types/README.md), [09 Control flow](chapters/09-control-flow-and-evaluation/README.md) |
| Functions, recursion, default/named arguments, call-by-name/value | [04 Functions](chapters/04-functions-and-composition/README.md), [09 Control flow](chapters/09-control-flow-and-evaluation/README.md) |
| OOP, classes/objects, method notation, inheritance, abstract classes, traits, generics, anonymous classes, case classes, enums | [08 OOP and language mechanics](chapters/08-oop-and-language-mechanics/README.md) |
| ADTs, exceptions, basic and advanced pattern matching, Scala 3 braceless syntax | [02 ADTs and pattern matching](chapters/02-adts-and-pattern-matching/README.md), [09 Control flow](chapters/09-control-flow-and-evaluation/README.md), [11 Advanced types](chapters/11-advanced-types-and-abstractions/README.md) |
| Collections, tuples/maps, map/flatMap/filter, for-comprehensions, custom collection exercises | [03 Collections](chapters/03-collections/README.md), [10 Functional collections](chapters/10-functional-collections-and-laziness/README.md) |
| Partial functions, currying/partial application, functional sets (finite and predicate/infinite), lazy evaluation and streams | [10 Functional collections and laziness](chapters/10-functional-collections-and-laziness/README.md) |
| Option/Either/Try, failure handling, monadic exercises | [05 Option, Either and Try](chapters/05-option-either-try/README.md), [10 Functional collections](chapters/10-functional-collections-and-laziness/README.md) |
| Type classes, implicits, givens/using, extensions, JSON-serialization/magnet-pattern examples | [06 Type classes](chapters/06-type-classes/README.md), [11 Advanced types](chapters/11-advanced-types-and-abstractions/README.md) |
| Variance, type members, path-dependent/inner types, self types, F-bounds/recursive types, higher-kinded types | [11 Advanced types and abstractions](chapters/11-advanced-types-and-abstractions/README.md) |
| JVM threads, races, locks/atomics, producer-consumer, thread communication | [12 JVM concurrency](chapters/12-jvm-concurrency/README.md) |
| Futures, Promises, ExecutionContext, composition and blocking boundaries | [07 Futures and concurrency](chapters/07-futures-and-concurrency/README.md), [12 JVM concurrency](chapters/12-jvm-concurrency/README.md) |

## Compatibility boundary

This repository targets Scala 3.3.6 and JDK 17. The Spark project targets Scala 2.12.18 because Spark 3.5.7 artifacts are published for Scala 2.12. The Scala 3 lessons must not be copied into the Spark build without a deliberate compatible Spark/Scala upgrade.
