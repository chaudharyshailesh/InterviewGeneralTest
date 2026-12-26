package com.generaltest.examjdk21.practices.thread;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ClientThread {
	private final static int task = 25;

	public static void main(String[] args) {
		classicalThread();
		virtualThread();
	}

	private static void classicalThread() {
		System.out.println(" task start : ");
		
		try(ExecutorService exe = Executors.newFixedThreadPool(10)){
			Long time = System.currentTimeMillis();
		List<WorkerThread> workerList = new ArrayList<>();
		for(int i = 0;i<task;i++) {
			workerList.add(new WorkerThread(i));
		}
		
		List<Future<Integer>>futures= exe.invokeAll(workerList);
		int count = 0;
		for(Future<Integer> future : futures) {
			count+=future.get();
		}
		time = System.currentTimeMillis()-time;
		System.out.println("Total task submitted Classical Thread : "+task +" Completed : "+count+" time take : "+time);
		}catch(Exception ex) {
			System.err.println("error in classical thread ");
		}
	}
	
		private static void virtualThread() {
			System.out.println(" task start : ");
			
			try(ExecutorService exe = Executors.newVirtualThreadPerTaskExecutor()){
				Long time = System.currentTimeMillis();
			List<WorkerThread> workerList = new ArrayList<>();
			for(int i = 0;i<task;i++) {
				workerList.add(new WorkerThread(i));
			}
			
			List<Future<Integer>>futures= exe.invokeAll(workerList);
			int count = 0;
			for(Future<Integer> future : futures) {
				count+=future.get();
			}
			time = System.currentTimeMillis()-time;
			System.out.println("Total task submitted VirtualThread : "+task +" Completed : "+count+" time take : "+time);
			}catch(Exception ex) {
				System.err.println("error virtual thread ");
			}
	}

}
