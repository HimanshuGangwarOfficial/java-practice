## What is HashSet?
* HashSet is a Set implementation based on a hash table data structure.
* It implements the Set interface and does not allow duplicate elements.
* Internally, it is backed by a HashMap, where each element in the set is stored as a key in the map.

## Under the Hood: HashSet Uses HashMap
Internally, HashSet<E> is defined like this:

```java
public class HashSet<E> extends AbstractSet<E> implements Set<E>, Cloneable, Serializable {
    private transient HashMap<E,Object> map;

    // Dummy value to associate with each key
    private static final Object PRESENT = new Object();
}
```
When you call add(element), HashSet calls:
```java
map.put(element, PRESENT);
```
* The actual storage happens in the HashMap, with the set element as the key and a dummy object (PRESENT) as the value.
* If the element is not present, it's added to the backing HashMap → returns true.
* If it already exists, it's ignored (no duplicates) → returns false.
```java
HashSet<String> set = new HashSet<>();
set.add("Apple");
set.contains("Apple");
set.remove("Apple");
```
Internally
```java
map.put("Apple", PRESENT);
map.containsKey("Apple");
map.remove("Apple");
```


## Important Characteristics
* No duplicates: Adding the same element again does nothing.
* Allows one null element: Stored at the bucket for hash code 0.
* No ordering: Elements are not stored in insertion or sorted order. If you need ordering, use LinkedHashSet or TreeSet.
* Not thread-safe: Must be externally synchronized in multi-threaded environments (or use Collections.synchronizedSet() or ConcurrentHashMap.newKeySet()).