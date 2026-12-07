package com.day9;

public class Resume {
	String degree;
	int experience;
	
	Resume() {
		System.out.println("Resume class constructor");
	}

	public Resume(String degree, int experience) {
		super();
		System.out.println("Resume class parameterized constructor");
		this.degree = degree;
		this.experience = experience;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		System.out.println("Degree setter method");
		this.degree = degree;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		System.out.println("Experience setter method");
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Resume [degree=" + degree + ", experience=" + experience + "]";
	}
	
	

}
