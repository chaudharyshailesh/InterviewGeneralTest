package com.generaltest.interview;

import java.util.HashMap;
import java.util.Map;

public class ArrayFindSumOfTarget {

	public static void main(String[] args) {
		int [] nums = {2, 7, 11, 15};
		int target = 9;
		int [] result = findIndicesTwoNumber(nums, target);
		System.out.println("two indexes sum of 9 : "+result[0] +" and "+result[1]);
	
	}

	private static int[] findIndicesTwoNumber(int[] nums, int target) {
		
		Map<Integer, Integer> map = new HashMap<>();
		for(int i=0;i<nums.length;i++) {
			int num = target-nums[i];
			if(map.containsKey(num)) {
				return new int[] {map.get(num),i};
			}
			map.put(nums[i],i);
		}
		
		return new int[] {-1,-1};
	}

}
