
package com.day03;

public class SecondProgram {

    // Static block
    static {
        System.out.println("class loaded");
    }

    // Constructor
    public SecondProgram() {
        System.out.println("constructor called");
        System.out.println("object created");
    }

    // Non-static method
    public void m2() {
        System.out.println("non static m2 method");
    }
}
