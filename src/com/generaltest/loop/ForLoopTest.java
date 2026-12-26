package com.generaltest.loop;

public class ForLoopTest {

	public static void main(String[] args) {
		 int count = 0;
			/*
			 * for(int i=0;i<2;i++) { for(int j=0;j<5;j++) { if(j==2)break; count++; } }
			 * System.out.println(count);
			 */
			search: for (int i = 0; i < 3; i++) {
				for (int j = 0; j < 3; j++) {
					if(i+j>2)break search;
					count++;
				}
			}
			System.out.println(count);
      
	}

}
