# Solution Notes

A finite set stores immutable members and returns a new wrapper after `+` or `union`. An infinite predicate set stores a membership function; adding one element creates a new predicate that checks the old set or equality with that element. It cannot enumerate all members.

`for` desugars through `map`, `flatMap`, and sometimes `withFilter`. `LazyList.from(1).filter(p).take(5).toList` evaluates only enough of the source to produce five matches; do not convert the unbounded stream to a strict list.
