# Scala Concept Index

Use this file to find a topic quickly before an interview.

| Concept | Chapter | Canonical code |
|---|---|---|
| `val`, `var`, inference | 01 | chapter example |
| Opaque types | 01 | `DomainIds.scala` |
| Case classes | 02 | `PaymentState.scala` |
| Sealed traits / ADTs | 02 | `PaymentState.scala` |
| Pattern matching | 02 | `PaymentState.render` |
| `List`, `Map`, `groupBy`, `foldLeft` | 03 | `TransactionAnalytics.scala` |
| Higher-order functions | 04 | `PricingRules.scala` |
| Function composition | 04 | `PricingRules.applyInOrder` |
| `Option` | 05 | chapter example |
| `Either` and for-comprehension | 05 | `ConfigurationParser.scala` |
| `Try` | 05 | `ConfigurationParser.parseThrownInt` |
| Type classes | 06 | `Render.scala` |
| `given` / `using` | 06 | `Render.scala` |
| Extension methods | 06 | `Render.rendered` |
| `Future`, `map`, `zip` | 07 | `AsyncQuoteService.scala` |
| `ExecutionContext` | 07 | chapter example and service |
| Classes, companions, traits and enums | 08 | `OopAndLanguageMechanicsExample` |
| Generics, anonymous classes and method notation | 08 | chapter example |
| Tail recursion and call-by-name | 09 | `ControlFlowAndEvaluationExample` |
| Named/default arguments and `Either` parsing | 09 | chapter example |
| Partial functions, finite and predicate sets | 10 | `FunctionalCollectionsExample` |
| `LazyList`, currying and monadic composition | 10 | chapter example |
| Covariance/contravariance and type members | 11 | `AdvancedTypesExample` |
| Self types and higher-kinded `Functor` | 11 | `AdvancedTypesExample` |
| Type-class JSON encoding | 11 | `JsonEncoder` and `JsonTypeClassExample` |
| Magnet Pattern trade-offs | 11 | `COURSE_COVERAGE.md` / Chapter 11 exercises |
| JVM atomics and bounded queues | 12 | `JvmConcurrencyExample` |
| `Promise` and blocking boundaries | 12 | `JvmConcurrencyExample`
