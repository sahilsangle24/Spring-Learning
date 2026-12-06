
package com.nit.day8;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        ApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "com/nit/day8/application-context.xml");

        program p = context.getBean("p", program.class);

        System.out.println("Employee ID: " + p.getId());
        System.out.println("Employee Name: " + p.getName());

        
    }
}
