package com.harshita;

import java.util.ArrayList;

public class ArrayListTask2 {
	public static void main(String[] args) {
		ArrayList<Integer> Marks = new ArrayList<Integer>();
		
		Marks.add(44);
		Marks.add(55);
		Marks.add(99);
		Marks.add(10);
		Marks.add(27);
		System.out.println(Marks);
		Marks.set(0,99);
		System.out.println(Marks);
		
	}
}
