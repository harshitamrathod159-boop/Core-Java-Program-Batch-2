package com.harshita;

import java.util.HashSet;

public class HashSetDemo {
	public static void main(String[] args) {
		HashSet<String> names = new HashSet<String>();
		
		names.add("Aditya");
		names.add("Rahul");
		names.add("Rehan");
		names.add("Aditya");
		names.add("Rehan");
		
		System.out.println(names);
	}
	

}
