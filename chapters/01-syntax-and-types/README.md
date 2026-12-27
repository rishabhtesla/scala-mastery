# Chapter 01: Syntax, Values and Opaque Types

Scala prefers immutable `val` bindings. Use `var` only when local mutation makes an algorithm clearer and does not leak as shared state. Type inference infers types from initializers; explicit types are useful at public boundaries and when they clarify an important abstraction.

`OrderId` is an opaque type: it behaves as a distinct type at compile time but has String representation at runtime. It prevents accidental mixing of raw identifiers without wrapper allocation.

## Break/fix

Replace `OrderId` with `String` in the API. Demonstrate how a customer ID can then be passed accidentally where an order ID is required.
