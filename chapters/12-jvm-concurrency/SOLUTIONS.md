# Solution Notes

`AtomicInteger.incrementAndGet` makes one increment atomic. It does not make a multi-field business invariant atomic; use a lock or single-owner design for that. A bounded `BlockingQueue` blocks producers when full and consumers when empty, coordinating access without hand-written `wait`/`notify` loops.

A `Promise[A]` is a writable completion handle; `promise.future` is the read-only asynchronous result. Complete the Promise exactly once and expose only the Future. Avoid `Await.result` except at a main/test boundary.
