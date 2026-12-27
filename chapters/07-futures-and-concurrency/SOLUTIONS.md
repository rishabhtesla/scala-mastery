# Solution Notes

Use `tax.zip(shipping).map { case (taxValue, shippingValue) => ... }` for independent work. Use `recoverWith` or `transformWith` for typed policy. Do not blanket-recover every exception to a successful zero value.
