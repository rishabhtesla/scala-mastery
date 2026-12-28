# Scala Roadmap

## Written course coverage

- [x] Syntax, values, types, expressions, and Scala 3 syntax
- [x] OOP: classes, objects, inheritance, traits, generics, case classes, enums, and method notation
- [x] Recursion, call-by-name/value, arguments, strings, exceptions, packaging, and imports
- [x] Immutable collections, partial functions, functional sets, currying, lazy evaluation, LazyList, and monadic composition
- [x] Option, Either, Try, pattern matching, type classes, implicits, givens/using, and extensions
- [x] JSON encoder type-class example and Magnet Pattern trade-off
- [x] Variance, type members, path-dependent/inner types, self types, F-bounds, and higher-kinded types
- [x] JVM threads, shared-state risks, producer/consumer, Futures, Promises, and ExecutionContext
- [x] Per-topic exercises, solutions, interview answers, and five-minute reviews

See [COURSE_COVERAGE.md](COURSE_COVERAGE.md) for the source-topic crosswalk.

## Runnable foundation

- [x] Scala 3.3.6 and JDK 17 project setup
- [x] Compiler-checked example per chapter
- [x] Unit tests for IDs, ADTs, collections, functions, error handling, type classes, and Futures
- [x] Compiler-checked examples for the expanded OOP, evaluation, functional-collections, type-system, and JVM-concurrency chapters

## Further applied Scala work

- [ ] Context functions and advanced given-resolution labs
- [ ] Cats core: Functor, Monad, Validated and law tests
- [ ] Cats Effect: IO, Resource, cancellation and fibers
- [ ] HTTP APIs with http4s
- [ ] Java interoperability
- [ ] Scala 2.12/2.13 compatibility modules for Spark and Akka
- [ ] Property-based testing
- [ ] Scala capstone event processor

Scala 3 and Scala 2.12 are deliberately separate builds. The Spark project uses Scala 2.12 for its Spark 3.5.7 artifacts.
