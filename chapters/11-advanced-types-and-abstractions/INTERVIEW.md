# Interview Revision

- Covariance means `F[Sub]` can be used where `F[Super]` is expected; contravariance reverses that relation; invariance makes no subtype conversion promise.
- Path-dependent types tie a type to a stable value's member type, useful when two instances may define incompatible keys.
- A self-type declares a required dependency for a trait without making the trait a normal superclass of that dependency.
- Higher-kinded types abstract over a type constructor such as `Option` or `List`; use them when the same operation is lawful across multiple constructors.
- Scala 3 `given`/`using` replaces much of Scala 2 implicit parameter syntax, but implicit search still needs unique, discoverable instances.
