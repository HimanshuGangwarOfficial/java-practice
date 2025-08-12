## TreeMap

The TreeMap class, located in the java.util package, is a map implementation that stores key-value pairs in a sorted order based on the keys. Unlike HashMap, which is unordered, TreeMap uses a Red-Black Tree, a self-balancing binary search tree, to organize keys, ensuring that operations like retrieval and iteration are performed in sorted order. It implements the NavigableMap interface, which provides methods for navigating the map, such as finding the closest keys or submaps.

* Key-value pairs: Each unique key maps to a single value.
* Sorted keys: Keys are maintained in natural order or a custom order defined by a Comparator.
* Logarithmic performance: O(log n) time for put, get, and remove operations.
* Non-synchronized: Not thread-safe by default, requiring explicit synchronization for concurrent use.
* No null keys: Null keys are not allowed due to sorting requirements, but null values are permitted.

## Why Choose TreeMap?
TreeMap is ideal for applications requiring sorted key-value mappings. Its advantages include:

* Automatic sorting: Keys are kept in order without manual intervention.
* Navigation methods: Supports operations like ceilingKey, floorKey, and subMap for precise access.
* Unique keys: Ensures no duplicate keys, overwriting values for existing keys.
* Type safety: Supports generics for compile-time type checking

## Key Comparison
TreeMap sorts keys by:

* Natural ordering: Keys must implement the Comparable interface (e.g., String, Integer).
* Custom ordering: A Comparator can be provided at construction to define order.
* No null keys: Null keys throw NullPointerException because they cannot be compared. Null values are allowed.
```java
TreeMap scores = new TreeMap<>();
scores.put("Alice", 90);
scores.put("Bob", 85);
scores.put("Alice", 95); // Overwrites value to 95


TreeMap reverseScores = new TreeMap<>(Comparator.reverseOrder());
reverseScores.put("Alice", 90);
reverseScores.put("Bob", 85); // Stored as: Bob=85, Alice=90
```

## Thread Safety and TreeMap
TreeMap is not thread-safe, and concurrent modifications can cause ConcurrentModificationException. For thread-safe operations:

### Synchronized Map:
```java
import java.util.Collections;

Map syncMap = Collections.synchronizedMap(new TreeMap<>());
```
Use synchronized blocks for iteration:
```java
synchronized (syncMap) {
      for (Map.Entry entry : syncMap.entrySet()) {
          System.out.println(entry);
      }
}
```

### ConcurrentSkipListMap: 
Use ConcurrentSkipListMap for a thread-safe, sorted map:
```java
import java.util.concurrent.ConcurrentSkipListMap;

ConcurrentSkipListMap concurrentMap = new ConcurrentSkipListMap<>();
```