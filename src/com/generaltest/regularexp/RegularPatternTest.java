package com.generaltest.regularexp;

import java.util.regex.Pattern;

public class RegularPatternTest {

	public static void main(String[] args) {
		String txt = "Find this fine number 2";
		System.out.println(Pattern.compile("th.s"));
		System.out.println(Pattern.compile("th[ia]s"));
		System.out.println(Pattern.compile("th[^eoa]s"));
		//Pattern.compile("\s\d");
		System.out.println(Pattern.compile("f",Pattern.CASE_INSENSITIVE));
	}

}
