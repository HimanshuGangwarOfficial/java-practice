package dev.himanshu.collections.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentSkipListMap;

public class MapTest {

    public static void main(String[] args) {
        Map<Person, String> map = new HashMap<>();
        Person p1 = new Person("Himanshu", 25);
        Person p2 = new Person("Himanshu", 25);

        map.put(p1,"Engineer1");
//        map.put(p2,"Engineer2");

        System.out.println(map.get(p2));
        System.out.println(p1.hashCode()+" "+p2.hashCode());
    }
}

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
