package com.generaltest;

import java.util.ArrayList;

public class Test2 {

	public static void main(String[] args) {
		ArrayList<Integer> exampleHeights = new ArrayList<>();
		exampleHeights.add(1);
		exampleHeights.add(12);
		exampleHeights.add(4);
		exampleHeights.add(3);
		exampleHeights.add(7);
		exampleHeights.add(13);
		exampleHeights.add(13);
		
		Integer result = exampleHeights.stream().distinct().sorted((a,b)->b.compareTo(a)).skip(2).findFirst().get();
		 System.out.println(result);
	}


}
