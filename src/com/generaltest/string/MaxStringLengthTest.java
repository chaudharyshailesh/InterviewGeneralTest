package com.generaltest.string;

import java.util.Arrays;
import java.util.Comparator;

public class MaxStringLengthTest {

	public static void main(String[] args) {
		String s = "I am started learing stream api for interview";
		String maxLnString = Arrays.asList(s.split(" ")).stream().max(Comparator.comparing(String::length)).get();
		System.out.println(maxLnString);

	}

}
