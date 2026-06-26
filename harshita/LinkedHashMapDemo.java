package com.harshita;

import java.util.HashMap;

public class LinkedHashMapDemo {
	public static void main(String[] args) {
		HashMap<Integer, String> names = new HashMap<Integer, String>();
		
		names.put( 101 , " Aditya ");
		names.put( 103 , " Arjun ");
		names.put( 102 , " Rahul ");
		names.put( 104 , " Aditya ");
		names.put( 105 , " Vaibhav ");
		
		System.out.println(names);
	}
}
