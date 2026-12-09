package com.set;


import java.util.*;

class Employee {

    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class TreesetDemo2 {
    public static void main(String[] args) {

        TreeSet<Employee> ts = new TreeSet<>(
            (e1, e2) -> Integer.compare( e1.salary,e2.salary)
        );

        ts.add(new Employee(1, "Amit", 30000));
        ts.add(new Employee(2, "Rahul", 20000));
        ts.add(new Employee(3, "Sahil", 40000));

        for (Employee e : ts) {
            System.out.println(e);
        }
    }
}

