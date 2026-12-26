package com.generaltest.array;

import java.util.Arrays;

public class TwoArrayMergeSoredNonDescTest {

	public static void main(String[] args) {
		int [] nums1 = {1,2,3}, nums2 = {2,5,6};
		int ln1 = nums1.length;
		int ln2 = nums2.length;
		
	    int [] result = mergeTwoArray(nums1,ln1,nums2,ln2);
	    System.out.println(Arrays.toString(result));
	

	}

	private static int [] mergeTwoArray(int[] nums1, int ln1, int[] nums2, int ln2) {
		
		int left = ln1-1;
		int right = ln2-1;
	    int k = ln1+ln2-1;

		int [] result = new int [k+1];
		
		while(left>=0 && right>=0 ) {
			if(nums1[left]>nums2[right]) {
				result[k]=nums1[left];
				k--;
				left--;
			}else {
				result[k] = nums2[right];
				k--;
				right--;
			}
		}
		while(left>=0) {
			result[k] = nums1[left];
			k--;
			left--;
		}
		while(right>=0) {
			result[k] = nums2[right];
			k--;
			right--;
		}
		return result;
		
		
	}

}
