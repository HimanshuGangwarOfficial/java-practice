Reference: https://medium.com/@pratik.941/comprehensive-guide-to-enums-in-java-58dab564580a

```java
public enum Season {
    WINTER("Cold"), 
    SPRING("Warm"), 
    SUMMER("Hot"), 
    FALL("Cool");

    private String description;

    Season(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

```

When compiled, the enum Season is actually compiled into a final class that extends java.lang.Enum<Season>.

Internally, it looks similar to:

```java
public final class Season extends Enum<Season> {
    public static final Season WINTER = new Season("Cold", 0);
    public static final Season SPRING = new Season("Warm", 1);
    public static final Season SUMMER = new Season("Hot", 2);
    public static final Season FALL   = new Season("Cool", 3);

    private String description;

    private Season(String description, int ordinal) {
        super(name, ordinal); // 'name' is the enum constant's name ("WINTER", etc.)
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static Season[] values() {
        return new Season[] { WINTER, SPRING, SUMMER, FALL };
    }

    public static Season valueOf(String name) {
        // returns enum constant by name
    }
}

```


```text
| Element                | Java Does                                                                |
| ---------------------- | ------------------------------------------------------------------------ |
| `enum`                 | Compiled to a `final class` extending `java.lang.Enum<Season>`           |
| Enum constants         | Compiled as `public static final` instances of the class                 |
| `values()` method      | Compiler automatically adds a method that returns all enum constants     |
| `valueOf(String name)` | Also auto-generated to convert a string name into its corresponding enum |
| Custom fields          | `description` is just a normal private field inside the class            |
| Constructor            | Private by default, called when each enum constant is initialized        |

```

##  Memory/Initialization Behavior:
1. When the class Season is loaded, all the constants (WINTER, SPRING, etc.) are instantiated as part of static initialization.

2. These are singleton instances — there’s only one instance per enum constant.


## Important Methods of Enum
- `values()`: Returns an array of all enum constants.

- `valueOf(String name)`: Returns the enum constant with the specified name.

- `ordinal()`: Returns the position of the enum constant in its enum declaration. (Index of the constant starting from 0)


## EnumSet and EnumMap

`EnumSet` and `EnumMap` are specialized data structures for enums in Java that provide efficient set and map operations.

1. EnumSet

`EnumSet` is a high-performance `Set` implementation for use with enum types. It is much more efficient than `HashSet` for enums.

Example:

```java
import java.util.EnumSet;

public class EnumSetExample {
    
    // Define an enum
    public enum Day {
        SUNDAY,
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY
    }

    public static void main(String[] args) {
        // Create an EnumSet with all days of the week
        EnumSet<Day> allDays = EnumSet.allOf(Day.class);
        System.out.println("All days of the week: " + allDays);
        
        // Create an EnumSet with a range of days
        EnumSet<Day> workDays = EnumSet.range(Day.MONDAY, Day.FRIDAY);
        System.out.println("Work days: " + workDays);
        
        // Create an EnumSet with a specific set of days
        EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);
        System.out.println("Weekend days: " + weekend);
        
        // Create an empty EnumSet
        EnumSet<Day> noDays = EnumSet.noneOf(Day.class);
        System.out.println("No days: " + noDays);
    }
}
```
Output:
```text
All days of the week: [SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY]
Work days: [MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY]
Weekend days: [SATURDAY, SUNDAY]
No days: []
```

2. EnumMap

`EnumMap` is a specialized `Map` implementation that uses enums as keys. It’s faster and more efficient than `HashMap` for enums.

Example:
```java

import java.util.EnumMap;

public class EnumMapExample {
    
    // Define an enum
    public enum Day {
        SUNDAY,
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY
    }

    public static void main(String[] args) {
        // Create an EnumMap with Day as the key type
        EnumMap<Day, String> dayDescriptions = new EnumMap<>(Day.class);
        
        // Populate the EnumMap
        dayDescriptions.put(Day.MONDAY, "First day of the work week");
        dayDescriptions.put(Day.FRIDAY, "End of the work week");
        dayDescriptions.put(Day.SATURDAY, "Weekend start");
        dayDescriptions.put(Day.SUNDAY, "Weekend end");
        
        // Print out the EnumMap
        System.out.println("Day descriptions:");
        for (Day day : Day.values()) {
            System.out.println(day + ": " + dayDescriptions.get(day));
        }
    }
}
```
Output:
```text
Day descriptions:
SUNDAY: Weekend end
MONDAY: First day of the work week
TUESDAY: null
WEDNESDAY: null
THURSDAY: null
FRIDAY: End of the work week
SATURDAY: Weekend start
```


```text
| Feature            | `EnumMap` / `EnumSet`             | `HashMap` / `HashSet`      |
| ------------------ | --------------------------------- | -------------------------- |
| Internal Structure | Array or Bit Vector               | Hash table                 |
| Lookup Time        | O(1) — direct array access        | O(1) average (hash-based)  |
| Memory Efficiency  | Very low (fixed size, no boxing)  | Higher (buckets, entries)  |
| Null Handling      | `EnumMap` allows null values only | Allows nulls (less strict) |
| Type Safety        | Enum-specific                     | Generic, less type-safe    |

```