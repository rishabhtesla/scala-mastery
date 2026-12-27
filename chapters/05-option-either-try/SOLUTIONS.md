# Solution Notes

Use a for-comprehension to sequence `Either` values. The first `Left` short-circuits. Use `Try` only around the throwing API, then map its failure to a stable domain error before exposing it to callers.
