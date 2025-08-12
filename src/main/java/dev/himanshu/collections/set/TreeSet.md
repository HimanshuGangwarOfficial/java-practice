## What is TreeSet in Java?
TreeSet is a sorted and navigable implementation of the Set interface in Java. It stores unique elements (no duplicates), and maintains them in natural ordering or by a custom comparator you provide.

## Internals of TreeSet

Internally, TreeSet is implemented using a TreeMap. Specifically:

```java
private transient NavigableMap<E,Object> m;

public TreeSet() {
    this.m = new TreeMap<>();
}

```
* When you add an element to the TreeSet, it calls m.put(element, PRESENT);, where PRESENT is just a dummy object.
* Since TreeMap is a Red-Black Tree (a type of self-balancing binary search tree), TreeSet maintains its elements in sorted order.

## Sorting Order
1. Natural Ordering
   If your elements implement the Comparable interface, the TreeSet will use that to sort.
```java
TreeSet<Integer> set = new TreeSet<>();
set.add(5);
set.add(1);
set.add(3);
// Elements stored as: [1, 3, 5]

```
2. Custom Comparator
      You can pass a Comparator to the constructor for custom sorting:
```java
TreeSet<String> set = new TreeSet<>(Comparator.reverseOrder());
set.add("apple");
set.add("banana");
set.add("cherry");
// Stored in descending order
```


## NavigableSet Methods
Since TreeSet implements NavigableSet, it supports useful methods:

| Method        | Description                       |
| ------------- | --------------------------------- |
| `lower(e)`    | Element < e                       |
| `floor(e)`    | Element ≤ e                       |
| `ceiling(e)`  | Element ≥ e                       |
| `higher(e)`   | Element > e                       |
| `pollFirst()` | Removes and returns first element |
| `pollLast()`  | Removes and returns last element  |


##  Important Notes
Adding a non-comparable element without a comparator will throw a ClassCastException.

