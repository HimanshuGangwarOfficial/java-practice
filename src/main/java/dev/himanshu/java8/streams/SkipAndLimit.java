package dev.himanshu.java8.streams;

import java.util.List;

public class SkipAndLimit {

    public static void main(String[] args) {


        List<Integer> list = List.of(10, 20, 30, 40, 50, 60);

        list.stream()
                .skip(2)      // skip first 2 elements → 30, 40, 50, 60
                .limit(3)     // take next 3 elements → 30, 40, 50
                .forEach(System.out::println);

        System.out.println("*********************************");

        list.stream()
                .limit(3)     // take first 3 elements → 10, 20, 30
                .skip(2)      // then skip first 2 elements → 30
                .forEach(System.out::println);
    }
}
