package com.harshita;

import java.util.Scanner;

// Multiplication Table
//Take a number from the user and print its table up to 10 using a while loop.

public class Task3 {
	public static void main(String[] args) {
		
		System.out.println("Enter the number");
		int num = sc.nextInt();
		
		int i = 1;
		
		while(i <= 10)
		{
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		}
		sc.close();
		
	}

}
