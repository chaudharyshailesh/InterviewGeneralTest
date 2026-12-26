package com.generaltest.examjdk21.practices.thread;

import java.util.ArrayList;
import java.util.List;

public class ThreadTest {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		Runnable r = ()->{
			for(int i=0; i<5;i++) {
				if(list != null) {
					list.add(i);
				}
			}
		};

		System.out.println(list);
	}

}
