package com.day01;

class Program100{
public float m1() {
return 10.5f;
}
}
class Program200{
Program100 program;
public int m1() {
program=new Program100();
int data = (int) program.m1();
return data*data;
}
}
class User02{
Program200 program;
public int result() {
program=new Program200();
int value=program.m1();
return value;
}
}

public class Composition {
	
	public static void main(String[] args) {
		User02 user02=new User02();
		int result = user02.result();
		System.out.println(result);
		}

}
