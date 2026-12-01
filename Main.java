package com.day01;

class Father {
    public void property() {
        System.out.println("Father's property");
    }
}

class Mother {
    public void property() {
        System.out.println("Mother's property");
    }
}

class Child {
    Father f = new Father();
    Mother m = new Mother();

    public void useProperties() {
        f.property();
        m.property();
    }
}

public class Main {
    public static void main(String[] args) {
        Child c = new Child();
        c.useProperties();
    }
}