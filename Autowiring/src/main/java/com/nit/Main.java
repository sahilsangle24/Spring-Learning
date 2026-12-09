package com.nit;



import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

    	ApplicationContext context =
    		    new ClassPathXmlApplicationContext(
    		        "com/nit/application-context.xml"
    		    );

    		Robot robot = (Robot) context.getBean("robot");

    		System.out.println(robot);
    }
}
