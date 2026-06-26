package com.harshita;
//Polymorphism 
//Overriding
class Women
{
	void work()
	{
		System.out.println("Women is working");
	}
}
class Teacher extends Women
{
	void work()
	{
		System.out.println("Women is Teaching");
	}
}

public class PolymorphismDemo2 {
	public static void main(String[] args) {
		Women w = new Women();
		w.work();
	}
}
