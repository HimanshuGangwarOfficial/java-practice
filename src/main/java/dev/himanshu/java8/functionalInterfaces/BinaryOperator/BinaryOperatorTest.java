package dev.himanshu.java8.functionalInterfaces.BinaryOperator;

import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;

public class BinaryOperatorTest {

    public static void main(String[] args) {

        /*
        *  So it's a special case of BiFunction<T, T, R>, where: The two inputs and the result are all of the same type T.
        * */


        maxBy();
    }
    /*
    *  BinaryOperator.minBy()
    *  Returns a BinaryOperator<T> that returns the smaller of two elements.
    * */
    public static void minBy(){

        BinaryOperator<Integer> minBy = BinaryOperator.minBy(Comparator.naturalOrder());
        System.out.println(minBy.apply(10, 5)); // Output: 5

    }

    /*
    *  BinaryOperator.maxBy()
    *  Returns a BinaryOperator<T> that returns the larger of two elements.
    * */
    public static void maxBy(){
        BinaryOperator<String> maxBy = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
        System.out.println(maxBy.apply("apple", "banana")); // Output: banana


        // Example:1
        List<Integer> nums = List.of(1, 2, 3, 4, 5);

        int max = nums.stream()
                .reduce(0, BinaryOperator.maxBy(Comparator.naturalOrder())); // gets max
        System.out.println(max);
    }
}
