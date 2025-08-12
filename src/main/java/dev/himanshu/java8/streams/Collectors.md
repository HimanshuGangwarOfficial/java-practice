## Collection Builders
* toList()
* toUnmodifiableList()
* toSet()
* toUnmodifiableSet()
* toMap()
* toConcurrentMap()
* toUnmodifiableMap(...)
* toCollection(Supplier<C>)

## Counting & Summaries
* counting()

* summingInt(ToIntFunction<? super T> mapper)
* summingLong(ToLongFunction<? super T>)
* summingDouble(ToDoubleFunction<? super T>)

* averagingInt(ToIntFunction<? super T>)
* averagingLong(ToLongFunction<? super T>)
* averagingDouble(ToDoubleFunction<? super T>)

* summarizingInt(ToIntFunction<? super T>)
* summarizingLong(ToLongFunction<? super T>)
* summarizingDouble(ToDoubleFunction<? super T>)

## Min / Max & Reduction
* minBy(Comparator<? super T>)
* maxBy(Comparator<? super T>)
* reducing(BinaryOperator<T> op)
* reducing(T identity, BinaryOperator<T> op)
* reducing(U identity, Function<? super T, ? extends U> mapper, BinaryOperator<U> op)

| Method                                 | Return Type   | Notes                      |
| -------------------------------------- | ------------- | -------------------------- |
| `minBy(Comparator)`                    | `Optional<T>` | Finds min using comparator |
| `maxBy(Comparator)`                    | `Optional<T>` | Finds max using comparator |
| `reducing(BinaryOperator)`             | `Optional<T>` | Reduces without identity   |
| `reducing(T identity, BinaryOperator)` | `T`           | Reduces with identity      |
| `reducing(identity, mapper, combiner)` | `U`           | Map + reduce in one step   |


## Grouping & Partitioning
**Grouping operations:**

* groupingBy(Function<? super T, ? extends K> classifier)
* groupingBy(Function<? super T, ? extends K> classifier, Collector<? super T, A, D> downstream)
* groupingBy(Function<? super T, ? extends K> classifier, Supplier<Map<K,V>> mapFactory, Collector<? super T, A, D> downstream)

**Concurrent grouping:**

* groupingByConcurrent(...) (same variants as above but returns concurrent Map) 

| Variant                                              | Use When...                                                                        |
| ---------------------------------------------------- | ---------------------------------------------------------------------------------- |
| 1️⃣ `groupingBy(classifier)`                         | You just want to group into `List`s.                                               |
| 2️⃣ `groupingBy(classifier, downstream)`             | You want to apply an aggregation (like `counting()` or `mapping()`) to each group. |
| 3️⃣ `groupingBy(classifier, mapFactory, downstream)` | You want control over the **Map type** (like `TreeMap`) and aggregation logic.     |

| Method Signature                                 | Returns            | Notes                     |
| ------------------------------------------------ | ------------------ | ------------------------- |
| `groupingBy(classifier)`                         | `Map<K, List<T>>`  | Default grouping          |
| `groupingBy(classifier, downstream)`             | `Map<K, D>`        | Group + reduce            |
| `groupingBy(classifier, mapFactory, downstream)` | `Custom Map<K, D>` | Group + reduce + map type |


## Partitioning

* partitioningBy(Predicate<? super T>)
* partitioningBy(Predicate<? super T>, Collector<? super T, A, R> downstream)

| Variant                                 | Return Type             | Use Case                           |
| --------------------------------------- | ----------------------- | ---------------------------------- |
| `partitioningBy(predicate)`             | `Map<Boolean, List<T>>` | Simple partitioning into two lists |
| `partitioningBy(predicate, downstream)` | `Map<Boolean, D>`       | Partitioning with aggregation      |


## String Joining
* joining()
* joining(CharSequence delimiter)
* joining(CharSequence delimiter, CharSequence prefix, CharSequence suffix)

## Transforming & Composing Collectors

* mapping(Function<? super T, U> mapper, Collector<? super U, A, R> downstream)
* filtering(Predicate<? super T> predicate, Collector<? super T, A, R> downstream)
* flatMapping(Function<? super T, Stream<? extends U>> mapper, Collector<? super U, A, R> downstream)
* collectingAndThen(Collector<T, A, R> downstream, Function<R, RR> finisher)
* teeing(Collector<? super T, A1, R1> c1, Collector<? super T, A2, R2> c2, BiFunction<? super R1, ? super R2, RR> merger)


## Summary Table

| Category                    | Methods                                                               |
| --------------------------- | --------------------------------------------------------------------- |
| **Collection Builders**     | `toList`, `toSet`, `toCollection`, `toUnmodifiableList/Set/Map`       |
| **Counting & Summaries**    | `counting`, `summingX`, `averagingX`, `summarizingX`                  |
| **Min/Max & Reducing**      | `minBy`, `maxBy`, `reducing(...)` variants                            |
| **Grouping & Partitioning** | `groupingBy(...)`, `groupingByConcurrent(...)`, `partitioningBy(...)` |
| **String Joining**          | `joining()` variants                                                  |
| **Collector Composition**   | `mapping`, `filtering`, `flatMapping`, `collectingAndThen`, `teeing`  |


