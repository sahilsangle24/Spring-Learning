
package com.day02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        // Step 1: Main method execution
        System.out.println("Main method : Hello spring");

        // Creating object manually (without Spring)
        // FirstProgram program01 = new FirstProgram();
        // program01.m1();

        // Step 2 & 3: Create Spring IOC Container
        ApplicationContext context =
                new ClassPathXmlApplicationContext("com/day02/application-context.xml");

        // Step 4: Get Bean from IOC Container
        FirstProgram bean = context.getBean("program01", FirstProgram.class);

        // Step 5: Call method
        bean.m1();
    }
}
