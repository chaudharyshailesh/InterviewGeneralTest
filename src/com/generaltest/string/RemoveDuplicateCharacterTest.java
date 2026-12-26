package com.generaltest.string;

public class RemoveDuplicateCharacterTest {

	public static void main(String[] args) {
		String s = "dabcadefg";
		s.chars().distinct().mapToObj(c->(char)c).forEach(System.out::print);
       
	}

}
