package com.nit2;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.Scanner;

public class MyApp {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
ClassPathXmlApplicationContext context =
new ClassPathXmlApplicationContext(
"com/nit2/application-context.xml");
}
