## What is LinkedHashSet?
LinkedHashSet is a Set implementation in Java that:
  * Maintains insertion order of elements
  * Does not allow duplicates
  * Is backed internally by a LinkedHashMap
  * It combines the uniqueness property of a HashSet with a predictable iteration order.

## Key Difference from LinkedHasMap

LinkedHashMap can be configured to maintain access order (i.e., reorder elements when they are accessed), by passing true to the accessOrder parameter in its constructor.

```java
LinkedHashMap<K, V> map = new LinkedHashMap<>(initialCapacity, loadFactor, true); // access order
```

LinkedHashSet, however, does not support access-ordering. It only maintains insertion order.