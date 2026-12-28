# Exercises

1. Translate `for { a <- optionA; b <- optionB } yield combine(a,b)` into `flatMap` and `map`.
2. Implement a finite immutable set wrapper with union and membership.
3. Implement an infinite predicate set for even integers and add one explicit element.
4. Use a `PartialFunction[String, Int]` with `collect` to parse valid records.
5. Generate an infinite `LazyList`, filter it, and prove the first five outputs do not require collecting the whole stream.
6. Add a monadic validation pipeline with `Either` and identify the first failure behavior.
