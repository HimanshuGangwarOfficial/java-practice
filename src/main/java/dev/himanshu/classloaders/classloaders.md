```text
| ClassLoader Type        | Class Name                                          | Purpose                                                                       |
| ------------------------+-----------------------------------------------------+------------------------------------------------------------------------------ |
| Bootstrap ClassLoader   | (Native to JVM, not a Java class)                   | Loads core Java classes (`java.lang.*`, `java.util.*`, etc.) from the **JDK** |
| Extension ClassLoader   | jdk.internal.loader.ClassLoaders$PlatformClassLoader| Loads classes from the **`ext`** directory (`<JAVA_HOME>/lib/ext`)            |
| Application ClassLoader | jdk.internal.loader.ClassLoaders$AppClassLoader     | Loads classes from the **classpath** (your project or jar files)              |
| ------------------------+-----------------------------------------------------+------------------------------------------------------------------------------ |

```

## In Java 9 and later, the class loading system changed significantly.
### Prior to Java 9:

Most core Java classes (including DriverManager) were loaded by the Bootstrap ClassLoader (returned as null).

### Since Java 9+ (with the Java Platform Module System or JPMS):

The JVM introduced a new class loader hierarchy.

Core classes are split across modules, and many (like DriverManager) are now loaded by the Platform ClassLoader, not the Bootstrap loader.

```text
Bootstrap ClassLoader                              → Loads: java.base module (e.g., java.lang.String)
        ↑
Platform ClassLoader (Extension ClassLoader)       → Loads: other JDK modules (e.g., java.sql)
        ↑
Application ClassLoader (System Classloader)       → Loads: classes from classpath (your code)
```


## How Does Class Loaders Work?

1. Class loaders are part of the Java Runtime Environment. When the JVM requests a class, the class loader tries to locate the class and load the class definition into the runtime using the fully qualified class name. 
2. **java.lang.ClassLoader.loadClass(String name, boolean resolve)** method is responsible for loading the class definition into runtime using its binary name. This method is an overloaded method; it has a variant **java.lang.ClassLoader.loadClass(String name)** with different parameters. It performs an ordered search:
   - It calls the findLoadedClass(String name) to check if the class has already been loaded. The method returns the class with the given binary name if the loader has already loaded the class. Otherwise, it returns null.
   - It calls the loadClass(String) method on the parent class loader. Further, it uses the virtual machine’s built-in class loader if the parent is null.
   - It calls the findClass(String) method to find the class.
3. As a result of the ordered search, if it doesn’t find the class and additionally we have set the resolve flag to true, it calls the resolveClass(Class) method on the resulting binary Class object.
4. As a result of the ordered search, if the class is not found, it throws **java.lang.ClassNotFoundException**.

**Now, let’s examine three important features of class loaders.**

### 1. Delegation Model

1. The delegation model means that the ClassLoader class delegates the search for a class or resource to its parent class loader before it tries to find the class or resource itself. 
2. The delegation model is **hierarchical** by default. 
3. Let’s say we have a request to load an application class into the JVM. The system class loader first delegates the loading of that class to its parent platform class loader, which in turn delegates it to the bootstrap class loader.
4. Only if the **bootstrap** and then the **platform** class loader are unsuccessful in loading the class, does the **system** class loader try to load the class itself.

### 2. Unique Classes

1. As a consequence of the delegation model, it’s easy to ensure unique classes, as we always try to delegate upwards.
2. If the parent class loader isn’t able to find the class, only then will the current instance attempt to do so itself.

### 3. Visibility
1. In addition, A class loader has visibility to the classes that it and its parent class loaders have loaded.
2. This means a class loader can see and use classes loaded by itself and by any of its ancestor class loaders, but not classes loaded by its child class loaders.
3. For instance, classes loaded by the system class loader have visibility into classes loaded by the platform and bootstrap class loaders, but not vice-versa.


## Context Class Loaders

1. In general, context class loaders provide an alternative method to the class-loading delegation scheme introduced in J2SE.
2. As we learned before, classloaders in a JVM follow a hierarchical model, such that every class loader has a single parent except for the bootstrap class loader.
3. However, sometimes when JVM core classes need to dynamically load classes or resources provided by application developers, we might encounter a problem.
4. For example, in JNDI, the core functionality is implemented by the bootstrap classes in rt.jar. But these JNDI classes may load JNDI providers implemented by independent vendors (deployed in the application classpath). This scenario calls for the bootstrap class loader (parent class loader) to load a class visible to the application loader (child class loader).
5. J2SE delegation doesn’t work here, and to get around this problem, we need to find alternative ways of class loading. This can be achieved using thread context loaders.
6. The java.lang.Thread class has a method, getContextClassLoader(), that returns the ContextClassLoader for the particular thread. The ContextClassLoader is provided by the creator of the thread when loading resources and classes. As of Java SE 9, threads in the fork/join common pool always return the system class loader as their thread context class loader.




## ClassNotFoundException vs NoClassDefFoundError

Both **ClassNotFoundException** and **NoClassDefFoundError** occur when the JVM can not find a requested class on the classpath. Although they look familiar, there are some core differences between these two.

### 1. ClassNotFoundException (Checked)
1. **ClassNotFoundException** is a checked exception which occurs when an application tries to load a class through its fully-qualified name and can not find its definition on the classpath.

2. This occurs mainly when trying to load classes using Class.forName(), ClassLoader.loadClass() or ClassLoader.findSystemClass(). Therefore, we need to be extra careful of java.lang.ClassNotFoundException while working with reflection.

3. For example, let’s try to load the JDBC driver class without adding necessary dependencies which will get us ClassNotFoundException:

```java
@Test(expected = ClassNotFoundException.class)
public void givenNoDrivers_whenLoadDriverClass_thenClassNotFoundException() 
  throws ClassNotFoundException {
      Class.forName("oracle.jdbc.driver.OracleDriver");
}
```

### 2. NoClassDefFoundError (Unchecked)

**NoClassDefFoundError** is a runtime error that occurs when the JVM or a class loader cannot find the definition of a class that was present at compile time.

Ex:
```java
public class Main {
    public static void main(String[] args) {
        Helper.sayHello();
    }
}

```

```java
public class Helper {
    public static void sayHello() {
        System.out.println("Hello!");
    }
}
```

If you compile both classes, then delete Helper.class, and run Main.class, you’ll get:
```java
Exception in thread "main" java.lang.NoClassDefFoundError: Helper

```