package com.day02;

public class FirstProgram {
	
	 public FirstProgram() {
	        System.out.println("object created");
	    }

    static {
        System.out.println("class loaded");
    }

   

    public void m1() {
        System.out.println("non static m1 method");
    }
}