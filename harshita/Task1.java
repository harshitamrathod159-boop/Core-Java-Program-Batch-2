package com.harshita;

import java.util.Scanner;

//Even or Odd
//Take a number from the user and check whether it is Even or Odd.
//number %2==0 checks if the no. is divisible by 2.
//if true, it prints "Even number".
//Otherwise, it prints "Odd number".

public class Task1 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number");
		int i = sc.nextInt();
		
		if(i %2 == 0)
		{
			System.out.println("Even number");
		}else
		{
			System.out.println("Odd number");
		}
		sc.close();
	}

}
