package com.nit;

public class Program {

    public Program() {
        System.out.println("Program constructor called");
    }
    static {
		System.out.println("Program static block executed");
	}

    public void m1() {
        System.out.println("m1() method executed");
    }
}