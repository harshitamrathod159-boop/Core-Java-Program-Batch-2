package com.harshita;

class Person
{
	String name;
	public Person(String name)
	{
		this.name = name;
	}
	
}

public class Student1 extends Person  
{
	String course;
	public Student1(String name , String course)
	{
		super(name);
		this.course = course;
	}
	void display()
	{
		System.out.println("Name:" +name);
		System.out.println("Course:" +course);
	}
	public static void main(String[] args) {
		
		Student1 s = new Student1("Harshita","Java");
		s.display();
	}
	

	
	

}
