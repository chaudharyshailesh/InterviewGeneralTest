package com.generaltest;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class SynchorizeTest {

	public static void main(String[] args) {
		 List<Integer> nums = Collections.synchronizedList(new ArrayList<>());
		 Callable<String> c = () -> {
			 for(int i=0;i<5;i++) {
				 nums.add(i);
			 };
			 
			return null;
		 };
		 Collection<Callable<String>> tasks = List.of(c,c,c);
		 ExecutorService es = Executors.newFixedThreadPool(2);
		 try {
			 List<Future<String>> result = es.invokeAll(tasks);
			 es.shutdown();
			 nums.stream().forEach(i -> System.out.println(i));
		 }catch(InterruptedException e) {
			System.out.println("error"); 
		 }

	}

}
