package dev.himanshu.cloning.deepCloning.FactoryMethod;

public class Student {

    private String name;
    private int age;
    private Address address;

    public Student() {
    }

    public Student(String name, int age, Address address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public Student(Student student){
        this.name = student.getName();
        this.age = student.getAge();
        Address address1 = new Address();
        address1.setCity(student.getAddress().getCity());;
        address1.setState(student.getAddress().getCity());
        this.address = address1;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address=" + address +
                '}';
    }

    public static Student getDeepCopy(Student student){
        return new Student(student);
    }

}
