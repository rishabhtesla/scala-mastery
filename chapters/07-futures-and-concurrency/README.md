# Chapter 07: Futures and Concurrency

`Future[A]` represents a result that may complete later. `map` transforms a successful value, `flatMap` sequences a dependent asynchronous operation, and `zip` combines independent futures. An `ExecutionContext` determines where work and callbacks run.

## Important boundary

`Future` is eager: constructing it starts work. Avoid blocking with `Await.result` in production request paths. This chapter uses Await only in a deterministic test/demo boundary.

## Break/fix

Run blocking work in the global execution context. Explain why this can starve unrelated callbacks and why an explicit, bounded executor policy matters.
