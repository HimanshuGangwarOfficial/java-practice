Reference:
* https://medium.com/zero-equals-false/arraylist-vs-linkedlist-vs-vector-22e1721a66b0
* https://www.sparkcodehub.com/java/collections/vector-and-stack

## ArrayList Vs LinkedList Vs Vector 


## How Data Stored
The fundamental difference of the three data structures above is the way they store their data which causes different performance for different operations. In Java (and also used in Kotlin), ArrayList and Vector uses an Array to store its elements, while LinkedList stores its elements in a doubly-linked-list.

Here is the code snippet how ArrayList store their elements in Array.
```java
/**
 * The array buffer into which the elements of the ArrayList are   
 * stored. The capacity of the ArrayList is the length of this 
 * array buffer. Any empty ArrayList with elementData == 
 * DEFAULTCAPACITY_EMPTY_ELEMENTDATA will be expanded to 
 * DEFAULT_CAPACITY when the first element is added.
 */
transient Object[] elementData; // non-private to simplify nested 
                                // class access
```
And here is how Vector store their elements also in Array
```java
/**
 * The array buffer into which the components of the vector are
 * stored. The capacity of the vector is the length of this array 
 * buffer, and is at least large enough to contain all the vector's 
 * elements.
 *
 * <p>Any array elements following the last element in the Vector 
 * are null.
 *
 * @serial
 */
protected Object[] elementData;
```
* In the above code snippet, we can see that both ArrayList and Vector stores its elements in a variable named elementData with Object[] as its type. Why Object[]? Object is a super-class of all classes in Java. By defining elementData as Object[], then elementData could store various types of elements, it could be String, Integer, Double, Float or custom class like Pair, TextView and so forth.

* Why ArrayList and Vector using an Array to store its data? As mentioned earlier, although ArrayList and Vector uses arrays to store its data, ArrayList and Vector has the ability to have dynamic sizes (resizable). When the array used in ArrayList and Vector is full, those can “grow” to enlarge its capacity. ArrayList and Vector increase its capacity by creating a new Array with size bigger than the previous size, then copies all the elements from the old Array to the new Array by using command Arrays.copyOf. Here is a code snippet of the program on ArrayList to enlarge its capacity (source: ArrayList.java).

```java
/**
  * Increases the capacity to ensure that it can hold at least the
  * number of elements specified by the minimum capacity argument.
  *
  * @param minCapacity the desired minimum capacity
  */
  private void grow(int minCapacity) {
      // overflow-conscious code
      int oldCapacity = elementData.length;
      int newCapacity = oldCapacity + (oldCapacity >> 1);
      if (newCapacity - minCapacity < 0)
          newCapacity = minCapacity;
      if (newCapacity - MAX_ARRAY_SIZE > 0)
          newCapacity = hugeCapacity(minCapacity);
      // minCapacity is usually close to size, so this is a win:
      elementData = Arrays.copyOf(elementData, newCapacity);
  }
```
And here is how Vector enlarge its capacity (source: Vector.java)

```java
private void grow(int minCapacity) {
    // overflow-conscious code
    int oldCapacity = elementData.length;
    int newCapacity = oldCapacity + ((capacityIncrement > 0) ?
                                     capacityIncrement : oldCapacity);
    if (newCapacity - minCapacity < 0)
        newCapacity = minCapacity;
    if (newCapacity - MAX_ARRAY_SIZE > 0)
        newCapacity = hugeCapacity(minCapacity);
    elementData = Arrays.copyOf(elementData, newCapacity);
}
```

Vector implementation is almost identical to ArrayList, and the only difference is all operations in Vector are synchronized that makes any method that touches the Vector’s contents is thread safe.

* So which one better, ArrayList, LinkedList or Vector? To answer this question lets compare the performance for common operations inside ArrayList and LinkedList. Since the ArrayList and Vector implementation is almost identical, their performance also would be nearly the same.

![img.png](img.png)

* From the table above, we can see that there are no silver bullet for all operations. ArrayList is superior to LinkedList at random access (get). ArrayList better than LinkedList because ArrayList stores its elements in an Array while LinkedList stores its elements within the linked Node. For example, to get the 5th element, ArrayList and Vector can directly get its element by using index since ArrayList and Vector essentially is an array, while LinkedList must be iterate to find out fifth element, because in LinkedList, we can only know the first and last element only.
* For insertFirst and deleteFirst, LinkedList is superior to ArrayList. ArrayList requires great effort to add an element at the beginning (first index) or delete the first element because ArrayList must shift the following elements after addition or deletion. While LinkedList only need to replace/set its pointers. As for other functions, both ArrayList and LinkedList have relatively the same performance.
* So which one better, ArrayList, LinkedList or Vector? Depend on your needs. If you use random access (get) more often, then ArrayList and Vector is a good choice. Choose Vector if you need a thread-safe collection. But if you frequently make additions or deletions on the first position (index), LinkedList is a better choice.


## Thread Safety and Alternatives for Vector and Stack
Vector and Stack are thread-safe due to synchronized methods, making them suitable for simple concurrent applications. However, this synchronization reduces performance compared to unsynchronized alternatives.

### Modern Alternatives
* **For Vector:**
Use ArrayList with **Collections.synchronizedList()** for thread safety:
```java
import java.util.Collections;
import java.util.ArrayList;

    List syncList = Collections.synchronizedList(new ArrayList<>());
```
Use CopyOnWriteArrayList for read-heavy scenarios (from java.util.concurrent).
* **For Stack:**
Use ArrayDeque or LinkedList as a Deque for LIFO operations (see Deque):
```java
import java.util.ArrayDeque;

    ArrayDeque stack = new ArrayDeque<>();
    stack.push("Task1");
    stack.pop();
```

These alternatives are faster and more flexible.