Reference:
* https://javaconceptoftheday.com/how-hashmap-works-internally-in-java/

## HashMap Internal Working
HashMap (from Java 8 onward) uses:
* An array of buckets: Node<K,V>[] table
* Each bucket is a linked list of entries (or a red-black tree if too many collisions occur)

```java
public interface Map<K, V> {
    interface Entry<K, V> {
        K getKey();
        V getValue();
        V setValue(V value);
        boolean equals(Object o);
        int hashCode();
    }
}
```
```java
static class Node<K,V> implements Map.Entry<K,V> {
    final int hash;
    final K key;
    V value;
    Node<K, V> next;
    // Implements getKey(), getValue(), setValue(), etc.
}
```

## put(key, value)
### 1. Hash Calculation
````java
int hash = hash(key.hashCode());
````
### 2. Determine Bucket Index
````java
index = (n - 1) & hash
````
### 3. Check for Existing Entry (Collision Handling)
At this index:
* If the bucket is empty, a new Node (or Entry) is created and placed there.
* If there is already an entry (collision), it checks:
    * If the keys are equal (uses equals() method to check equality), it replaces the value.
    * If not, it traverses the linked list or tree at that bucket to:
        * Find an existing key to replace, or
        * Add a new node at the end of the chain.

If the number of entries in a bucket exceeds a threshold (usually 8), it converts the list into a balanced tree (Red Black Tree) to improve performance.

### 4. Resize if Necessary
If the number of key-value pairs exceeds the threshold (typically 0.75 * capacity), the HashMap will resize:

* The array size doubles.
* All entries are rehashed and redistributed to new buckets.

### 5. Return Value
* If the key already existed, put() returns the old value.
* If it's a new key, it returns null.

## get(key)

### 1. Hash Calculation
````java
int hash = hash(key.hashCode());
````
### 2. Determine Bucket Index
````java
index = (n - 1) & hash
````

### 3. Search Bucket
At the computed index:

* If the bucket is null → return null (key not present).
* If there's a node:
    * Compare the node’s hash first and then  key using .equals(): (if (node.hash == hash && (node.key == key || key.equals(node.key))))
    * If a match is found → return the value.
    * If not:
        * Traverse the linked list (for chained entries), or
        * Traverse the red-black tree (if bucket is treeified).

### 4. Return the Value
* If a matching key is found → return the associated value.
* If no match is found → return null.


| Feature                                | `HashMap`                                                              | `Hashtable`                                               |
| -------------------------------------- | ---------------------------------------------------------------------- | --------------------------------------------------------- |
| **Thread Safety**                      | ❌ Not synchronized (not thread-safe)                                   | ✅ Synchronized (thread-safe)                              |
| **Performance**                        | Faster (no locking overhead)                                           | Slower (due to synchronization)                           |
| **Null Keys/Values**                   | Allows one `null` key and multiple `null` values                       | ❌ Doesn't allow any `null` key or value                   |
| **Introduced In**                      | Java 1.2                                                               | Java 1.0 (legacy)                                         |
| **Iterator Type**                      | Uses **fail-fast** iterator (throws `ConcurrentModificationException`) | Uses **enumeration**, not fail-fast                       |
| **Legacy Status**                      | Part of the Java Collections Framework                                 | Legacy class, not recommended for new code                |
| **Usage in Multithreaded Environment** | Use with external synchronization or use `ConcurrentHashMap`           | Can be used directly in multithreaded code (but outdated) |

## Internal Data Structure

* ✅ HashMap uses a hash table data structure internally.
* ❌ HashMap is not backed by the Java class Hashtable.

| Term                              | Meaning                                                                                          |
| --------------------------------- | ------------------------------------------------------------------------------------------------ |
| **`Hashtable` (Java class)**      | A legacy Java class (`java.util.Hashtable`) with synchronized methods — separate from `HashMap`. |
| **"hash table" (data structure)** | A general computer science concept: an array + hashing function for storing key-value pairs.     |



## What Happens If You Use a Custom Object as a HashMap Key Without Overriding equals() and hashCode()?
➤ Short Answer:
The HashMap will treat every object as unique, even if their fields are identical — because by default:

* Object.hashCode() returns a memory-based hash (based on the object's identity).
* Object.equals() compares reference equality (==).