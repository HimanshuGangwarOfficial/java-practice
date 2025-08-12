## Internal Working of LinkedHashMap

It combines the hash table structure of HashMap with a doubly-linked list to maintain entry order.

## put()

When you insert a key-value pair, It behaves like a HashMap:
* Computes the hash.
* Finds the correct bucket (index in the array).
* If the key exists, updates the value.
* If not, creates a new node.

Extra in LinkedHashMap:

* The new node is appended to the end of the linked list (unless the key already existed).
* It updates the before and after pointers of the previous tail and the new node.
```java
map.put("A", 1);
map.put("B", 2);
map.put("C", 3);
```
Order in linked list: "A" → "B" → "C"

## get()

Hashing logic (same as HashMap):
* Calculates hash and finds the correct bucket.
* Traverses the bucket to find the node.

Extra in LinkedHashMap (if accessOrder = true):

* If access order is enabled (via constructor), the node is moved to the end of the linked list to mark it as most recently accessed.
```java
LinkedHashMap<String, Integer> map = new LinkedHashMap<>(16, 0.75f, true);
map.put("A", 1);
map.put("B", 2);
map.put("C", 3);
map.get("A");
```
Linked list order becomes: "B" → "C" → "A"

### Insertion Order vs. Access Order
**Insertion order (default):** Entries are iterated in the order they were added. Adding an existing key updates its value but does not change its position.
**Access order:** Entries are iterated from least recently accessed to most recently accessed. get, put, or putIfAbsent moves the entry to the end.


## Thread Safety and LinkedHashMap
LinkedHashMap is not thread-safe, and concurrent modifications can cause **ConcurrentModificationException** or data corruption. For thread-safe operations:
### Synchronized Map:
```java
import java.util.Collections;

Map syncMap = Collections.synchronizedMap(new LinkedHashMap<>());
```
Use synchronized blocks for iteration:
```java
synchronized (syncMap) {
      for (Map.Entry entry : syncMap.entrySet()) {
          System.out.println(entry);
      }
}
```
### ConcurrentHashMap: 
Use ConcurrentHashMap for high-concurrency, but it doesn’t maintain insertion order
```java
import java.util.concurrent.ConcurrentHashMap;

ConcurrentHashMap concurrentMap = new ConcurrentHashMap<>();
```

## LinkedHashMap vs. Other Map Implementations
* **LinkedHashMap vs. HashMap**: LinkedHashMap maintains insertion or access order with a slight overhead, while HashMap is unordered and slightly faster (see HashMap).
* **LinkedHashMap vs. TreeMap**: LinkedHashMap offers O(1) operations with insertion/access order, while TreeMap maintains sorted keys with O(log n) operations (see TreeMap).
* **LinkedHashMap vs. HashSet**: LinkedHashMap stores key-value pairs, while HashSet stores unique elements (keys only) (see HashSet).