package dev.himanshu.java8.utils;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private static final List<Employee> employeeList = new ArrayList<>();
    static {
        employeeList.add(new Employee("Himanshu", 29, 130000, "IT"));
        employeeList.add(new Employee("Nishant", 27, 90000,"IT"));
        employeeList.add(new Employee("Aryan", 32, 150000,"IT"));
        employeeList.add(new Employee("Advik", 22, 30000,"HR"));
        employeeList.add(new Employee("Mohan", 33, 160000,"IT"));
        employeeList.add(new Employee("Kapil", 27, 20000, "MGMT"));
        employeeList.add(new Employee("Arun", 30, 50000,"MGMT"));
        employeeList.add(new Employee("Anuj", 7, 90000,"IT"));
        employeeList.add(new Employee("Amrita", 32, 100000,"HR"));
        employeeList.add(new Employee("Abhishek", 29, 120000,"HR"));
        employeeList.add(new Employee("Alice", 28, 60000,"MGMT"));
        employeeList.add(new Employee("Bob", 35, 55000,"HR"));
        employeeList.add(new Employee("Charlie", 42, 70000,"IT"));
        employeeList.add(new Employee("Diana", 25, 52000,"MGMT"));
        employeeList.add(new Employee("Eve", 31, 65000,"IT"));
    }

    public static List<Employee> getAllEmployees(){
            return employeeList;
    }
}
