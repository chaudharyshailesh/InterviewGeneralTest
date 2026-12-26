package com.generaltest.array;

public class ThirdHigestValusTest {

	public static void main(String[] args) {
		//find 3rd highest value
		int [] arrays = {3,7,2,1,5,9,8};
		int higest = Integer.MIN_VALUE;
		int secondHigest = Integer.MIN_VALUE;
		int thirdHigest = Integer.MIN_VALUE;
		for(int i=0;i<arrays.length;i++) {
			if(arrays[i]>higest) {
				thirdHigest = secondHigest;
				secondHigest = higest;
				higest = arrays[i];
			}else if(secondHigest<arrays[i] && arrays[i] != higest) {
				thirdHigest = secondHigest;
				secondHigest = arrays[i];
			}else if(thirdHigest<arrays[i] && arrays[i] != secondHigest && arrays[i] != higest) {
				thirdHigest = arrays[i];
			}
		}
		System.out.println(higest);
		System.out.println(secondHigest);
		System.out.println(thirdHigest);
	}

}
