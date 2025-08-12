Reference: https://www.baeldung.com/java-sealed-classes-interfaces

## 1. Overview
The release of Java SE 17 introduced sealed classes (JEP 409). This feature enables more fine-grained inheritance control in Java.

Sealing allows classes and interfaces to define their permitted subtypes. In other words, a class or interface can define which classes can implement or extend it. It’s a useful feature for domain modeling, and increasing the security of libraries.

## 2. Motivation
A class hierarchy enables us to reuse code via inheritance. However, the class hierarchy can also serve other purposes. Code reuse is great, but isn’t always our primary goal.

### 2.1. Modeling Possibilities
An alternate purpose of a class hierarchy can be to model various possibilities that exist in a domain.

* As an example, imagine a business domain that only works with cars and trucks, not motorcycles. When creating the Vehicle abstract class in Java, we should be able to allow only Car and Truck classes to extend it. As such, we want to ensure that there will be no misuse of the Vehicle abstract class within our domain.
* In this example, we’re more interested in the clarity of code handling known subclasses, than defending against all unknown subclasses.
* Before version 15 (in which sealed classes were introduced as a preview), Java assumed that code reuse is always the goal. Every class was extendable by any number of subclasses.

### 2.2

### 2.3. Superclass Accessible, Not Extensible
A superclass that’s developed with a set of its subclasses should be able to document its intended usage, not constrain its subclasses. Also, having restricted subclasses shouldn’t limit the accessibility of its superclass.

**Thus, the main motivation behind sealed classes is to have the possibility for a superclass to be widely accessible, but not widely extensible.**


## 3. Creation
The sealed feature introduces a couple of new modifiers and clauses in Java: sealed, non-sealed, and permits.

### 3.1. Sealed Interfaces
To seal an interface, we can apply the sealed modifier to its declaration. The permits clause then specifies the classes that are permitted to implement the sealed interface:

```java
public sealed interface Service permits Car, Truck {

    int getMaxServiceIntervalInMonths();

    default int getMaxDistanceBetweenServicesInKilometers() {
        return 100000;
    }

}
```

### 3.2. Sealed Classes
Similar to interfaces, we can seal classes by applying the same sealed modifier. The permits clause should be defined after any extends or implements clauses:

```java
public abstract sealed class Vehicle permits Car, Truck {

    protected final String registrationNumber;

    public Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

}
```

A permitted subclass must define a modifier. It may be declared final to prevent any further extensions:

```java
public final class Truck extends Vehicle implements Service {

    private final int loadCapacity;

    public Truck(int loadCapacity, String registrationNumber) {
        super(registrationNumber);
        this.loadCapacity = loadCapacity;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public int getMaxServiceIntervalInMonths() {
        return 18;
    }

}
```
A permitted subclass may also be declared sealed. However, if we declare it non-sealed, then it’s open for extension:
```java
public non-sealed class Car extends Vehicle implements Service {

    private final int numberOfSeats;

    public Car(int numberOfSeats, String registrationNumber) {
        super(registrationNumber);
        this.numberOfSeats = numberOfSeats;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    @Override
    public int getMaxServiceIntervalInMonths() {
        return 12;
    }

}
```

### 3.4. Constraints
A sealed class imposes three important constraints on its permitted subclasses:

* All permitted subclasses must belong to the same module as the sealed class.
* Every permitted subclass must explicitly extend the sealed class.
* Every permitted subclass must define a modifier: final, sealed, or non-sealed.


## 4. Usage
### 4.1. The Traditional Way
When sealing a class, we enable the client code to reason clearly about all permitted subclasses.

The traditional way to reason about a subclass is using a set of if-else statements and instanceof checks:

```text
if (vehicle instanceof Car) {
    return ((Car) vehicle).getNumberOfSeats();
} else if (vehicle instanceof Truck) {
    return ((Truck) vehicle).getLoadCapacity();
} else {
    throw new RuntimeException("Unknown instance of Vehicle");
}
```

### 4.2. Pattern Matching
By applying pattern matching, we can avoid the additional class cast, but we still need a set of if-else statements:

```text
if (vehicle instanceof Car car) {
    return car.getNumberOfSeats();
} else if (vehicle instanceof Truck truck) {
    return truck.getLoadCapacity();
} else {
    throw new RuntimeException("Unknown instance of Vehicle");
}
```

Using if-else makes it difficult for the compiler to determine if we’ve covered all permitted subclasses. For this reason, we’re throwing a RuntimeException.


### 4.3. Switch Case in Java 21

This switch expression is with pattern matching capability. There is no need of default case because switch expression knows that Vehicle can be of type either Car or Truck because Vehicle is sealed. 
```text
switch(vehicle){
            case Car car -> System.out.println("Processing Car...");
            case Truck truck -> System.out.println("Processing Truck...");
}
```


## 5. Compatibility
Now let’s take a look at the compatibility of sealed classes with other Java language features, like records and the reflection API.

### 5.1 Records
Sealed classes work very well with records. Since records are implicitly final, the sealed hierarchy is even more concise. Let’s try to rewrite our class example using records:

```java
public sealed interface Vehicle permits Car, Truck {

    String getRegistrationNumber();

}

public record Car(int numberOfSeats, String registrationNumber) implements Vehicle {

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

}

public record Truck(int loadCapacity, String registrationNumber) implements Vehicle {

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

}
```

### 5.2 Reflection
Sealed classes are also supported by the reflection API, where two public methods have been added to the java.lang.Class:

* The isSealed method returns true if the given class or interface is sealed.
* Method getPermittedSubclasses returns an array of objects representing all the permitted subclasses.
We can make use of these methods to create assertions that are based on our example:
```text
Assertions.assertThat(truck.getClass().isSealed()).isEqualTo(false);
Assertions.assertThat(truck.getClass().getSuperclass().isSealed()).isEqualTo(true);
Assertions.assertThat(truck.getClass().getSuperclass().getPermittedSubclasses()).contains(Class.forName(truck.getClass().getCanonicalName()));
```