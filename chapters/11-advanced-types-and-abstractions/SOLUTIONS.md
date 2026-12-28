# Solution Notes

A covariant `Source[+A]` only returns `A`; a contravariant `Sink[-A]` only accepts `A`. If a type both consumes and returns `A`, it is normally invariant. A path-dependent method uses the key type associated with the specific store value, preventing a key from one store from being passed to another.

A `Functor[F[_]]` requires `map` and should preserve identity and composition. Do not introduce higher-kinded types or F-bounds solely to demonstrate syntax; tie each abstraction to a behavior shared by multiple types.
