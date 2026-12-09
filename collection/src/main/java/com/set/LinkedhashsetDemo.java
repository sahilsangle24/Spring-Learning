package com.set;
import java.util.*;

public class LinkedhashsetDemo {
    public static void main(String[] args) {

        LinkedHashSet<String> hs = new LinkedHashSet<>();

        hs.add("Java");
        hs.add("Python");
        hs.add("Java");
        hs.add(null);
        hs.add(null); //only one null allowed
        hs.add("sahil");

        System.out.println(hs.size());
        System.out.println(hs);
        System.out.println(hs.remove("Java"));
        System.out.println(hs.contains("Java"));
        System.out.println(hs);
        System.out.println(hs.isEmpty());
        hs.clear();
        System.out.println(hs);
    }
}