package com.harshita;

interface ATM1
{
	public void withdraw();
	
	}

class Axis implements ATM1
{
	public void withdraw()
	{
		System.out.println("Money withdraw successfully");
	}
}
public class InterfaceDemo {
	public static void main(String[] args) {
		Axis a = new Axis();
		
		a.withdraw();
	}

}
