package dev.himanshu.java8.Optional;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class OptionalTest {

    public static void main(String[] args) {


//        orElseVSorElseGet();

//        waysToCreateOptional();

        useOfMapFlatmapFilter();
    }

    /*
    * The stream() method in the Optional class (introduced in Java 9) is a bridge between Optional and Stream APIs.
    * It allows you to treat an Optional<T> as a stream of zero or one element.
    * If the Optional has a value, stream() returns a Stream containing that single value.
    * If the Optional is empty, it returns an empty Stream.
    * */
    public static void stream(){

        //Example 1: Non-empty Optional
        Optional<String> name = Optional.of("Himanshu");
        Stream<String> stream = name.stream();
        stream.forEach(System.out::println);  // Output: Himanshu

        //Example 2: Empty Optional
        Optional<String> empty = Optional.empty();
        Stream<String> stream1 = empty.stream();
        stream1.forEach(System.out::println);  // Output: (nothing printed)



        /*
        * Real Use Case: Flattening a List<Optional<T>>
        * */
        List<Optional<String>> optionalList = List.of(Optional.of("Himanshu"), Optional.of("GANGWAR"), Optional.empty());
        // First Approach
        Stream<String> h = optionalList.stream().filter(Optional::isPresent).map(Optional::get).filter(s -> s.startsWith("H"));
        // Second Approach
        Stream<String> h1 = optionalList.stream().flatMap(Optional::stream).filter(s -> s.startsWith("H"));
    }


    /*
    *  Use of map(), flatMap() and filter() methods is Optional class
    * */
    public static void useOfMapFlatmapFilter(){

        /*
        * filter()
        * */
        Optional<String> name = Optional.of("Alice");

        Optional<String> result = name.filter(n -> n.length() > 3);
        System.out.println(result);// result = Optional["Alice"]

        Optional<String> result2 = name.filter(n -> n.startsWith("B"));
        System.out.println(result2);// result2 = Optional.empty()


        /*
        * map()
        * */

        Optional<String> name1 = Optional.of("Alice");

        Optional<Integer> nameLength = name1.map(String::length);
        System.out.println(nameLength);// nameLength = Optional[5]

        Optional<String> empty = Optional.<String>empty();
        Optional<Integer> length = empty.map(String::length);
        System.out.println(length);// length = Optional.empty()

        /*
        * flatMap()
        * */
        Optional<String> name2 = Optional.of("Alice");

        // Suppose getMiddleName returns Optional<String>
        Optional<Optional<String>> nested = name2.map(n -> getMiddleName(n));  // nested Optional

        Optional<String> flat = name.flatMap(n -> getMiddleName(n));          // flat Optional



    }

    private static Optional<String> getMiddleName(String name) {
        if (name.equals("Alice")) return Optional.of("Marie");
        return Optional.empty();
    }


    /*
    * Ways to create Optional object
    * */
    private static void waysToCreateOptional() {
        Optional<String> op1 = Optional.of("Actual"); // When you are sure that value is not null
        Optional<String> op2 = Optional.ofNullable("Actual"); // When value can be null
        Optional<String> op3 = Optional.empty(); // To create empty optional object

        /*
        * Q1. What is the use of empty optional?
        * */

        /*
        * 1. Avoid null and NullPointerExceptions
        * Instead of returning null (which can lead to NullPointerException), return Optional.empty() to make it clear that the result may be absent.
        *
        * public Optional<User> findUserById(int id) {
        * if (id == 0) return Optional.empty();  // Safe alternative to returning null
        * return Optional.of(user);
        * }
        *
        * 2. Improve Code Readability & Intent
        * It communicates intent explicitly — "This method might not return a value."
        */
         Optional<String> name1 = Optional.empty();  // Reader understands: no name present
        /*
        * 3. Chain Safe Operations
        * With Optional.empty(), you can safely chain methods without null checks.
        * Below is the example:
         * */
        Optional<String> name = Optional.empty();

        String displayName = name
                .map(String::toUpperCase)
                .orElse("Unknown");

        System.out.println(displayName);  // Outputs: Unknown



    }


    /*
    * Difference between orElse() and orElseGet()
    * */
    private static void orElseVSorElseGet() {
        Optional<String> optional = Optional.of("Actual");

        // Using orElse()
        String result1 = optional.orElse(getDefault());  // getDefault() called even though optional has a value
        System.out.println(result1);

        // Using orElseGet()
        String result2 = optional.orElseGet(() -> getDefault());  // getDefault() NOT called
        System.out.println(result2);
    }

    public static String getDefault() {
        System.out.println("getDefault() called");
        return "Default";
    }
}
