# Solution Notes

A safe recursive sum has a base case at zero. Tail recursion carries the partial result in an accumulator and annotates the function with `@tailrec`, allowing the compiler to verify the recursive call is in tail position.

A by-name parameter is written `value: => A`. It is evaluated at each use; assign it to a local `val` inside the method if it must run once. Use `Either` for expected parse/validation errors so callers must handle both cases.
