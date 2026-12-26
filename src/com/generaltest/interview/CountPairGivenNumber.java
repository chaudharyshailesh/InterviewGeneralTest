package com.generaltest.interview;

import java.util.HashMap;
import java.util.Map;

public class CountPairGivenNumber {

	public static void main(String[] args) {
		//Return the number of unique pairs (i, j) such that nums[i] + nums[j] == target and i < j
		int [] nums = {1, 5, 7, -1, 5};
		int target = 6;
		int result = findCountPairUniqeNumber(nums,target);
		System.out.println("Count pair number :"+result);
		

	}

	private static int findCountPairUniqeNumber(int[] nums, int target) {
		Map<Integer, Integer> map = new HashMap<>();
		int count = 0;
		for(int i=0;i<nums.length;i++) {
			int numb = target-nums[i];
			if(map.containsKey(numb)) {
				map.put(map.get(numb),i);
				System.out.println("Count pair number :("+numb+","+nums[i]+")");
				count++;
			}
			map.put(nums[i],i);
		}
		
		return count;
	}

}
