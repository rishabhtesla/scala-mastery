# Interview Revision

- A data race is an unsynchronized conflict on shared memory; a race condition is a correctness outcome that depends on timing.
- `volatile` makes writes visible but does not make `counter += 1` atomic.
- Bounded queues provide a handoff and a capacity boundary; an unbounded queue can convert overload into memory growth.
- `Future` is eager and immutable after completion. `Promise` lets one party complete the result.
- Blocking work on the global execution context can starve unrelated work; isolate it on a bounded executor.
