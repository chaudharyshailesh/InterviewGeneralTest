package com.generaltest.array;

public class NthHigestValueTest {

	public static void main(String[] args) {
		int [] arrays = {3,7,2,1,5,9,8};
		int n = 3;
		int [] nth = new int[n];
		for(int i=0; i<n;i++) {
			nth[i] = Integer.MIN_VALUE;
		}

		for(int i=0; i<arrays.length; i++) {
			int current = arrays[i];
			for(int j=0; j<n; j++) {
				if(current>nth[j]) {
					for(int k=n-1;k>j ;k--) {
						nth[k]=nth[k-1];
					}
					nth[j]=current;
					break;
				}
			}
			
		}
		for(int value : nth)
		System.out.println(value);
	}

}
