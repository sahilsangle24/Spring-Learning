package com.set;
import java.util.HashSet;

public class HashsetDemo {
    public static void main(String[] args) {

        HashSet<Object> h = new HashSet<>();

        h.add("Java");
        h.add("Python");
        h.add("Java");
        h.add("React");
        h.add(10);
        h.add(20);
        h.add("sahil");
        System.out.println(h);
        System.out.println(h.size());
        h.remove("Java");
        System.out.println(h);
        h.clear();
        System.out.println(h);
        
        h.add("Java");
        h.add("Python");
        h.add("Java");
        h.add("React");
        h.add(10);
        h.add(20);
        h.add("sahil");
        h.remove("java");
        
        System.out.println(h.contains("Java"));
        
        ccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccceee566
    }
}