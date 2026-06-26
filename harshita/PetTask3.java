package com.harshita;

class Animal
{
		Animal() 
	{
		{
			System.out.println("Animal Created");
		}
	}
}

class Dog extends Animal
{
	public Dog() {
		{
			System.out.println("Dog Created");
		}
	}
}
public class PetTask3 {
	public static void main(String[] args) {
		Dog d = new Dog();
	}
}
