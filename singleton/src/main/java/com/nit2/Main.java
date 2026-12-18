package com.nit2;



import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
            new ClassPathXmlApplicationContext("com/nit2/applicationContext.xml");

        Student s1 = context.getBean("student", Student.class);

        Student s2 = context.getBean("student", Student.class);

        Student s3 = context.getBean("student", Student.class);

        System.out.println(s1 == s2);
        System.out.println(s2 == s3);
        System.out.println(s1 == s3);
    }
}