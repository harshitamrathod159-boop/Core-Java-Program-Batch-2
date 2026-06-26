package com.harshita;
//Single inheritance
class Dad
{
	public void car()
	{
		System.out.println("BMW");
	}
}

public class Child extends Dad{
		public static void main(String[] args) {
			Child jassi = new Child();
			jassi.car();
		}
}
