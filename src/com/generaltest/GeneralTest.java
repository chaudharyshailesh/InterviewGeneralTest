package com.generaltest;

public class GeneralTest {

	public static void main(String[] args) {
		char [] a1 = {'a','c','m','e'};
		char [] b1 = {'t','o',' ',' ',' '};
		System.arraycopy(a1, 2, b1, 3, 2);
		/*
		 * int i = 0; for (; i < b1.length;) { System.out.println(b1[i]); i++; }
		 */
		int [] values = {1,2,3,4,5,6,7,8,9};
		int sum = 0;
		for(int i=0;i<values.length;sum+=i++);
		System.out.println("sum : "+sum);
	}

}
