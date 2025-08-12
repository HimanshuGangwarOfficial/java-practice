package dev.himanshu.cloning.deepCloning.ObjectMapper;

public class ObjectMapperCloningTest {

    public static void main(String[] args) {
        Address address = new Address("Bareilly", "Uttar Pradesh");
        Student student = new Student("Himanshu", 27, address);

        Student student1 = ObjectMapperCloning.deepClone(student, Student.class);

        student1.getAddress().setCity("Gurgaon");
        student1.getAddress().setState("Haryana");

        System.out.println(student);
        System.out.println(student1);

    }
}
