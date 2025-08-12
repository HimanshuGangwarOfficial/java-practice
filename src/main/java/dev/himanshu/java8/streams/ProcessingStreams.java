package dev.himanshu.java8.streams;

import dev.himanshu.java8.functionalInterfaces.util.Employee;
import dev.himanshu.java8.functionalInterfaces.util.EmployeeRepository;
import dev.himanshu.java8.streams.utils.Bar;
import dev.himanshu.java8.streams.utils.Foo;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ProcessingStreams {

    public static void main(String[] args) {


//        mapOperations();

//        lazyStream();

//        processingOrder();

//        orderMatters();

//        reuseStream();

        collect();
    }

    /*
     * mapToInt(), mapToLong() and mapToDouble()
     * mapToObj()
     * */
    private static void mapOperations() {

        Stream.of("a1", "a2", "a3")
                .map(s -> s.substring(1))
                .mapToInt(Integer::parseInt)
                .max()
                .ifPresent(System.out::println);

        IntStream.range(1, 4)
                .mapToObj(i -> "a" + i)
                .forEach(System.out::println);

        Stream.of(1.0,2.0,3.0)
                .mapToInt(Double::intValue)
                .mapToObj(i->"a"+i)
                .forEach(System.out::println);
    }

    /*
     * Intermediate Operations or Streams are Lazy
     * */
    private static void lazyStream() {

        Stream.of("d2", "a2", "b1", "b3", "c")
                .filter(s -> {
                    System.out.println("filter: " + s);
                    return true;
                });

        Stream.of("d2", "a2", "b1", "b3", "c")
                .filter(s -> {
                    System.out.println("filter: " + s);
                    return true;
                })
                .forEach(s -> System.out.println("forEach: " + s));
    }

    /*
     * Processing Order
     * */
    private static void processingOrder() {


        Stream.of("d2", "a2", "b1", "b3", "c")
                .map(s -> {
                    System.out.println("map: " + s);
                    return s.toUpperCase();
                })
                .anyMatch(s -> {
                    System.out.println("anyMatch: " + s);
                    return s.startsWith("A");
                });
        // OUTPUT:
        // map:      d2
        // anyMatch: D2
        // map:      a2
        // anyMatch: A2
    }

    /*
    * Why order matters
    * */
    private static void orderMatters(){

        Stream.of("d2", "a2", "b1", "b3", "c")
                .map(s -> {
                    System.out.println("map: " + s);
                    return s.toUpperCase();
                })
                .filter(s -> {
                    System.out.println("filter: " + s);
                    return s.startsWith("A");
                })
                .forEach(s -> System.out.println("forEach: " + s));


        Stream.of("d2", "a2", "b1", "b3", "c")
                .filter(s -> {
                    System.out.println("filter: " + s);
                    return s.startsWith("a");
                })
                .map(s -> {
                    System.out.println("map: " + s);
                    return s.toUpperCase();
                })
                .forEach(s -> System.out.println("forEach: " + s));


        // Let’s extend the above example by an additional operation, sorted:
        Stream.of("d2", "a2", "b1", "b3", "c")
                .sorted((s1, s2) -> {
                    System.out.printf("sort: %s; %s\n", s1, s2);
                    return s1.compareTo(s2);
                }) // sort() is a stateful operation, its executes horizontally on stream
                .filter(s -> {
                    System.out.println("filter: " + s);
                    return s.startsWith("a");
                })
                .map(s -> {
                    System.out.println("map: " + s);
                    return s.toUpperCase();
                })
                .forEach(s -> System.out.println("forEach: " + s));

        // Once again we can optimize the performance by reordering the chain:
        Stream.of("d2", "a2", "b1", "b3", "c")
                .filter(s -> {
                    System.out.println("filter: " + s);
                    return s.startsWith("a");
                })
                .sorted((s1, s2) -> {
                    System.out.printf("sort: %s; %s\n", s1, s2);
                    return s1.compareTo(s2);
                }) // sort() is a stateful operation, its executes horizontally on stream
                .map(s -> {
                    System.out.println("map: " + s);
                    return s.toUpperCase();
                })
                .forEach(s -> System.out.println("forEach: " + s));
    }


    /*
    * Reusing Streams
    * */

    private static void reuseStream(){

        // Java 8 streams cannot be reused. As soon as you call any terminal operation the stream is closed
        Stream<String> stream =
                Stream.of("d2", "a2", "b1", "b3", "c")
                        .filter(s -> s.startsWith("a"));

        stream.anyMatch(s -> true);    // ok
        stream.noneMatch(s -> true);   // exception

        /*
        * To overcome this limitation we have to create a new stream chain for every terminal operation
        * we want to execute, e.g. we could create a stream supplier to construct a new stream with all
        * intermediate operations already set up:
        * */
        Supplier<Stream<String>> streamSupplier =
                () -> Stream.of("d2", "a2", "b1", "b3", "c")
                        .filter(s -> s.startsWith("a"));

        streamSupplier.get().anyMatch(s -> true);   // ok
        streamSupplier.get().noneMatch(s -> true);  // ok
    }

    /*
    * collect.
    * collect accepts a Collector which consists of four different operations:
    * a supplier, an accumulator, a combiner and a finisher
    * */

    private static void collect(){

        /*
        * toList(), toSet(), toMap()
        * */
        List<Employee> employees = EmployeeRepository.getAllEmployees();

        List<Employee> filteredEmployee = employees
                .stream()
                .filter(e -> e.getName().startsWith("A"))
                .collect(Collectors.toList());

        // As you can see it’s very simple to construct a list from the elements of a stream. Need a set instead of list - just use Collectors.toSet().

        Set<Employee> uniqueFilteredEmployee = employees
                .stream()
                .filter(e -> e.getName().startsWith("A"))
                .collect(Collectors.toSet());

        Map<Integer, String> mapOfEmployees = employees
                .stream()
                .filter(e -> e.getName().startsWith("A"))
                .collect(Collectors.toMap(
                        Employee::getAge,
                        Employee::getName,
                        (e1,e2)->e1+" ; " +e2
                ));
        System.out.println(mapOfEmployees);

        /*
        *  Group by all employees by age
        * */

        Map<Integer, List<Employee>> employeeGroupedByAge = employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getAge));

        employeeGroupedByAge.forEach((age, e) -> System.out.format("age %s: %s\n", age, e));


        /*
        *  Average age of all employees
        * */

        Double avgAge = employees
                .stream()
                .collect(Collectors.averagingInt(Employee::getAge));

        System.out.println(avgAge);

        /*
        * IntSummaryStatistics, LongSummaryStatistics, DoubleSummaryStatistics
        * */

        IntSummaryStatistics summaryByAge = employees
                .stream()
                .collect(Collectors.summarizingInt(Employee::getAge));

        System.out.println(summaryByAge);

        DoubleSummaryStatistics summaryBySalary = employees
                .stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));

        System.out.println(summaryBySalary);


        /*
        * joining()
        * */

        String resultAfterJoining = employees
                .stream()
                .filter(e -> e.getSalary() > 100000)
                .map(Employee::getName)
                .collect(Collectors.joining(" , ", "In India ", " are eligible for this position"));

        System.out.println(resultAfterJoining);


        /*
        * Now that we know some of the most powerful built-in collectors,let’s try to build our own special collector.
        * We want to transform all employees of the stream into a single string consisting of all names in upper
        * letters separated by the | pipe character. In order to achieve this we create a new collector via
        * Collector.of(). We have to pass the four ingredients of a collector: a supplier, an accumulator,
        * a combiner and a finisher.
        * */


        Collector<Employee, StringJoiner, String> stringJoinerCollector = Collector.of(
                () -> new StringJoiner(" | "),
                (j, e) -> j.add(e.getName().toUpperCase()),
                StringJoiner::merge,
                StringJoiner::toString
        );

        String stringAfterJoin = employees
                .stream()
                .collect(stringJoinerCollector);
        System.out.println(stringAfterJoin);


        /*
        * flatMap()
        * */

        List<Foo> foos = new ArrayList<>();

        // create foos
        IntStream
                .range(1, 4)
                .forEach(i -> foos.add(new Foo("Foo" + i)));

        // create bars
        foos.forEach(f ->
                IntStream
                        .range(1, 4)
                        .forEach(i -> f.getBars().add(new Bar("Bar" + i + " <- " + f.getName()))));

        foos.forEach(System.out::println);

        foos.stream().map(Foo::getBars).toList().forEach(System.out::println);
        foos.stream().flatMap(f->f.getBars().stream()).toList().forEach(System.out::println);

        // Finally, the above code example can be simplified into a single pipeline of stream operations:
        IntStream.range(1, 4)
                .mapToObj(i -> new Foo("Foo" + i))
                .peek(f -> IntStream.range(1, 4)
                        .mapToObj(i -> new Bar("Bar" + i + " <- " + f.getName()))
                        .forEach(f.getBars()::add))
                .flatMap(f -> f.getBars().stream())
                .forEach(System.out::println);
    }
}
