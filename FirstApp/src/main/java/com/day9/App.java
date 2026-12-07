package com.day9;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        ApplicationContext context =
            new ClassPathXmlApplicationContext(
                "com/day9/application-context.xml");

        Student bean = context.getBean("StudentData", Student.class);

        System.out.println(bean);
    }
}