package com.generaltest;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeTest {

	public static void main(String[] args) {
		int [] values = {-1,-2,0,2,1};
		Deque<Integer> q = new ArrayDeque<>();
		for(int i=0; i<values.length;i++) {
			if(i%2==0) {
				q.offerFirst(Integer.valueOf(values[i]));
			}else {
				q.offerLast(Integer.valueOf(values[i]));
			}
			
		}
		System.out.println(q);

	}

}
