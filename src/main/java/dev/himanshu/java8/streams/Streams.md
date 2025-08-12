## Intermediate Operations

| Operation                              | Stateful / Stateless     | Description                                     |
| -------------------------------------- | ------------------------ | ----------------------------------------------- |
| `map(Function)`                        | Stateless                | Transforms each element.                        |
| `flatMap(Function)`                    | Stateless                | Flattens nested streams.                        |
| `filter(Predicate)`                    | Stateless                | Selects elements that match the condition.      |
| `peek(Consumer)`                       | Stateless                | Performs an action (mainly for debugging).      |
| `mapToInt`, `mapToLong`, `mapToDouble` | Stateless                | Primitive specializations of `map()`.           |
| `boxed()`                              | Stateless                | Converts primitives to their wrapper type.      |
| `distinct()`                           | **Stateful**             | Removes duplicates using `Set`.                 |
| `sorted()`                             | **Stateful**             | Natural sort; needs full stream.                |
| `sorted(Comparator)`                   | **Stateful**             | Sorts with custom comparator.                   |
| `limit(long n)`                        | **Stateful in parallel** | Limits elements; can buffer in parallel.        |
| `skip(long n)`                         | **Stateful in parallel** | Skips elements; needs coordination in parallel. |


## Terminal Operations

| Operation                  | Stateful / Stateless | Description                                       |
| -------------------------- | -------------------- | ------------------------------------------------- |
| `forEach(Consumer)`        | Stateless            | Performs action on each element.                  |
| `forEachOrdered(Consumer)` | Stateless            | Maintains encounter order (sequentially).         |
| `toArray()`                | Stateless            | Collects elements into an array.                  |
| `reduce(...)`              | Stateless            | Reduces elements using an accumulator.            |
| `collect(...)`             | Stateless            | Accumulates elements into a collection or result. |
| `min(Comparator)`          | Stateless            | Finds minimum element.                            |
| `max(Comparator)`          | Stateless            | Finds maximum element.                            |
| `count()`                  | Stateless            | Counts elements.                                  |
| `anyMatch(Predicate)`      | Stateless            | Returns `true` if any match.                      |
| `allMatch(Predicate)`      | Stateless            | Returns `true` if all match.                      |
| `noneMatch(Predicate)`     | Stateless            | Returns `true` if no match.                       |
| `findFirst()`              | Stateless            | Returns the first element (if present).           |
| `findAny()`                | Stateless            | Returns any element (useful in parallel).         |


## Truly Stateful Intermediate Operations in Sequential Streams
| Method       | Stateful in Sequential? | Why?                                                                      |
| ------------ |-------------------------| ------------------------------------------------------------------------- |
| `distinct()` | Yes                     | Must track all previously seen elements using a `Set`.                    |
| `sorted()`   | Yes                     | Needs to consume and sort the **entire stream** before emitting anything. |

## What About limit() and skip()?
| Method    | Stateful in Sequential? | Stateful in Parallel? | Why?                                                                       |
| --------- | ----------------------- | --------------------- | -------------------------------------------------------------------------- |
| `limit()` | ❌ No (sequential)       | ✅ Yes (parallel)      | Sequential just counts and emits; parallel must coordinate across threads. |
| `skip()`  | ❌ No (sequential)       | ✅ Yes (parallel)      | Same: simple counter in sequential, coordination in parallel.              |


## Types of Short-Circuiting Operations
Java 8 Stream short-circuiting operations fall into two categories:

### 1. Short-Circuiting Terminal Operations
These are terminal operations that may stop consuming the stream early:

| Method                 | Description                                            |
| ---------------------- | ------------------------------------------------------ |
| `anyMatch(Predicate)`  | Returns `true` as soon as **any match is found**.      |
| `allMatch(Predicate)`  | Returns `false` as soon as **any non-match is found**. |
| `noneMatch(Predicate)` | Returns `false` as soon as **any match is found**.     |
| `findFirst()`          | Returns **first element** and terminates.              |
| `findAny()`            | Returns **any one element** (useful in parallel).      |


### 2. Short-Circuiting Intermediate Operations
There is only one intermediate short-circuiting operation:

| Method     | Description                                                   |
| ---------- | ------------------------------------------------------------- |
| `limit(n)` | It causes the pipeline to stop after processing `n` elements. |

## Is skip() a short-circuiting operation?
No, skip() is not considered a short-circuiting operation in Java Streams.

### Why?
The definition of short-circuiting in Stream API generally refers to:

* Terminal operations that can terminate early (e.g., anyMatch, findFirst).
* Intermediate operations that limit the number of elements passed downstream — like limit().

### skip(n) behavior:
* It drops the first n elements and continues processing the rest.
* It does not cause the pipeline to terminate early.
* It does not reduce the amount of work upstream does — it simply ignores the first n results downstream.