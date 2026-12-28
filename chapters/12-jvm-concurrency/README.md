# Chapter 12: JVM Threads, Communication and Futures

**Prerequisite:** [Chapter 07: Futures and Concurrency](../07-futures-and-concurrency/README.md).

## Study sequence

1. Understand the standard thread model: threads share heap state; race conditions happen when interleavings violate an invariant.
2. Demonstrate a lost update, then repair it with confinement, a lock, or an atomic variable. Know that `volatile` provides visibility, not compound-operation atomicity.
3. Learn JVM monitor communication (`wait`/`notify`) as a mechanism to recognize, not a default application pattern. Prefer blocking queues, executors, or higher-level APIs.
4. Implement producer/consumer with a bounded `BlockingQueue`; its capacity provides backpressure. Use a poison message or interruption policy for shutdown.
5. Treat `Future` as an eager result, compose with `map`/`flatMap`/`zip`, and use `Promise` only when an external callback must complete a future.
6. Select an `ExecutionContext` intentionally. Blocking calls need a separate bounded executor; never block the global pool.

The [example](code/Example.scala) compares atomic updates, bounded producer/consumer handoff, and Future/Promise completion. Run `../../scripts/run-chapter 12-jvm-concurrency`.

## Exercise

Write a producer/consumer test with a bounded queue and deterministic shutdown. Repeat with a shared unsynchronized counter, predict the result, then repair it using `AtomicInteger`.

## Interview answer

Threads share memory and need synchronization around shared invariants. Actors avoid direct shared mutable state by serializing messages, but remote retries still require idempotency. Futures compose asynchronous results; the execution context determines where callbacks run.
