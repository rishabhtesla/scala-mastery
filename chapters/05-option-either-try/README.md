# Chapter 05: Option, Either and Try

Use `Option` for expected absence, `Either` for expected domain failure with an explicit error value, and `Try` at a boundary where code may throw. Do not use `Try` as the default domain model; typed domain errors are usually clearer with `Either`.

## Break/fix

Replace `Either[ValidationError, Config]` with `null` plus a generic exception. Identify what information callers lose and where handling becomes ambiguous.
