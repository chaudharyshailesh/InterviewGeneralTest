package com.generaltest;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class SringAlphabetTest {

	public static void main(String[] args) {
		String [] alphabet = {"a","b","c","d","e","f","g"};
		String result = "Letters:";
		for(String letter : alphabet) {
			result +="-"+letter;
		}
      System.out.println(result);
      System.out.println("*****************");
      String result1 = Arrays.stream(alphabet).reduce("Letters:", (s1,s2)-> s1+"-"+s2);
      System.out.println(result1);
      System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
      DateTimeFormatter d = DateTimeFormatter.ofPattern("dM");
      var x = LocalDate.of(2001,2,5);
      var y = Period.ofMonths(3).plusDays(1);
      var z = x.plus(y);
      System.out.println(d.format(z));
      
      Boolean TRUE = false;
      //boolean true = true;
      Boolean FALSE = FALSE;
     // boolean false = TRUE;
	}

}
