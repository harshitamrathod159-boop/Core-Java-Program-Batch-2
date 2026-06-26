package com.harshita;

import java.util.LinkedHashSet;

public class LinkedHashDemo {
	public static void main(String[] args) {
		LinkedHashSet<String> names = new LinkedHashSet<String>();
		
		names.add("Aditya");
		names.add("Rahul");
		names.add("Rehan");
		names.add("Aditya");
		names.add("Rehan");
		
		System.out.println(names);
	}
}
