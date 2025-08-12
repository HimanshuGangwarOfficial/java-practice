## BlockingQueue

java.util.concurrent.BlockingQueue interface is added in Java 1.5 along with various other concurrent Utility classes like ConcurrentHashMap, Counting Semaphore, CopyOnWriteArrrayList.


* BlockingQueue not only stores elements, but also supports flow control by introducing blocking if either BlockingQueue is full or empty.
* The insertion of elements takes place when the queue is not completely filled otherwise the thread performing the operation will get blocked. It will wait for till the space is available in the queue to accommodate the new element. And when an element has to be dequeued from the queue, the operation gets blocked if the queue is empty. It will wait till an element is inserted into the queue.
* In simple words, the **take()** method of BlockingQueue will block if Queue is empty and **put()** method of BlockingQueue will block if Queue is full. This will enhance flow control by activating blocking, in case a thread is trying to dequeue an empty queue or enqueue a full queue. In either case, this interface comes in handy.
* Because of this property BlockingQueue is an ideal choice for implementing **Producer-Consumer design pattern**, where one thread insert element into BlockingQueue and other thread consumes it.
* BlockingQueue in Java doesn’t allow null elements, implementation of BlockingQueue like **ArrayBlockingQueue**, **LinkedBlockingQueue** throws **NullPointerException** when you try to add null on queue.

## Types Of Blocking Queue
**Unbounded Queue:** An unbounded Queue is one which is initialized without capacity, actually by default it initialized with Integer.MAX_VALUE. In the case of an unbounded blocking queue, the queue will never block because it could grow to a very large size. when you add elements its size grows.
```java
BlockingQueue blockingQueue = new LinkedBlockingDeque();
```

**Bounded Queue:** A bounded queue is created by passing the capacity of the queue in constructor and call to put() will be blocked if BlockingQueue is full.
```java
BlockingQueue blockingQueue = new LinkedBlockingDeque(5);
```

Example:
```java
/*Bounded BlockingQueue */
BlockingQueue < String > namebQueue = new ArrayBlockingQueue < String > (3);
namebQueue.put("Catherine Bell");
System.out.println("Catherine Bell is added in the list");
namebQueue.put("James Denton");
System.out.println("James Denton is added in the list");
namebQueue.put("Bailee Madison");
System.out.println("Bailee Madison is added in the list");
namebQueue.put("Rhys Matthew Bond"); //list is full, so this will not be added
System.out.println("Rhys Matthew Bond is added in the list");
```
Output:
```java

Catherine Bell is added in the list
James Denton is added in the list
Bailee Madison is added in the list
```


## Why and when do we need to use BlockingQueue?
* BlockingQueue in Java is considered as the thread-safe collection because it can be helpful in multi-threading operations.
* Let’s assume, one thread is inserting elements to the queue and another thread is removing elements. If the first thread is slow, then the blocking queue can make the second thread wait until the first thread completes its operation.
* Because of it’s behavior we can use BlockingQueue to solve producer consumer problem.



## Summary: BlockingQueue

### 1. ArrayBlockingQueue<E>
**Characteristics:**
* Bounded queue backed by a fixed-size array
* FIFO ordering
* Single lock used for both put and take operations

**Real-World Example**:
Printing system buffer
* Imagine a network printer: it can accept only a limited number of print jobs at a time. Jobs beyond that must wait until the queue has space.

**Use When:**
* You need a simple, bounded buffer
* You want to control memory use explicitly

### 2. LinkedBlockingQueue<E>
**Characteristics:**
* Optionally bounded (can be unbounded by default)
* Backed by a linked list
* Uses separate locks for put and take → better concurrency

**Real-World Example:**
Web server request queue
* Multiple threads (users) make requests, which are stored until a worker thread (consumer) handles each one.
* Executors.newFixedThreadPool(n), Executors.newSingleThreadExecutor() Uses this Blocking Queue

**Use When:**
* You need an efficient, scalable queue
* Suitable for thread pools (ExecutorService uses this by default)

### 3. PriorityBlockingQueue<E>
**Characteristics:**
* Unbounded
* Orders elements using natural ordering or a custom comparator
* Not FIFO — based on priority (min-heap)

**Real-World Example:**
Task scheduler
* Imagine a background job scheduler that should always run higher priority tasks first, even if they were added later.

**Use When:**
* You need priority-based task execution
* Don't require strict insertion order

### 4. DelayQueue<E extends Delayed>
**Characteristics:**
* Unbounded
* Elements become available only after a delay
* Internally backed by a **priority queue** sorted by delay time

**Real-World Example:**
Email retry system
* Failed emails are scheduled to retry after 5 minutes, 10 minutes, etc., depending on how many times they've failed.
* Executors.newScheduledThreadPool(n) uses DelayedQueue

**Use When:**
* You want scheduled or delayed task execution
* Use with objects implementing Delayed

### 5. SynchronousQueue<E>
**Characteristics:**
* No capacity at all (zero-length queue)
* Every put() must wait for a matching take()
* No internal storage — acts as a handoff mechanism

**Real-World Example:**
Thread handoff
* In a dispatcher system, the dispatcher passes a task directly to a worker thread — only if the worker is ready.

**Use When:**
* You need direct handoff between producer and consumer
* Useful in thread pool executors with direct handoff (e.g., Executors.newCachedThreadPool())

### 6. LinkedTransferQueue<E>
**Characteristics:**
* Unbounded
* A hybrid: works like LinkedBlockingQueue, but supports transfer() operations
* Allows producer to wait until consumer receives the element

* Real-World Example:
Message broker system
* A publisher wants to guarantee that a message is not just added to a queue but actually received by a subscriber.

**Use When:**
* You want the ability to block until item is consumed (transfer())


## Summary: Concurrent Queue

### 1. ConcurrentLinkedQueue<E>
**Characteristics:**
* A thread-safe, non-blocking, FIFO queue
* Implements Queue<E>
* Based on lock-free linked nodes (Singly LinkedList)
* Uses CAS (Compare-And-Swap) for concurrency (no locks)

**Internal Details:**
* Uses a singly linked list
* offer(E) adds at the tail
* poll() removes from the head
* No capacity restrictions (unbounded)

###  2. ConcurrentLinkedDeque<E>
**Characteristics:**
* A thread-safe, non-blocking, double-ended queue
* Implements Deque<E>
* Backed by a doubly-linked list
* Also uses CAS for updates

**Internal Details:**
* Allows insertion/removal at both ends
* offerFirst(), pollLast(), peekLast() etc.