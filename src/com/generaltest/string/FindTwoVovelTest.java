package com.generaltest.string;

import java.util.Arrays;

public class FindTwoVovelTest {

	public static void main(String[] args) {
		String s = "I am started learing stream api for interview";
		
		Arrays.stream(s.split(" ")).filter(a->a.replaceAll("[^aeiouAEIOU]", "").length()==2).forEach(System.out::println);

	}

}
