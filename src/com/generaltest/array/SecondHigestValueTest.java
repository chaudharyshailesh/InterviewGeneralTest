package com.generaltest.array;

public class SecondHigestValueTest {

	public static void main(String[] args) {
		int [] arrays = {3,7,2,1,5,9,8};
		int higest = Integer.MIN_VALUE;
		int secondHigest = Integer.MIN_VALUE;
		for(int v : arrays) {
			if(higest<v) {
				secondHigest = higest; 
				higest = v;	
			}else if(secondHigest<v && v != higest) {
				secondHigest = v;
			}
		}
		System.out.println(secondHigest);
	}

}
