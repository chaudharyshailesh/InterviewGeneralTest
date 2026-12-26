package com.generaltest.thread;

public class ThreadVertualTest {

	public static void main(String[] args) {
		
		Runnable runnable = new Runnable() {

			@Override
			public void run() {
				for(int i=0; i<100;i++) {
					System.out.println("Thread Name: "+Thread.currentThread().getName()+" :"+i);
				}
				
			}
		};

		Thread vThread = Thread.ofVirtual().unstarted(runnable);
		System.out.println(vThread);
	}

}
