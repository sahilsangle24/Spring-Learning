package com.set;

import java.util.*;

public class TreesetDemo {
    public static void main(String[] args) {

        TreeSet<Object> ts = new TreeSet<>();

        ts.add(50);
        ts.add(100);
        ts.add(40);
        ts.add(20);
        ts.add(30);
        ts.add("sahil");
        

        System.out.println(ts);
        
        ts.remove(20);
        System.out.println(ts.isEmpty());
        System.out.println(ts.contains(100));
        System.out.println(ts);
        
        
    }
}
