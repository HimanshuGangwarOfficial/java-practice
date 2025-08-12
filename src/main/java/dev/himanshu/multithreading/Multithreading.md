## Overall Important Subtopics of Multithreading and Concurrency:

### PART-1
* Introduction of Multithreading
* Benefits and Challenges of Multithreading
* Processes v/s Threads
* Multithreading in Java
* Java Memory Model of Process and thread 

### PART-2
#### Basics of Threads - Part1:
* Creating Threads
    * Extending the Thread Class
    * Implementing the Runnable Interface
* Thread Lifecycle
    * New
    * Runnable
    * Blocked
    * Waiting
    * Timed Waiting
    * Terminated

#### Basics of Thread - Part2 : Inter Thread Communication and Synchronization
* Synchronization and Thread Safety
    * Monitor Locks
    * Synchronized Methods
    * Synchronized Blocks
* Inter-Thread Communication
    * wait(), notify(), and notifyAll() methods
    * Producer-Consumer Problem - Assignment

### PART-3
#### Basics of Threads - Part3
* Producer-Consumer Problem - Solution discuss
* Stop, Resume, Suspended method is deprecated, understand why and its solution
* Thread Joining
* Volatile Keyword
* Thread Priority and Daemon Threads

### PART-4
#### Locks and Semaphores
* ReentrantLock
* ReadWriteLock
* StampedLock
* Semaphores
* ContDownLatch

Condition Interface

### PART-5
#### Atomic Variables
* AtomicInteger, AtomicLong, and AtomicBoolean
* AtomicReference and AtomicReferenceArray
* Compare-and-Swap Operations
* Atomic variable Vs Volatile


#### Concurrent Collections (already discussed during Collections topic, will provide working example for this)
* ConcurrentHashMap, ConcurrentSkipListMap (Synchronous alternative for TreeMap)
* ConcurrentLinkedQueue and ConcurrentLinkedDeque
* CopyOnWriteArrayList
* CopyOnWriteArraySet
* ConcurrentSkipListSet (Synchronous alternative for TreeSet)
* BlockingQueue Interface
  * ArrayBlockingQueue
  * LinkedBlockingQueue
  * PriorityBlockingQueue
  * DelayQueue
  * SynchronousQueue

### PART:6
#### Some Advanced Topics
* Thread Pools
* Executor Framework: Executors and ExecutorService
* ThreadPoolExecutor

### PART-7
* Callable and Future
* CompletableFuture
* ThreadLocal in Multithreading


### PART-8
Executors Utility methods
* Executors.newFixedThreadPool() ; Min=Max
* Executors.newCachedThreadPool() - Min:0, Maz: any number,ThreadAliveTime:60Second, Best for Short lived task
* Executors.newSingleThreadExecutor() - Min/Max threads 1 only, Process Task Sequentially, No Concurrency
* Executors.workStealingPool() - uses Fork-Join Pool

Fork/Join Pool


CyclicBarrier, Phaser, and Exchanger







Parallel Streams (already discussed during Stream topic, will provide working example for this)

Best Practices and Patterns
Thread Safety Best Practices
Immutable Objects
ThreadLocal Usage
Double-Checked Locking and its Issues
Concurrency Design Patterns

Common Concurrency Issues and Solutions
Deadlocks
Starvation
Livelocks
Race Conditions
Strategies for Avoiding Concurrency Issues

Java 9+ Features
Reactive Programming with Flow API
CompletableFuture Enhancements
Process API Updates

Java 11+ Features
Local-Variable Type Inference (var keyword)
Enhancements in Optional class
New Methods in the String class relevant to concurrency