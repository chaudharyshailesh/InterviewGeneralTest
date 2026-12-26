package com.generaltest.array;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class MostFrequentKTest {

	public static void main(String[] args) {
		int [] arr = {1,1,1,2,2,3};
		int k=2;
		Map<Integer, Integer> map = new HashMap<>();
		for(int i=0;i<arr.length;i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
		}
		PriorityQueue<Integer> heap = new PriorityQueue<>((a,b)->map.get(a)-map.get(b));
		for(int key :map.keySet()) {
			heap.offer(key);
			if(heap.size()>k) {
				heap.poll();
			}
		}
		System.out.println(heap);
		
	}

}
