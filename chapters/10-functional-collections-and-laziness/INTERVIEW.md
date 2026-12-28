# Interview Revision

- `map` changes each value; `flatMap` sequences computations and flattens the nested context; `filter` removes values that fail a predicate.
- A partial function is not defined for every input. Use `collect` or test its domain instead of calling `apply` on an unknown input.
- Currying turns `f(a,b)` into `f(a)(b)`. Partial application fixes some arguments and returns a function.
- A monad provides `flatMap` and a way to lift a value; `Option` and `Either` are concrete examples that sequence computations with absence/failure.
- An infinite lazy collection requires bounded demand; laziness alone does not guarantee constant memory.
