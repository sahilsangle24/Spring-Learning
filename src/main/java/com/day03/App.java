
package com.day03;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        System.out.println("Main method : Hello second program");

        // Create IOC Container
        ApplicationContext context =
                new ClassPathXmlApplicationContext("com/day03/application-context.xml");

        // Get Bean from IOC Container
        SecondProgram bean =
                context.getBean("program03", SecondProgram.class);

        // Call method
        bean.m2();
    }
}
