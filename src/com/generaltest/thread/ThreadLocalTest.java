package com.generaltest.thread;

public class ThreadLocalTest {

	private static ThreadLocal<String> threadLocal = new ThreadLocal<>();
	public static void main(String[] args) {
		threadLocalExc();
	}
	private static void threadLocalExc() {
		System.out.println("Thread local Test ");
		threadLocal.set("SKC1");
		try {
			process();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}finally {
			threadLocal.remove();
		}
		System.out.println(" Thread Local Outside scope : "+threadLocal.get());
	}
	private static void process() {
		System.out.println("****** process Thread Local *****"+threadLocal.get());
		
	}
}
