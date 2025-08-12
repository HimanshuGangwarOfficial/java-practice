Reference:
 * https://hasithas.medium.com/understanding-how-java-virtual-machine-jvm-works-a1b07c0c399a
 * https://www.freecodecamp.org/news/jvm-tutorial-java-virtual-machine-architecture-explained-for-beginners/
 * https://docs.oracle.com/javase/specs/jvms/se8/html/jvms-2.html (Official Documentation)

## Java Virtual Machine Architecture

JVM consists of 03 main components.

1. ClassLoader.
2. Memory Area /Runtime Memory/Data Area.
3. Execution Engine.

![img.png](jvm_architecture.png)

* When you compile a **.java** source file, it is converted into byte code as a **.class** file.
* When the JVM wants to load a class, the class loader tries to load the class into the JVM using the fully qualified class name. But a single ClassLoader does not load all classes.
* The ClassLoader loads the required class by type of the class and its path. Usually, first-class loaded into main memory is the class that has the main() method. However, if the required classes are not found then it returns a NoClassDefFoundError or ClassNotFoundException.

![img_1.png](classloaders.png)

## 1. ClassLoader
### Loading
JVM has 3 classloaders

1. Bootstrap Classloader (Native (written in C/C++)) - Loads basic core java library classes from java.base module (java.lang, java.util.etc)
2. Extension Classloader (Platform Classloader) - Loads classes from Other JDK modules except from java.base module
3. Application Classloader - Loads classes from classpath

ClassLoader in Java works on three principles (which we will discuss later).

1. Delegation
2. Visibility
3. Uniqueness

### Linking
This is the 2nd phase of the class loader. After a class is loaded into memory, it undergoes the linking process. Linking a class or interface involves combining the different elements and dependencies of the program together.

Linking includes the following steps:

1. Verification.
2. Preparation.
3. Resolution.

#### 1. Verification

This phase checks the structural correctness of the .class file by checking it against a set of constraints or rules. A subprogram named **bytecode verifier** will verify, If verification fails for some reason, we get a VerifyException.

For example, if the code has been built using Java 11, but is being run on a system that has Java 8 installed, the verification phase will fail.


#### 2. Preparation

* If your class has any static variables, this is the stage where these values will be assigned with their default value. (Not the initial value).
* If your code has a static variable like “static int year = 2020”, in this step “year” is set to 0, which is the default value of an int.
* Ex: boolean = false, double = 0.0d, char = ‘\u0000’, int 0.

#### 3. Resolution

* In this phase, symbolic references are replaced with direct references present in the runtime constant pool.
* For example, if you have references to other classes or constant variables present in other classes, they are resolved in this phase and replaced with their actual references.

### Initialization

Real values are assigned to your variables in this stage (values that are declared in your code). In addition, any static blocks in the class will also be executed.

Note: JVM is very flexible. This means that some of the above steps (Ex: Linking, Preparation) can be performed in a sequential or parallel manner, but there is one limitation: “Every class must be initialized before its active use” 



## Runtime Data Area:

![img.png](img.png)


Method area and heap area are created per JVM. So, each JVM only has one method area and heap area. stack, PC registers, and the native method area, on the other hand, are generated per thread.

### Method Area:

* It only store the metadata about the class
* Store the information about the class, fields, methods,constructors, constant pool, annotation.
* **EXCEPTION**: Static fields are stored in the Method Area
    * Because they belong to the class, not to instances
    * Memory is allocated during the preparation phase (unless final compile-time constant)
    * Static final constants (like static final int x = 10) are often inlined by the compiler — and may not even exist as a variable in memory at runtime


### Heap Area:

* All the objects instance and their corresponding instance variables are stored here. This is the run-time data area from which memory for all class instances and arrays is allocated.
* For example assume that you are declaring the following instance:
```java
Employee employee = new Employee();
```
* In this code example, an instance of Employee is created and loaded into the heap area.

**Note:** Since the Method and Heap areas share the same memory for multiple threads, the data stored here is not thread safe.


### Stack Area
* Whenever a new thread is created in the JVM, a separate runtime stack is also created at the same time. All local variables, method calls, and partial results are stored in the stack area.
* If the processing being done in a thread requires a larger stack size than what's available, the JVM throws a StackOverflowError.
* For every method call, one entry is made in the stack memory which is called the Stack Frame. When the method call is complete, the Stack Frame is destroyed.


### Program Counter (PC) Registers
The JVM supports multiple threads at the same time. Each thread has its own PC Register to hold the address of the currently executing JVM instruction. Once the instruction is executed, the PC register is updated with the next instruction.

### Native Method Stacks
The JVM contains stacks that support native methods. These methods are written in a language other than the Java, such as C and C++. For every new thread, a separate native method stack is also allocated.



## Execution Engine
* Once the bytecode has been loaded into the main memory, and details are available in the runtime data area, the next step is to run the program. The Execution Engine handles this by executing the code present in each class.
* However, before executing the program, the bytecode needs to be converted into machine language instructions. The JVM can use an interpreter or a JIT compiler for the execution engine.

![img_1.png](execution_engine.png)

### Interpreter
* The interpreter reads the bytecode line by line and converts it to machine code.
* Due to the line by line execution, the interpreter is comparatively slower.
* Another disadvantage of the interpreter is that when a method is called multiple times, every time a new interpretation is required.
* So, JIT Compiler is used to overcome these mentioned disadvantages.


### JIT Compiler (Just In Time compiler)
The interpreter is the first choice of execution engine to execute the byte code. However, if the execution engine finds out that a method is repeated, it will use the JIT compiler instead. As a result, the JIT compiler compiles and converts the entire bytecode into native machine code. This native machine code is used directly for repeated method calls, which improves the performance of the system.

The JIT Compiler has the following components:

1. **Intermediate Code Generator** - generates intermediate code
2. **Code Optimizer** - optimizes the intermediate code for better performance
3. **Target Code Generator** - converts intermediate code to native machine code
4. **Profiler** - finds the hotspots (code that is executed repeatedly)

To better understand the difference between interpreter and JIT compiler, assume that you have the following code:
```java
int sum = 10;
for(int i = 0 ; i <= 10; i++) {
    sum += i;
}
System.out.println(sum);
```

An interpreter will fetch the value of sum from memory for each iteration in the loop, add the value of i to it, and write it back to memory. This is a costly operation because it is accessing the memory each time it enters the loop.

However, the JIT compiler will recognize that this code has a HotSpot, and will perform optimizations on it. It will store a local copy of sum in the PC register for the thread and will keep adding the value of i to it in the loop. Once the loop is complete, it will write the value of sum back to memory.

**Note**: a JIT compiler takes more time to compile the code than for the interpreter to interpret the code line by line. If you are going to run a program only once, using the interpreter is better.

Let’s look at the two types of JIT compilers available in the JVM.

1. **C1 – Client Complier** : The client compiler, also called C1, is a type of a JIT compiler optimized for faster start-up time. It tries to optimize and compile the code as soon as possible. Historically, we used C1 for short-lived applications and applications where start-up time was an important non-functional requirement. Prior to Java 8, we had to specify the -client flag to use the C1 compiler. However, if we use Java 8 or higher, this flag will have no effect.
2. **C2 – Server Compiler** : The server compiler, also called C2, is a type of a JIT compiler optimized for better overall performance. C2 observes and analyzes the code over a longer period of time compared to C1. This allows C2 to make better optimizations in the compiled code. Historically, we used C2 for long-running server-side applications. Prior to Java 8, we had to specify the -server flag to use the C2 compiler. However, this flag will have no effect in Java 8 or higher. 

We should note that the Graal JIT compiler is also available since Java 10, as an alternative to C2. Unlike C2, Graal can run in both just-in-time and ahead-of-time compilation modes to produce native code.

For More Info refer: https://www.baeldung.com/jvm-tiered-compilation

## Garbage Collector
The Garbage Collector (GC) collects and removes unreferenced objects from the heap area. It is the process of reclaiming the runtime unused memory automatically by destroying them.

Garbage collection makes Java memory efficient because it removes the unreferenced objects from heap memory and makes free space for new objects. It involves two phases:

1. Mark - in this step, the GC identifies the unused objects in memory
2. Sweep - in this step, the GC removes the objects identified during the previous phase


Garbage Collections is done automatically by the JVM at regular intervals and does not need to be handled separately. It can also be triggered by calling System.gc(), but the execution is not guaranteed.

The JVM contains 3 different types of garbage collectors:


1. Serial GC - This is the simplest implementation of GC, and is designed for small applications running on single-threaded environments. It uses a single thread for garbage collection. When it runs, it leads to a "stop the world" event where the entire application is paused. The JVM argument to use Serial Garbage Collector is -XX:+UseSerialGC
2. Parallel GC - It uses multiple threads for garbage collection, but still pauses the application when running. The JVM argument to use Parallel Garbage Collector is -XX:+UseParallelGC.
3. Garbage First (G1) GC - Default from Java 9. G1GC was designed for multi-threaded applications that have a large heap size available (more than 4GB). It partitions the heap into a set of equal size regions, and uses multiple threads to scan them. G1GC identifies the regions with the most garbage and performs garbage collection on that region first. The JVM argument to use G1 Garbage Collector is -XX:+UseG1GC
4. ZGC: Similar to G1, Z Garbage Collector partitions the heap, except that heap regions can have different sizes., ZGC performs all expensive work concurrently, without stopping the execution of application threads for more than 10 ms, which makes it suitable for applications that require low latency. It uses load barriers with colored pointers to perform concurrent operations when the threads are running, and they’re used to keep track of heap usage. Reference coloring (colored pointers) is the core concept of ZGC. It means that ZGC uses some bits (metadata bits) of reference to mark the state of the object. It also handles heaps ranging from 8MB to 16TB in size

Note: There is another type of garbage collector called Concurrent Mark Sweep (CMS) GC. However, it has been deprecated since Java 9 and completely removed in Java 14 in favour of G1GC.


## Java Native Interface (JNI)
* At times, it is necessary to use native (non-Java) code (for example, C/C++). This can be in cases where we need to interact with hardware, or to overcome the memory management and performance constraints in Java. Java supports the execution of native code via the Java Native Interface (JNI).
* JNI acts as a bridge for permitting the supporting packages for other programming languages such as C, C++, and so on. This is especially helpful in cases where you need to write code that is not entirely supported by Java, like some platform specific features that can only be written in C.
* You can use the **native** keyword to indicate that the method implementation will be provided by a **native** library. You will also need to invoke **System.loadLibrary()** to load the shared native library into memory, and make its functions available to Java.

## Native Method Libraries
Native Method Libraries are libraries that are written in other programming languages, such as C, C++, and assembly. These libraries are usually present in the form of .dll or .so files. These native libraries can be loaded through JNI.



# Common JVM Errors

* **ClassNotFoundExcecption** - This occurs when the Class Loader is trying to load classes using Class.forName(), ClassLoader.loadClass() or ClassLoader.findSystemClass() but no definition for the class with the specified name is found.
* **NoClassDefFoundError** - This occurs when a compiler has successfully compiled the class, but the Class Loader is not able to locate the class file at the runtime.
* **OutOfMemoryError** - This occurs when the JVM cannot allocate an object because it is out of memory, and no more memory could be made available by the garbage collector.
* **StackOverflowError** - This occurs if the JVM runs out of space while creating new stack frames while processing a thread.