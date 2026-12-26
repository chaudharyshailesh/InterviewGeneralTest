package com.generaltest.examjdk21.practices.thread;

import java.util.concurrent.Callable;

public class WorkerThread implements Callable<Integer> {
	
	private int num;

	public WorkerThread(int num) {
		this.num=num;
	}

	@Override
	public Integer call(){
		System.out.println("Thread start : "+Thread.currentThread());
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			System.out.println("Thread Canccled : "+Thread.currentThread());
		}
		System.out.println("Thread Completed : "+Thread.currentThread());
		return 1;
	}

}
