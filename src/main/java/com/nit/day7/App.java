
package com.nit.day7;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        ApplicationContext context =
                new ClassPathXmlApplicationContext(
                    "com/nit/day7/application-context.xml");

        Employee emp = context.getBean("emp", Employee.class);

        System.out.println(emp);
    }
}
