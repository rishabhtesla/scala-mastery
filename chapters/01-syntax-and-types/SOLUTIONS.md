# Solution Notes

Define the opaque type and companion constructors in one scope. Expose only validated construction:

```scala
opaque type CustomerId = String
object CustomerId:
  def from(value: String): Either[String, CustomerId] = ...
```
