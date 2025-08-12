package dev.himanshu.java8.functionalInterfaces.Function;

import dev.himanshu.java8.utils.Employee;
import dev.himanshu.java8.utils.EmployeeRepository;
import org.w3c.dom.ls.LSOutput;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionTest {

    public static void main(String[] args) {

        identity();
    }

    /*
    *  apply()
    * */
    private static void apply(){


    }

    /*
    *  Function.identity()
    *  Uses: You are working with APIs that require a Function, but you don’t want to modify the data, It's more readable and expressive than writing x -> x
    * */
    private static void identity(){

        /*
        Example:1
        convert a list into a Map, where the key is an attribute and the value is the object itself.
        */
        List<String> words = List.of("apple", "banana", "cherry");

        Map<String, String> map = words.stream()
                .collect(Collectors.toMap(
                        Function.identity(),           // key mapper
                        Function.identity()     // value mapper (just return the word itself)
                ));
        map.forEach((k,v)-> System.out.println(k+" : "+v));

        /*
        Example:2
        convert a list of Employee into a Map, where the key is name and the value is the object itself.
        */

        List<Employee> employees = EmployeeRepository.getAllEmployees();
        Map<String, Employee> employeeMap = employees.stream().collect(Collectors.toMap(Employee::getName, Function.identity()));
        employeeMap.forEach((k, v)-> System.out.println(k+" : "+v));
    }


    /*
    *  compose()
    *  f.compose(g) ==> f(g(x)) — g first, then f
    * */
    private static void compose(){
        Function<Integer, Integer> multiplyBy2 = x -> x * 2;
        Function<String, Integer> parse = s -> Integer.parseInt(s);

        // Now, we want to parse a string and then multiply the result by 2:

        Function<String, Integer> parseAndDouble = multiplyBy2.compose(parse);

        System.out.println(parseAndDouble.apply("5")); // Output: 10
        // parseAndDouble("5") → multiplyBy2(parse("5")) → multiplyBy2(5) → 10
    }

    /*
    * andThen()
    * f.andThen(g) ==> g(f(x)) — f first, then g
    * */
    private static void andThen(){

        Function<Integer, Integer> add1 = x -> x + 1;
        Function<Integer, Integer> square = x -> x * x;

        Function<Integer, Integer> result1 = add1.compose(square); // add1(square(x))
        Function<Integer, Integer> result2 = add1.andThen(square); // square(add1(x))

        System.out.println(result1.apply(3)); // 10 → (3 * 3) + 1
        System.out.println(result2.apply(3)); // 16 → (3 + 1) ^ 2


    }


}
