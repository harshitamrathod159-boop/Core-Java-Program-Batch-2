package com.harshita;

abstract class ATM 
{
	abstract void withdraw();
}

 class HDFC extends ATM
{
	 void withdraw()
	{
		System.out.println("Money withdraw Successfully");
	}
}
public class Abstraction {
	public static void main(String[] args) {
		ATM m = new HDFC();
		m.withdraw();
	}
	
}
