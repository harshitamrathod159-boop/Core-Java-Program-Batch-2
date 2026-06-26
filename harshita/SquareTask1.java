package com.harshita;
//constructors
//Create a method to find Square
//Create a SquareCalculator
public class SquareTask1 
{
	int square(int a) {
		
		return a*a;
		}
	public static void main(String[] args) {
		SquareTask1 sc = new SquareTask1();
		
		int result = sc.square(5);
		
		System.out.println("Square =" +result);
	}
	
}
