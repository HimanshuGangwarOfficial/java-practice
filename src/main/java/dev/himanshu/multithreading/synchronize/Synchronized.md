## Object Level Lock Vs Class Level Lock

| Aspect          | **Object Lock**                            | **Class Level Lock**                              |
| --------------- | ------------------------------------------ | ------------------------------------------------- |
| Lock is on      | An **instance** of a class (`this`)        | The **`Class` object** itself (`ClassName.class`) |
| Used by         | **Non-static synchronized** methods/blocks | **Static synchronized** methods/blocks            |
| Number of locks | One per **object instance**                | One per **class**                                 |
| Affects         | Only threads accessing the **same object** | All threads accessing any **static data**         |

```java

public class Printer {
    public synchronized void print() {
        // This acquires the object lock on 'this'
        System.out.println("Printing by " + Thread.currentThread().getName());
    }
}


public class Printer {
    public static synchronized void printStatic() {
        // This acquires the class-level lock on Printer.class
        System.out.println("Static printing by " + Thread.currentThread().getName());
    }
}


// Object lock
synchronized (this) {
        // critical section for instance-level data
}

// Class level lock
synchronized (Printer.class) {
        // critical section for static or class-wide data
}

```