package dev.himanshu.java8.streams;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Questions {

    public static void main(String[] args) {
        question1();
    }


    /*
    *  Sort the array by frequency of string and if same frequency sort lexicographical
    * */
    private static void question1(){

        String[] input = { "d","abc", "c", "c", "a", "a", "b", "abc", "cba", "abc", "e"};

        List<String> list = Arrays.stream(input).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().sorted(Comparator.comparingLong(Map.Entry<String, Long>::getValue).reversed().thenComparing(Map.Entry<String, Long>::getKey))
                .map(Map.Entry::getKey).toList();
        System.out.println(list);

        Map<String, Long> sortLexi1 = Arrays.stream(input).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().sorted(Comparator.comparingLong(Map.Entry<String, Long>::getValue).reversed()
                        .thenComparing(Map.Entry.comparingByKey())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a,b)->a, LinkedHashMap::new));
        System.out.println(sortLexi1);

        Map<String, Long> sortLexi2 = Arrays.stream(input).collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));
        System.out.println(sortLexi2);


        /*
        *  First Not repleating element in a string
        * */

        String s = "himanshu";
        LinkedHashMap<String, Long> collect = Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        Map.Entry<String, Long> first = collect.entrySet().stream().filter(e -> e.getValue() == 1).toList().getFirst();
        System.out.println(first.getKey());
    }
}
