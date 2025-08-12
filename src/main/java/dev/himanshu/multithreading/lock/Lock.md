Lock is a more flexible and sophisticated thread synchronization mechanism than the standard synchronized block.

## Differences Between Lock and Synchronized Block
There are a few differences between the use of synchronized block and using Lock APIs:

* **A synchronized block is fully contained within a method.** We can have Lock APIs lock() and unlock() operation in separate methods.
* **A synchronized block doesn’t support the fairness**. We can achieve fairness within the Lock APIs by specifying the fairness property. It makes sure that the longest waiting thread is given access to the lock.
* **A thread gets blocked if it can’t get access to the synchronized block**. The Lock API provides **tryLock()** method. The thread acquires lock only if it’s available and not held by any other thread. This reduces blocking time of thread waiting for the lock.
* **A thread that is in “waiting” state to acquire the access to synchronized block can’t be interrupted**. The Lock API provides a method **lockInterruptibly()** that can be used to interrupt the thread when it’s waiting for the lock.

## Lock API

* **void lock()** – Acquire the lock if it’s available. If the lock isn’t available, a thread gets blocked until the lock is released.
* **void lockInterruptibly()** – This is similar to the lock(), but it allows the blocked thread to be interrupted and resume the execution through a thrown java.lang.InterruptedException.
* **boolean tryLock()** – This is a nonblocking version of lock() method. It attempts to acquire the lock immediately, return true if locking succeeds.
* **boolean tryLock(long timeout, TimeUnit timeUnit)** – This is similar to tryLock(), except it waits up the given timeout before giving up trying to acquire the Lock.
* **void unlock()** unlocks the Lock instance.
  
A recommended to use the lock should contain a try/catch and finally block:
```java
Lock lock = ...; 
lock.lock();
try {
    // access to the shared resource
} finally {
    lock.unlock();
}
```

In addition to the Lock interface, we have a **ReadWriteLock** interface that maintains a pair of locks, one for read-only operations and one for the write operation. The read lock may be simultaneously held by multiple threads as long as there is no write.

* Lock **readLock()** returns the lock that’s used for reading.
* Lock **writeLock()** returns the lock that’s used for writing.

## Types of Lock

1. ReentrantLock 
2. ReentrantReadWriteLock
3. StampedLock : Stamped locks provide an optimistic locking mechanism that supports both reading and writing operations with the added ability to detect whether the protected data has been modified since being read.
4. Semaphore : Semaphores are a more advanced form of locks that can be used to control access to a shared resource. They allow multiple threads to acquire the lock simultaneously, but limit the number of threads that can acquire the lock at any given time. This is useful in scenarios where there are limited resources available, such as a pool of connections or a cache.(i.e. Multiple threads can acquire the lock at a time)
5. CountDownLatch: A CountDownLatch is a synchronization aid that allows one or more threads to wait for a set of operations to complete. It is initialized with a count, and the count is decremented each time a thread completes an operation. When the count reaches zero, all threads waiting on the latch are released.



| Feature / Lock Type                 | `synchronized`        | `ReentrantLock`              | `ReentrantReadWriteLock`     | `StampedLock`                | `Semaphore`                          |
| ----------------------------------- | --------------------- | ---------------------------- | ---------------------------- | ---------------------------- | ------------------------------------ |
| **Package**                         | Language keyword      | `java.util.concurrent.locks` | `java.util.concurrent.locks` | `java.util.concurrent.locks` | `java.util.concurrent`               |
| **Reentrant**                       | ✅ Yes                 | ✅ Yes                        | ✅ Yes                        | ❌ No                         | ❌ No                                 |
| **Read/Write Separation**           | ❌ No                  | ❌ No                         | ✅ Yes                        | ✅ Yes                        | ❌ No                                 |
| **Fairness Support**                | ❌ No                  | ✅ Optional                   | ✅ Optional                   | ❌ No                         | ✅ Optional                           |
| **Lock Interruptibly**              | ❌ No                  | ✅ Yes                        | ✅ Yes (both locks)           | ❌ No                         | ✅ Yes                                |
| **Try Lock with Timeout**           | ❌ No                  | ✅ Yes                        | ✅ Yes                        | ✅ (partially via `try*`)     | ✅ Yes                                |
| **Optimistic Read Support**         | ❌ No                  | ❌ No                         | ❌ No                         | ✅ Yes                        | ❌ No                                 |
| **Condition Support (wait/notify)** | ✅ (intrinsic monitor) | ✅ via `Condition`            | ✅ via `Condition`            | ❌ No                         | ❌ No                                 |
| **Deadlock Possibility**            | ✅ Yes                 | ✅ Yes                        | ✅ Yes                        | ✅ Yes (worse)                | ✅ Yes                                |
| **Lock Downgrade (Write → Read)**   | ❌ No                  | ❌ No                         | ✅ Yes                        | ✅ Yes                        | ❌ No                                 |
| **Multiple Permits**                | ❌ No                  | ❌ No                         | ❌ No                         | ❌ No                         | ✅ Yes                                |
| **Use Case**                        | Basic sync            | Fine-grained control         | Read-heavy systems           | High-perf read-heavy         | Limiting access (e.g. rate limiting) |



## When to Use What
| Scenario                        | Best Lock Type                                     |
| ------------------------------- | -------------------------------------------------- |
| Simple mutual exclusion         | `synchronized` or `ReentrantLock`                  |
| Fair access between threads     | `ReentrantLock` (with fairness)                    |
| High read-low write concurrency | `ReentrantReadWriteLock`                           |
| Extremely high read throughput  | `StampedLock` (with optimistic reads)              |
| Resource pool / rate limiting   | `Semaphore`                                        |
| Need `wait()` / `notify()`      | `synchronized` or `ReentrantLock` with `Condition` |



## Tips
* Always unlock in a finally block to avoid deadlocks.
* Avoid StampedLock unless you're sure it improves performance — it's tricky and error-prone.
* Use ReentrantReadWriteLock over synchronized if many threads read concurrently.
* Semaphore is not a lock in the strict sense — it controls access count.