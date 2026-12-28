# Interview Revision

- Call-by-value evaluates the argument before entering the method; call-by-name delays it until used and may evaluate it more than once.
- Tail recursion is eligible for stack-frame reuse when the recursive call is in tail position; `@tailrec` makes the compiler check that property.
- `Either` models expected failure in the return type. Exceptions are appropriate for exceptional conditions or integration boundaries, not routine control flow.
- Named arguments improve call-site clarity; defaults should be stable and unsurprising.
