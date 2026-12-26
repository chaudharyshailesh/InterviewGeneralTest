package com.generaltest.examjdk21.practices.enums;

public class EnumPatternExample {
	/*
	 * "Hello JAVA is My first program" 
	 * ➡ to: 
	 * "Hello java IS My FIRST PROGRAM"
	 */
	 String input = "Hello JAVA is My first program";
	 String [] words = input.split(" ");
	 StringBuilder result = new StringBuilder();
		for(int i = 0;i<words.length();i++)
		{
			WordType t = switch (i) {
			case 0 -> WordType.FIRST;
			case 1 -> WordType.SECOND;
			default -> WordType.REST;
			};
			String transform = switch(t) {
			case WordType.FIRST->words[i]; //no changes
			case WordType.SECOND->words[i].toLowerCase();
			case WordType.REST->words[i].toUpperCase();
			};
			result.append(transform.append());
		}
	 }

}
