package com.day9;

public class Student {
	
	String name;
	int id;
	String address;
	Resume resume;
	
	
	public Student() {
		System.out.println("Student class constructor");
	}
	
	public Student(String name, int id, String address, Resume resume) {
		super();
		System.out.println("Student class parameterized constructor");
		this.name = name;
		this.id = id;
		this.address = address;
		this.resume = resume;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("Name setter method");
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		System.out.println("Id setter method");
		this.id = id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		System.out.println("Address setter method");
		this.address = address;
	}

	public Resume getResume() {
		return resume;
	}

	public void setResume(Resume resume) {
		System.out.println("Resume setter method");
		this.resume = resume;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", address=" + address + ", resume=" + resume + "]";
	}
	
	
}
