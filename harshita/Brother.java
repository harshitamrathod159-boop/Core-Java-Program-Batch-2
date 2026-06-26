package com.harshita;
//Hierarical Inheritance
class Parent {
	public void house()
	{
		System.out.println("7bhk");
	}
	
}
class Sister extends Parent
{
	
}

public class Brother extends Parent
{
	public static void main(String[] args) {
		Brother obj = new Brother();
		obj.house();
		Sister obj2 = new Sister();
		obj.house();
	}
	
}
