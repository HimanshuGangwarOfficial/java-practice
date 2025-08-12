package dev.himanshu.cloning.deepCloning.FactoryMethod;

import dev.himanshu.cloning.deepCloning.ObjectMapper.ObjectMapperCloning;

public class FactoryMethodCloningTest {

    public static void main(String[] args) {
        Address address = new Address("Bareilly", "Uttar Pradesh");
        Student student = new Student("Himanshu", 27, address);

        Student student1 = Student.getDeepCopy(student);

        student1.getAddress().setCity("Gurgaon");
        student1.getAddress().setState("Haryana");

        System.out.println(student);
        System.out.println(student1);

    }
}
