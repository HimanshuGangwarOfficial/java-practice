Reference:
* https://www.sparkcodehub.com/java/collections/priorityqueue

## PriorityQueue

* The PriorityQueue class in Java is a vital component of the Java Collections Framework (JCF), offering a powerful way to manage elements based on their priority.
* As an implementation of the Queue interface, PriorityQueue stores elements in a way that ensures the highest (or lowest) priority element is always readily accessible, making it ideal for applications like **task scheduling**, **event-driven systems**, or algorithms such as **Dijkstra’s shortest path**.
* Unlike a standard queue, which follows a first-in, first-out (FIFO) order, PriorityQueue orders elements according to their natural ordering or a custom comparator, using a **heap data structure** internally.

## What is PriorityQueue in Java?
* The PriorityQueue class, located in the **java.util** package, is a queue implementation that orders elements based on their priority, typically using a **min-heap** (where the smallest element is at the head) or a custom ordering defined by a Comparator. 
* It implements the **Queue** interface, which extends **Collection**, but differs from other queues like **LinkedList** by prioritizing elements rather than processing them in insertion order.
* Key characteristics of PriorityQueue:

  1. Priority-based ordering: Elements are ordered by natural order (via Comparable) or a custom Comparator.
  2. No duplicates restriction: Allows duplicate elements, unlike sets.
  3. Unbounded but capacity-managed: Grows dynamically but has an initial capacity.
  4. Non-synchronized: Not thread-safe by default, requiring explicit synchronization for concurrent use.
  5. No null elements: Null elements are not allowed due to comparison requirements.

## Why Choose PriorityQueue?
PriorityQueue is ideal for scenarios where elements need to be processed based on priority rather than arrival order. Its advantages include:

* Efficient priority management: Automatically maintains the highest/lowest priority element at the head.
* Logarithmic performance: O(log n) for insertions and deletions, O(1) for peeking.
* Flexible ordering: Supports natural ordering or custom comparators for diverse use cases.
* Type safety: Uses generics for compile-time type checking

## How PriorityQueue Works Internally
Understanding PriorityQueue’s internal mechanics is key to using it effectively. It relies on a binary heap, typically a min-heap, to manage elements efficiently.

### Binary Heap Structure
A binary heap is a complete binary tree where each node satisfies the heap property:

* Min-heap (default): The parent node’s value is less than or equal to its children’s values, ensuring the smallest element is at the root.
* Max-heap (via Comparator): The parent node’s value is greater than or equal to its children’s, ensuring the largest element is at the root.

The heap is implemented as an array, where for a node at index i:

* Left child: 2*i + 1
* Right child: 2*i + 2
* Parent: (i-1)/2

This array-based structure is memory-efficient and supports heap operations.

## Element Comparison
PriorityQueue orders elements by:

* Natural ordering: Elements must implement Comparable (e.g., Integer, String). For example, Integer uses numerical order, with smaller values having higher priority in a min-heap.
* Custom ordering: A Comparator can be provided at construction to define priority (e.g., for a max-heap).
* No nulls: Null elements throw NullPointerException because they cannot be compared.
* For example:

```java
PriorityQueue pq = new PriorityQueue<>(); // Min-heap
pq.add(5);
pq.add(2); // Root is 2 (smallest)
```

## Heap Operations
* Insertion (add/offer): Adds the element at the end of the array and “bubbles up” (sift-up) by swapping with its parent until the heap property is restored. Time: O(log n).
* Removal (poll): Removes the root (highest priority), moves the last element to the root, and “bubbles down” (sift-down) by swapping with the smaller child until the heap property is restored. Time: O(log n).
* Peek: Returns the root without removal. Time: O(1).

## Capacity Management
* Initial capacity: Default is 11 elements.
* Dynamic resizing: If full, the array doubles in size (or grows by 50% for large queues), copying elements (O(n)).
* Custom capacity: Can be specified at construction.
* Example:
```java
PriorityQueue pq = new PriorityQueue<>(20); // Initial capacity of 20
```

## Performance Considerations
* Add/Offer: O(log n) due to sift-up.
* Poll/Remove (head): O(log n) due to sift-down.
* Peek: O(1) for accessing the root.
* Contains/Remove (non-head): O(n) for linear search.
* Iteration: O(n), but not guaranteed in priority order (heap order).

* PriorityQueue is optimized for priority-based access, not random access or searching.


## Key Methods of PriorityQueue
PriorityQueue provides a robust API, inherited from Queue and Collection.

### Adding Elements
* **add(E e)**: Inserts the element, throwing an exception if invalid (e.g., null).
```java
pq.add(3); // Adds 3, reorders heap
```
* offer(E e): Similar to add, but returns false if insertion fails (rare).
```java
boolean success = pq.offer(4); // true if added
```
* addAll(Collection<? extends E> c): Adds all elements from a collection.
```java
pq.addAll(Arrays.asList(1, 6));
```

### Removing Elements
* poll(): Removes and returns the head (highest priority), or null if empty.
```java
Integer head = pq.poll(); // Returns smallest element
```
* remove(Object o): Removes the first occurrence of the element (O(n) due to linear search).
```java
boolean removed = pq.remove(5); // true if 5 was removed
```

* clear(): Removes all elements.
```java
pq.clear(); // Empties the queue
```

### Accessing Elements
* peek(): Returns the head without removing it, or null if empty.
```java
Integer head = pq.peek(); // Returns smallest element
```

* contains(Object o): Checks if the element exists (O(n)).
```java
boolean has5 = pq.contains(5);
```

### Size and Status
* size(): Returns the number of elements.
```java
int size = pq.size();
```

* isEmpty(): Checks if the queue is empty.
```java
boolean empty = pq.isEmpty();
```


## Iterating Over a PriorityQueue
PriorityQueue supports iteration, but the order is not guaranteed to be the priority order (it reflects the heap’s internal array, not sorted order). Use poll() for priority-ordered access.

```java
//Using a for-each Loop
for (Integer num : pq) {
    System.out.println(num); // Heap order, not priority order
}

//Using Iterator
import java.util.Iterator;

Iterator iterator = pq.iterator();
while (iterator.hasNext()) {
    Integer num = iterator.next();
    if (num == 5) {
        iterator.remove(); // Safely removes 5 (O(n))
    }
}

//Using forEach (Java 8+)
pq.forEach(num -> System.out.println(num));

//For priority-ordered processing, repeatedly call poll():

while (!pq.isEmpty()) {
    System.out.println(pq.poll()); // Prints in priority order
}
```

## Thread Safety and PriorityQueue
PriorityQueue is not thread-safe, and concurrent modifications can cause **ConcurrentModificationException** or data corruption. For thread-safe operations:

**Synchronized Queue:**
```java
import java.util.Collections;

Queue syncQueue = Collections.synchronizedCollection(new PriorityQueue<>());
```

Use synchronized blocks for iteration or modifications:
```java
synchronized (syncQueue) {
    while (!syncQueue.isEmpty()) {
        System.out.println(syncQueue.poll());
    }
}
```

**Concurrent Alternatives:** For concurrent priority queues, consider ConcurrentSkipListSet (for unique elements) or third-party libraries, as Java’s standard library lacks a direct concurrent priority queue.

## PriorityQueue vs. Other Queue Implementations
* **PriorityQueue vs. LinkedList (Queue):** PriorityQueue orders elements by priority (O(log n) insertions), while LinkedList as a queue follows FIFO or LIFO (O(1) at ends) (see LinkedList).
* **PriorityQueue vs. ArrayDeque:** PriorityQueue is priority-based, while ArrayDeque is a double-ended queue for FIFO/LIFO with O(1) operations (see Deque).
* **PriorityQueue vs. TreeSet:** PriorityQueue allows duplicates and is queue-focused, while TreeSet ensures unique, sorted elements