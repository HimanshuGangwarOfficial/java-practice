package dev.himanshu.serialization;

import java.io.*;

public class DeserializationTest {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student student = new Student("Shanti", "Sharma", 25, "IT");
        System.out.println("Object before serialization  => " + student.toString());

        // Serialization
        serialize(student);



        // Deserialization
        Student deserializedStudentObj = deserialize();
        System.out.println("Object after deserialization => " + deserializedStudentObj.toString());

    }

    // Serialization code
    static void serialize(Student student) throws IOException {
        try (FileOutputStream fos = new FileOutputStream("data.obj");
             ObjectOutputStream oos = new ObjectOutputStream(fos))
        {
            oos.writeObject(student);
        }
    }

    // Deserialization code
    static Student deserialize() throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream("data.obj");
             ObjectInputStream ois = new ObjectInputStream(fis))
        {
            return (Student) ois.readObject();
        }
    }
}
