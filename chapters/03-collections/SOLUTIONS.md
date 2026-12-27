# Solution Notes

Use `groupBy` followed by `view.mapValues` or a direct `foldLeft` for totals. Prefer `Vector` for persistent indexed reads and `List` for recursive head/tail processing.
