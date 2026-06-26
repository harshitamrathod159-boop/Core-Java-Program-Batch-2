package com.harshita;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> books = new Stack<String>();
		
		books.push("Java");
		books.push("Pythin");
		books.push("C++");
		
		System.out.println("Book in Stack :"+books);
		
		//top book
		System.out.println("Top Book:" +books.peek());
		
		//Remove books 
		System.out.println("Removed Book: " +books.pop());
		System.out.println("Removed Book:" +books.pop());
		
		//Remaining Books
		System.out.println("Remaining Books:" +books);
	}
}
