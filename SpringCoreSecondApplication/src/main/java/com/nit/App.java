package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("Main method : Hello spring");

        ApplicationContext context =
                new ClassPathXmlApplicationContext("com/nit/application-context.xml");

        Program bean = context.getBean("program01", Program.class);

        System.out.println("Bean object retrieved successfully");

        bean.m1();
    }
}