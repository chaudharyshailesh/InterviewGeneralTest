/**
 * 
 */
package com.generaltest;

import java.util.HashMap;
import java.util.Map;

/**
 * 
 */
public class AddTwoNumberTest extends AbstractClassTest{
	
	/**
	 * Input: nums = [2,7,11,15], target = 9
       Output: [0,1]
       Explanation: Because nums[0] + nums[1] == 9, we return [0, 1]
	 */
	public static void main(String[] args) {
		System.out.println("***************");
		int [] nums = {2,7,11,15};
		int target = 9;
		int [] result = addNumberGivenTarget(nums,target);
		System.out.println("index sum of 9 : ["+result[0]+","+result[1]+"]");

	}

	private static int[] addNumberGivenTarget(int[] nums, int target) {
		int ln = nums.length;
		Map<Integer,Integer> map = new HashMap<>();
		for(int i=0;i<ln;i++) {
			int compliment = target-nums[i];
			if(map.containsKey(compliment)) {
				return new int[] {map.get(compliment),i};
			}
			map.put(nums[i], i);
		}
		
		return new int [] {};
	}

}
