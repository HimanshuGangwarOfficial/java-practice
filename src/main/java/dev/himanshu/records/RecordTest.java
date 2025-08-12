package dev.himanshu.records;

public class RecordTest {
    public static void main(String[] args) {
        Person personClass = new Person("Himanshu", "Gurgaon");
        System.out.println(personClass.getName());
        System.out.println(personClass.getAddress());

        PersonRecord personRecord = new PersonRecord("Himanshu", "Gurgaon");
        System.out.println(personRecord.name());
        System.out.println(personRecord.address());


        Student student = new Student("Himanshu", "Gurgaon");
        System.out.println(student.name());
        System.out.println(student.address());

        Student student1 = new Student("Himanshu");
        System.out.println(student1.name());
        System.out.println(student1.address());
    }
}
