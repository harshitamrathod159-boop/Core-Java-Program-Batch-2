package com.harshita;

import java.util.Scanner;

//Sum of 1 to N
//Take a number N from the user and find the sum from 1 to N using a for loop.
//Initialize sum = 0.
//Use a for loop from 1 to N.
//Add each number to sum.
//Print the final sum.
public class Task2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number N");
		int N = sc.nextInt();
		
		int sum = 0;
		for(int i = 1;i <= N;i++)
		{
			sum =  sum + i;
			
		}
		System.out.println("Sum from 1 to"+ N +"=" + sum);
		sc.close();
	}

}
