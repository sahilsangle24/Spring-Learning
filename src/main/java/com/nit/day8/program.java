
package com.nit.day8;

public class program {

    private int id;
    private String name;

    static {
        System.out.println("Static block executed");
    }

    // Parameterized constructor
    public program(int id, String name) {
        System.out.println("Parameterized constructor executed");

        this.id = id;
        this.name = name;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "program [id=" + id + ", name=" + name + "]";
    }
    
}
