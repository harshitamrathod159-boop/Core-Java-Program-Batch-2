package com.harshita;

import java.util.LinkedList;

public class LinkedListTask4 {
	public static void main(String[] args) {
		LinkedList<String> Mobile = new LinkedList<String>();
		
		Mobile.add("Iphone");
		Mobile.add("Samsaung");
		Mobile.add("Motorolla");
		Mobile.add("Vivo");
		Mobile.add("Oppo");
		
		System.out.println(Mobile);
		System.out.println("Remove the first mobile : " +Mobile.pollFirst());
		System.out.println("Remove the last mobile : " +Mobile.pollLast());
		System.out.println(Mobile);

	}
}
