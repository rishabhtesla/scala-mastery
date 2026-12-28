# Exercises

1. Create an intentionally unsafe increment and explain why many threads can lose updates.
2. Fix it first with `AtomicInteger`, then with a synchronized critical section; compare what invariant each protects.
3. Implement a bounded producer/consumer with `ArrayBlockingQueue` and a clean shutdown signal.
4. Complete a `Promise` from a callback and compose its `Future` without `Await` in the production path.
5. Move a blocking operation from a general execution context to a dedicated bounded executor.
