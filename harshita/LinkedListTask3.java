package com.harshita;

import java.util.LinkedList;

public class LinkedListTask3 {
	public static void main(String[] args) {
		LinkedList<String> Station = new LinkedList<String>();
		
		Station.add("Pune Station");
		Station.add("Mumbai Station");
		Station.add("Nagpur Station");
		Station.add("Bhopal Station");
		Station.add("Gujarat Station");
		
		System.out.println(Station);
		
		System.out.println("Remove First Station : " +Station.pop());
		System.out.println("Display the Updated Station : " +Station);
	}
}
