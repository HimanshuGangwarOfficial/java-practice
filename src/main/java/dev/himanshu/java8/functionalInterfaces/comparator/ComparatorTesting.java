package dev.himanshu.java8.functionalInterfaces.comparator;

import dev.himanshu.java8.utils.Employee;
import dev.himanshu.java8.utils.EmployeeRepository;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class ComparatorTesting {

    public static void main(String[] args) {
        List<Employee> employees = EmployeeRepository.getAllEmployees();


//        comparingVariant1(employees);
//        comparingVariant2(employees);
//        reversed(employees);

        thenComparing(employees);

    }

    /*
     * Comparator.comparing() 
     * Key Selector Variant
     * */
    public static void comparingVariant1(List<Employee> employees){
        Comparator<Employee> sortByNameComparator = Comparator.comparing(Employee::getName);
        employees.sort(sortByNameComparator);
        employees.forEach(System.out::println);
    }


    /*
     * Comparator.comparing() 
     * Key Selector and Comparator Variant
     * */
    public static void comparingVariant2(List<Employee> employees){
//        Comparator<Employee> sortByNameReverseComparator = Comparator.comparing(Employee::getName, (name1, name2)->name2.compareTo(name1));
        Comparator<Employee> sortByNameReverseComparator = Comparator.comparing(Employee::getName, Comparator.reverseOrder());

        employees.sort(sortByNameReverseComparator);
        employees.forEach(System.out::println);

//        Stream<Employee> sorted = employees.stream().sorted(sortByNameReverseComparator); // Sort using stream
    }
    
    /*
    *  Comparator.reversed()
    * */
    
    public static void reversed(List<Employee> employees){
        Comparator<Employee> reversed = Comparator.comparing(Employee::getName).reversed();
        employees.sort(reversed);

        employees.forEach(System.out::println);
    }


    /*
    *  Comparator.comparingInt()
    *  Comparator.comparingLong()
    *  Comparator.comparingDouble()
    *
    *  Use these methods when you are working with primitive datatypes. It avoids Boxing to Integer so it's faster that comparing()
    * */


    /*
    *  Considering nulls during sorting
    *  Comparator.nullsFirst()  --> places all null first then non-null
    *  Comparator.nullsLst()    --> places all null after the non-null
    * */

    /*
    *  Comparator.thenComparing(Function)
    *  Comparator.thenComparing(Function, Comparator)
    *  Comparator.thenComparingInt()
    *  Comparator.thenComparingLong()
    * */

    public static void thenComparing(List<Employee> employees){

        Comparator<Employee> sortByNameThenAge = Comparator.comparing(Employee::getName).thenComparingInt(Employee::getAge);
        employees.sort(sortByNameThenAge);
        employees.forEach(System.out::println);
    }
}
