# Chapter 05: Option, Either and Try

## Code for this chapter

- [Beginner runnable example](code/Example.scala)
- [Canonical configuration parser](../../src/main/scala/com/rishabh/scalamastery/ConfigurationParser.scala)
- [Tests](../../src/test/scala/com/rishabh/scalamastery/ScalaMasterySuite.scala)

```bash
../../scripts/run-chapter 05-option-either-try
```

Use `Option` for expected absence, `Either` for expected domain failure with an explicit error value, and `Try` at a boundary where code may throw. Do not use `Try` as the default domain model; typed domain errors are usually clearer with `Either`.

## Break/fix

Replace `Either[ValidationError, Config]` with `null` plus a generic exception. Identify what information callers lose and where handling becomes ambiguous.
