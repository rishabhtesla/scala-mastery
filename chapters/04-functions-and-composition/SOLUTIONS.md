# Solution Notes

Use `rules.foldLeft(amount)((current, rule) => rule(current))` for left-to-right policy. Keep money as `BigDecimal`; floating point is not appropriate for exact monetary rules.
