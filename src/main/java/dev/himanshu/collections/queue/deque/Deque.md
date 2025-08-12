## Deque

Short for "double-ended queue," Deque allows elements to be added or removed from both the head and tail, making it ideal for applications requiring flexible access, such as task scheduling, undo mechanisms, or sliding window algorithms. Implementations like ArrayDeque and LinkedList provide efficient ways to use Deque, catering to different performance needs.

## What is Deque in Java?
* The Deque interface, located in the java.util package, extends the Queue interface, which itself extends Collection. It defines a double-ended queue, allowing operations at both ends (head and tail). Unlike a standard queue (e.g., FIFO with LinkedList), Deque supports both FIFO (first-in, first-out) and LIFO (last-in, first-out) behaviors, making it suitable for use as a queue or stack.
* Key characteristics of Deque:

  1. Double-ended: Supports adding/removing elements at both head and tail.
  2. Flexible operations: Provides methods for queue, stack, and list-like behaviors.
  3. No duplicates restriction: Allows duplicate elements, unlike sets.
  4. Non-synchronized: Implementations like ArrayDeque are not thread-safe by default.
  5. No null elements: Most implementations (e.g., ArrayDeque) prohibit nulls due to ambiguity in return values.

## Key Implementations of Deque
Deque is an interface, so it requires concrete implementations. The two primary ones are:

* **ArrayDeque**: Uses a resizable circular array, optimized for O(1) operations at both ends. Preferred for most use cases due to efficiency.
* **LinkedList**: Uses a doubly-linked list, supporting O(1) operations at ends but with higher memory overhead. Also implements List for index-based access

## Why Choose Deque?
Deque is ideal for scenarios requiring flexible element access at both ends. Its advantages include:

* Versatility: Supports queue (FIFO), stack (LIFO), and double-ended operations.
* Efficient implementations: ArrayDeque offers O(1) performance for most operations.
* Type safety: Uses generics for compile-time type checking (see generics).
* Dynamic sizing: Grows or shrinks as needed, unlike fixed-size arrays.
* For example, if you’re implementing an undo feature in a text editor, Deque as a stack (via ArrayDeque) can efficiently track actions, allowing addition and removal from the top.

## How Deque Works Internally
Understanding the internal mechanics of Deque implementations helps in choosing the right one for your needs.

### ArrayDeque Internals

ArrayDeque uses a circular array to store elements, with pointers to the head and tail:

* Circular array: Elements wrap around the array’s end, avoiding wasted space.
* Head and tail pointers: Track the first and last elements, updated during operations.
* Resizing: When full, the array doubles in size (O(n) copy operation). When sparse, it may shrink.
* Performance: O(1) amortized time for add/remove at ends, as operations adjust pointers.
* For example, adding to the tail increments the tail pointer (modulo array size), and removing from the head increments the head pointer.

### LinkedList Internals (as Deque)
LinkedList uses a doubly-linked list:

* Nodes: Each element is a node with references to the previous and next nodes.
* Head and tail references: Point to the first and last nodes for O(1) access.
* Performance: O(1) for add/remove at ends, but higher memory overhead due to node pointers.

## Performance Considerations
### ArrayDeque:
* Add/Remove (ends): O(1) amortized.
* Add/Remove (middle): Not supported directly.
* Memory: More efficient due to contiguous array storage.
### LinkedList:
* Add/Remove (ends): O(1).
* Add/Remove (middle): O(n) due to traversal.
* Memory: Higher overhead from node pointers.
* Iteration: O(n) for both, but ArrayDeque is faster due to cache locality.
* Nulls: ArrayDeque throws NullPointerException for nulls; LinkedList allows them.

## Creating and Initializing a Deque
Creating a Deque involves choosing an implementation, typically ArrayDeque.

### Basic Creation (ArrayDeque)
```java
import java.util.ArrayDeque;
import java.util.Deque;

Deque deque = new ArrayDeque<>();
deque.addFirst("Alice");
deque.addLast("Bob");
```

This creates a type-safe Deque with generics.

### Using LinkedList as Deque
```java
import java.util.LinkedList;

Deque deque = new LinkedList<>();
deque.addFirst("Alice");
deque.addLast("Bob");
```

Specifying Initial Capacity (ArrayDeque)
```java
Deque deque = new ArrayDeque<>(20); // Initial capacity of 20
```

Initializing with Elements
```java
import java.util.Arrays;

Deque deque = new ArrayDeque<>(Arrays.asList("Alice", "Bob", "Charlie"));
```


## Key Methods of Deque
Deque provides a rich API, supporting operations at both ends, with two method styles:

* Exception-throwing methods: Throw exceptions for invalid operations (e.g., addFirst, removeFirst).
* Non-exception methods: Return special values (e.g., offerFirst, pollFirst) for safer use.

### Adding Elements
addFirst(E e) / offerFirst(E e): Adds to the head.
```java
deque.addFirst("Charlie"); // Throws exception if fails
boolean success = deque.offerFirst("Dave"); // Returns false if fails
```

addLast(E e) / offerLast(E e): Adds to the tail.
```java
deque.addLast("Eve"); // Throws exception
deque.offerLast("Frank"); // Returns false if fails
```

push(E e): Adds to the head (stack operation, like addFirst).
```java
deque.push("Grace"); // Throws exception
```

add(E e) / offer(E e): Adds to the tail (queue operation, like addLast).
```java
deque.add("Henry"); // Throws exception
deque.offer("Ian"); // Returns false
```

### Removing Elements
removeFirst() / pollFirst(): Removes and returns the head.
```java
String head = deque.removeFirst(); // Throws NoSuchElementException if empty
String head = deque.pollFirst(); // Returns null if empty
```

removeLast() / pollLast(): Removes and returns the tail.
```java
String tail = deque.removeLast(); // Throws exception
String tail = deque.pollLast(); // Returns null
```

pop(): Removes and returns the head (stack operation, like removeFirst).
```java
String top = deque.pop(); // Throws exception
```

poll() / remove(): Removes and returns the head (queue operation, like pollFirst).
```java
String head = deque.poll(); // Returns null
```

remove(Object o): Removes the first occurrence (O(n)).
```java
boolean removed = deque.remove("Bob"); // true if removed
```

clear(): Removes all elements.
```java
deque.clear();
```


### Accessing Elements
getFirst() / peekFirst(): Returns the head without removing it.
```java
String head = deque.getFirst(); // Throws exception if empty
String head = deque.peekFirst(); // Returns null if empty
```

getLast() / peekLast(): Returns the tail without removing it.
```java
String tail = deque.getLast(); // Throws exception
String tail = deque.peekLast(); // Returns null
```

peek() / element(): Returns the head (queue operation, like peekFirst).
```java
String head = deque.peek(); // Returns null
String head = deque.element(); // Throws exception
```

### Size and Status
size(): Returns the number of elements.
```java
int size = deque.size();
```

isEmpty(): Checks if the deque is empty.
```java
boolean empty = deque.isEmpty();
```

contains(Object o): Checks if the element exists (O(n)).
```java
boolean hasBob = deque.contains("Bob");
```

## Iterating Over a Deque
Deque supports iteration in insertion order, with methods to traverse forward or backward.

```java
//Using a for-each Loop
for (String name : deque) {
    System.out.println(name); // Head to tail
}
//Using Iterator
import java.util.Iterator;

Iterator iterator = deque.iterator();
while (iterator.hasNext()) {
    String name = iterator.next();
    if (name.equals("Bob")) {
        iterator.remove(); // Safely removes
    }
}
//Using Descending Iterator
//For tail-to-head traversal:

Iterator descendingIterator = deque.descendingIterator();
while (descendingIterator.hasNext()) {
    System.out.println(descendingIterator.next()); // Tail to head
}
//Using forEach (Java 8+)
deque.forEach(name -> System.out.println(name));
```


## Thread Safety and Deque
**ArrayDeque** and **LinkedList** are not thread-safe, and concurrent modifications can cause **ConcurrentModificationException**. For thread-safe operations:

```java
//Synchronized Deque:
import java.util.Collections;

Deque syncDeque = Collections.synchronizedCollection(new ArrayDeque<>());

//Use synchronized blocks for iteration or modifications:

synchronized (syncDeque) {
      for (String name : syncDeque) {
          System.out.println(name);
      }
  }

//  Concurrent Alternatives: For concurrent double-ended queues, consider ConcurrentLinkedDeque:
import java.util.concurrent.ConcurrentLinkedDeque;

Deque concurrentDeque = new ConcurrentLinkedDeque<>();
```