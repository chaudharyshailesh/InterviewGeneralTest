package com.generaltest.interview;

public class PalindromeIgnorCasesSpaces {

	public static void main(String[] args) {
		String str = "A man, a plan, a canal: Panama";
		
		boolean result = palindromeCharIgnor(str);
		if(result) {
			System.out.println("Palidrome ");
		}else {
			System.out.println("Not Palidrome ");
		}
	}

	private static boolean palindromeCharIgnor(String str) {
		if(str==null || str.isEmpty()) {
			return true;
		}
		int left = 0;
		int right = str.length()-1;
		while(left<right) {
			char currLeft = str.charAt(left);
			char currRight = str.charAt(right);
			if(!Character.isLetterOrDigit(currLeft)) {
				left++;
			}else if(!Character.isLetterOrDigit(currRight)) {
				right--;
			}else {
				if(Character.toLowerCase(currLeft) != Character.toLowerCase(currRight)) {
					return false;
				}
				left++;
				right--;
			}
		}
		return true;
	}

}
